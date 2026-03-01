function loadPlans() {
    fetch('/api/plans')
        .then(res => res.json())
        .then(data => {
            let output = '';
            data.forEach(plan => {
                output += `<p>ID: ${plan.id} | ${plan.planName} | ₹${plan.price}</p>`;
            });
            document.getElementById('plans').innerHTML = output;
        });
}

function registerUser() {
    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;

    fetch('/api/users', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ name, email })
    })
    .then(res => res.json())
    .then(data => alert("User Created with ID: " + data.id));
}

function subscribe() {
    const userId = document.getElementById('userId').value;
    const planId = document.getElementById('planId').value;

    fetch(`/api/subscriptions?userId=${userId}&planId=${planId}`, {
        method: 'POST'
    })
    .then(res => res.json())
    .then(data => alert("Subscription Created!"))
    .catch(err => alert("Error"));
}

function viewSubscriptions() {
    const userId = document.getElementById('viewUserId').value;

    fetch(`/api/subscriptions/user/${userId}`)
        .then(res => res.json())
        .then(data => {
            let output = '';
            data.forEach(sub => {
                output += `<p>Plan: ${sub.plan.planName} | Status: ${sub.status}</p>`;
            });
            document.getElementById('subscriptions').innerHTML = output;
        });
}