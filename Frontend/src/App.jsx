import { useEffect, useState } from "react";

function App() {
  const [todos, setTodos] = useState([]);
  const [task, setTask] = useState("");

  const BASE_URL = "http://localhost:8080/todo";

  
  useEffect(() => {
    fetchTodos();
  }, []);

  function fetchTodos() {
    fetch(BASE_URL)
      .then(res => res.json())
      .then(data => setTodos(data))
      .catch(err => console.error("Error fetching todos:", err));
  }

  function addTodo(e) {
    e.preventDefault();

    if (task.trim() === "") {
      return alert("Can't Empty"); 
    }

    fetch(BASE_URL, {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({ task: task })
    })
      .then(() => {
        setTask("");
        fetchTodos(); 
      })
      .catch(err => console.error("Error adding todo:", err));
  }
  function deleteTodo(id) {
    fetch(`${BASE_URL}/${id}`, {
      method: "DELETE"
    }).then(() => {
      fetchTodos(); 
    });
  }

  return (
    <div className="todolist">
      <h2>Todo App (React → Spring Boot)</h2>

      <form onSubmit={addTodo}>
        <input
          type="text"
          placeholder="ENTER TODO"
          value={task}
          onChange={(e) => setTask(e.target.value)}
        />
        <button type="submit" className="Add">ADD</button>
      </form>

      <hr />

      <ul className="list">
        {todos.map(todo => (
          <li key={todo.id}>{todo.task} <button onClick={()=>deleteTodo(todo.id)} className="Delete">DELETE</button></li>
        ))}
      </ul>
    </div>
  );
}

export default App;
