function addTask() {
    let task = document.getElementById("taskInput").value;

    if (task === "") {
        alert("Enter task");
        return;
    }

    fetch("http://localhost:8080/addTask?title=" + encodeURIComponent(task))
        .then(response => response.text())
        .then(data => {
            alert(data);
        });

    document.getElementById("taskInput").value = "";
}