const API = "http://localhost:8080";

// ========== SIGNUP ==========
function signup() {
    fetch(API + "/auth/signup", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            name: name.value,
            email: email.value,
            password: password.value,
            role: role.value
        })
    }).then(res => res.text())
      .then(alert);
}

// ========== LOGIN ==========
function login() {
    fetch(API + "/auth/login", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            email: loginEmail.value,
            password: loginPassword.value
        })
    }).then(res => res.text())
      .then(msg => {
          alert(msg);
          if (msg.includes("TRAINER")) {
              window.location.href = "trainer-dashboard.html";
          } else {
              window.location.href = "user-dashboard.html";
          }
      });
}

// ========== LOAD PLANS ==========
function loadPlans() {
    fetch(API + "/plans/all")
        .then(res => res.json())
        .then(plans => {
            let html = "";
            plans.forEach(p => {
                html += `<div class="card">
                    <h3>${p.title}</h3>
                    <p>Trainer: ${p.trainer.name}</p>
                    <p>Price: ${p.price}</p>
                </div>`;
            });
            document.getElementById("plans").innerHTML = html;
        });
}

// ========== TRAINER CREATE PLAN ==========
function createPlan() {
    let trainerId = prompt("Enter your Trainer ID");

    fetch(API + "/plans/create/" + trainerId, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            title: title.value,
            description: description.value,
            price: price.value,
            duration: duration.value
        })
    }).then(res => res.text())
      .then(alert);
}

// ========== USER VIEW & SUBSCRIBE ==========
function loadPlansForUser() {
    fetch(API + "/plans/all")
        .then(res => res.json())
        .then(plans => {
            let html = "";
            plans.forEach(p => {
                html += `<div class="card">
                    <h3>${p.title}</h3>
                    <p>Trainer: ${p.trainer.name}</p>
                    <p>Price: ${p.price}</p>
                    <button onclick="subscribe(${p.id})">Subscribe</button>
                </div>`;
            });
            document.getElementById("plans").innerHTML = html;
        });
}

function subscribe(planId) {
    let userId = prompt("Enter your User ID");
    fetch(API + `/subscribe/${userId}/${planId}`, {
        method: "POST"
    }).then(res => res.text())
      .then(alert);
}
