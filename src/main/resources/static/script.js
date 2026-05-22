let totalQuestion = 0;
// REGISTER USER
async function registerUser() {

    const user = {

        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        role: "student"
    };

    const response = await fetch("http://localhost:8080/register", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(user)
    });

    const result = await response.text();

    alert(result);

    window.location.href = "login.html";
}



// LOGIN USER

async function loginUser() {

    const loginData = {

        email:
            document.getElementById(
                "loginEmail"
            ).value,

        password:
            document.getElementById(
                "loginPassword"
            ).value
    };

    const response = await fetch(

        "http://localhost:8080/login",

        {

            method: "POST",

            headers: {
                "Content-Type":
                    "application/json"
            },

            body: JSON.stringify(loginData)
        }
    );

    const user =
        await response.json();


    if (user.role === "admin") {

        localStorage.setItem(
            "userId",
            user.id
        );

        localStorage.setItem(
            "userName",
            user.name
        );

        window.location.href =
            "admin.html";
    }

    else if (user.role === "student") {

        localStorage.setItem(
            "userId",
            user.id
        );

        localStorage.setItem(
            "userName",
            user.name
        );

        window.location.href =
            "dashboard.html";
    }

    else {

        alert(
            "Invalid Email or Password"
        );
    }
}
// ADD QUESTION

async function addQuestion() {

    const questionData = {

        exam_id: parseInt(document.getElementById("examId").value),

        question: document.getElementById("question").value,

        option_a: document.getElementById("optionA").value,

        option_b: document.getElementById("optionB").value,

        option_c: document.getElementById("optionC").value,

        option_d: document.getElementById("optionD").value,

        correct_answer: document.getElementById("correctAnswer").value
    };

    const response = await fetch("http://localhost:8080/addQuestion", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(questionData)
    });

    const result = await response.text();

    alert(result);
}
// LOAD QUESTIONS

async function loadQuestions() {

    const response = await fetch("http://localhost:8080/questions/1");

    const questions = await response.json();
    totalQuestions = questions.length;
    let output = "";

    questions.forEach((q, index) => {

        output += `

        <div class="card p-3 mb-3">

            <h5>Q${index + 1}. ${q.question}</h5>

            <input type="radio" name="q${q.id}" value="${q.option_a}"> ${q.option_a}<br>

            <input type="radio" name="q${q.id}" value="${q.option_b}"> ${q.option_b}<br>

            <input type="radio" name="q${q.id}" value="${q.option_c}"> ${q.option_c}<br>

            <input type="radio" name="q${q.id}" value="${q.option_d}"> ${q.option_d}<br>

        </div>
        `;
    });

    document.getElementById("questionContainer").innerHTML = output;
}
// LOAD ALL QUESTIONS

async function loadAllQuestions() {

    const response =
        await fetch("http://localhost:8080/allQuestions");

    const questions =
        await response.json();

    let output = "";

    questions.forEach((q, index) => {

        output += `

        <div class="card p-3 mb-3">

            <h5>
                Q${index + 1}. ${q.question}
            </h5>

            <p>
                <b>Answer:</b>
                ${q.correct_answer}
            </p>

        </div>
        `;
    });

    document.getElementById("allQuestions")
        .innerHTML = output;
}
// SUBMIT EXAM

async function submitExam() {

    const answers = {};

    document
        .querySelectorAll(
            "input[type='radio']:checked"
        )

        .forEach(input => {

            const questionId =

                input.name.replace(
                    "q",
                    ""
                );

            answers[questionId] =
                input.value;
        });


    const submission = {

        userId:
            parseInt(
                localStorage.getItem(
                    "userId"
                )
            ),

        examId: 1,

        answers: answers
    };


    const response = await fetch(

        "http://localhost:8080/submitExam",

        {

            method: "POST",

            headers: {
                "Content-Type":
                    "application/json"
            },

            body:
                JSON.stringify(submission)
        }
    );


    const result =
        await response.text();


    localStorage.setItem(
        "score",
        result + "/" + totalQuestions
    );

    window.location.href =
        "result.html";
}
// TIMER

let timeLeft = 60;

function startTimer() {

    const timer = setInterval(() => {

        document.getElementById("timer").innerText =
            "Time Left: " + timeLeft;

        timeLeft--;

        if (timeLeft < 0) {

            clearInterval(timer);

            alert("Time Over!");

            submitExam();
        }

    }, 1000);
}
function logout() {

    localStorage.clear();

    window.location.href = "login.html";
}
// LOAD STUDENT RESULTS

async function loadStudentResults() {

    const response =
        await fetch("http://localhost:8080/studentResults");

    const results =
        await response.json();

    let output = "";

    results.forEach(r => {

        output += `

        <tr>

            <td>${r.id}</td>

            <td>${r.name}</td>

            <td>${r.email}</td>

            <td>${r.title}</td>

            <td>${r.score}</td>

        </tr>
        `;
    });

    document.getElementById("studentResultsTable")
        .innerHTML = output;
}
// SHOW SECTION

// SHOW SECTION

function showSection(sectionId) {

    document
        .querySelectorAll('.main-content > div')
        .forEach(section => {

            section.style.display = 'none';
        });

    document
        .getElementById(sectionId)
        .style.display = 'block';
}
// LOAD MY RESULTS

async function loadMyResults() {

    const studentId =

        localStorage.getItem("userId");


    const response =

        await fetch(

            "http://localhost:8080/myResults/"
            + studentId
        );

    const results =
        await response.json();

    let output = "";

    results.forEach(r => {

        output += `

        <tr>

            <td>${r.title}</td>

            <td>

            ${r.score}/${r.totalQuestions}
            </td>

        </tr>

        `;
    });

    document
        .getElementById("myResultsTable")
        .innerHTML = output;
}


// LOAD STUDENTS

async function loadStudents() {

    const response =
        await fetch("http://localhost:8080/students");

    const students =
        await response.json();

    let output = "";

    students.forEach(student => {

        output += `

        <tr>

            <td>${student.id}</td>

            <td>${student.name}</td>

            <td>${student.email}</td>

            <td>

                <button
                    class="btn btn-primary btn-sm"
                    onclick="viewStudentResults(${student.id})">

                    View Results

                </button>

            </td>

        </tr>

        `;
    });

    document
        .getElementById("studentsTable")
        .innerHTML = output;
}

// VIEW STUDENT RESULTS
async function viewStudentResults(studentId) {

    showSection('studentResultsSection');

    const response =
        await fetch(
            "http://localhost:8080/studentResults/" + studentId
        );

    const results =
        await response.json();

    let output = "";

    results.forEach(r => {

        output += `

        <div class="card p-3 mb-3">

            <h5>

                Exam : ${r.title}

            </h5>

            <p>

                Score : ${r.score}/${r.totalQuestions}

            </p>

        </div>

        `;
    });

    document
        .getElementById("studentResultData")
        .innerHTML = output;
}



// DASHBOARD STATS

async function loadDashboardStats() {

    const response =
        await fetch(
            "http://localhost:8080/dashboardStats"
        );

    const stats =
        await response.json();

    document
        .getElementById("totalStudents")
        .innerText = stats.students;

    document
        .getElementById("totalQuestions")
        .innerText = stats.questions;

    document
        .getElementById("totalResults")
        .innerText = stats.results;
}