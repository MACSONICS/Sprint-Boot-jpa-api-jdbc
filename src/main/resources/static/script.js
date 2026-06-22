const API = "/api/customers";

function loadCustomers() {
    fetch(API)
        .then(res => res.json())
        .then(data => {
            const tbody = document.querySelector("#customerTable tbody");
            tbody.innerHTML = "";

            data.forEach(c => {
                tbody.innerHTML += `
                    <tr>
                        <td>${c.id}</td>
                        <td><input value="${c.name}" id="name-${c.id}"></td>
                        <td><input value="${c.email}" id="email-${c.id}"></td>
                        <td>
                            <button onclick="updateCustomer(${c.id})">Update</button>
                            <button onclick="deleteCustomer(${c.id})">Delete</button>
                        </td>
                    </tr>
                `;
            });
        });
}

function addCustomer() {
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;

    fetch(API, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({name, email})
    }).then(loadCustomers);
}

function updateCustomer(id) {
    const name = document.getElementById(`name-${id}`).value;
    const email = document.getElementById(`email-${id}`).value;

    fetch(`${API}/${id}`, {
        method: "PUT",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({name, email})
    }).then(loadCustomers);
}

function deleteCustomer(id) {
    fetch(`${API}/${id}`, { method: "DELETE" })
        .then(loadCustomers);
}

loadCustomers();
