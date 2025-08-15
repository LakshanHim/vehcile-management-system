function save() {
    const id = document.getElementById('exampleInputEmail1').value;
    const brand = document.getElementById("exampleInputEmail2").value;
    const model = document.getElementById('exampleInputEmail3').value;
    const color = document.getElementById('exampleInputEmail4').value;
    const price = document.getElementById('exampleInputEmail5').value;

    const vehicleData = { id, brand, model, color, price };

    console.log("Sending data:", vehicleData);

    fetch('http://localhost:8080/api/v1/vehicle/save', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(vehicleData)
    })
        .then(response => {
            if (!response.ok) {
                return response.text().then(err => { throw new Error(`Server error: ${err}`) });
            }
            return response.json();
        })
        .then(data => {
            console.log("Response from server:", data);
            alert('Data saved successfully');
            fetchVehicles();
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Data is not saved');
        });
}

function update() {
    const id = document.getElementById('exampleInputEmail1').value;
    const brand = document.getElementById("exampleInputEmail2").value;
    const model = document.getElementById('exampleInputEmail3').value;
    const color = document.getElementById('exampleInputEmail4').value;
    const price = document.getElementById('exampleInputEmail5').value;

    const vehicleData = { id, brand, model, color, price };

    console.log("Updating vehicle:", vehicleData);

    fetch("http://localhost:8080/api/v1/vehicle/update", {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(vehicleData)
    })
        .then(response => {
            if (!response.ok) {
                return response.json().then(err => {
                    throw new Error(err.message || "Data update failed");
                });
            }
            return response.json();
        })
        .then(data => {
            console.log("Updated vehicle response:", data);
            alert("Vehicle updated successfully!");
            fetchVehicles();
        })
        .catch(error => {
            console.error('Error:', error);
            alert(" " + error.message);
        });
}

function Delete() {
    const id = document.getElementById('exampleInputEmail1').value;
    const brand = document.getElementById("exampleInputEmail2").value;
    const model = document.getElementById('exampleInputEmail3').value;
    const color = document.getElementById('exampleInputEmail4').value;
    const price = document.getElementById('exampleInputEmail5').value;

    if (id) {
        fetch(`http://localhost:8080/api/v1/vehicle/delete/${id}`, {
            method: 'DELETE',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                id: id,
                brand: brand,
                model: model,
                color: color,
                price: price
            }),
        })
            .then(response => {
                if (response.ok) {
                    alert("Data deleted successfully");
                    return response.json();
                } else {
                    alert("Delete failed");
                    throw new Error('Delete failed');
                }
            })
            .then(data => console.log(data))
            .catch(error => console.error('Error:', error));
        fetchVehicles();
    } else {
        console.error('ID is required');
        alert('ID is required');
    }
}

function fetchVehicles() {
    fetch('http://localhost:8080/api/v1/vehicle/allVehicle')
        .then(response => response.json())
        .then(data => {
            if (data.code === "00") {
                displayVehicles(data.content);
            } else {
                alert('Error fetching vehicles: ' + data.message);
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Failed to fetch vehicle data');
        });
}

function displayVehicles(vehicles) {
    const tableBody = document.getElementById("vehicleBody");
    tableBody.innerHTML = '';

    vehicles.forEach(vehicle => {
        const row = document.createElement('tr');

        row.innerHTML = `
            <td>${vehicle.id}</td>
            <td>${vehicle.brand}</td>
            <td>${vehicle.model}</td>
            <td>${vehicle.color}</td>
            <td>${vehicle.price}</td>
            <td>
                <button onclick="editVehicle(${vehicle.id})" class="btn btn-success">Edit</button>
                <button onclick="deleteVehicle(${vehicle.id})" class="btn btn-danger">Delete</button>
            </td>
        `;

        tableBody.appendChild(row);
    });
}

function deleteVehicle(id) {
    if (confirm('Are you sure you want to delete this vehicle?')) {
        fetch(`http://localhost:8080/api/v1/vehicle/delete/${id}`, {
            method: 'DELETE',
            headers: {
                'Content-Type': 'application/json',
            }
        })
            .then(response => response.json())
            .then(data => {
                if (data.code === "00") {
                    alert("Vehicle deleted successfully!");
                    fetchVehicles();
                } else {
                    alert("Failed to delete vehicle");
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Failed to delete vehicle');
            });
    }
}

function editVehicle(id) {
    alert("Editing vehicle with ID: " + id);
}

window.onload = fetchVehicles;
