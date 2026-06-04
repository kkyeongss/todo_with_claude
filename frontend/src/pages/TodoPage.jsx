import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import {
  fetchTodos,
  createTodo,
  toggleTodo,
  deleteTodo,
  logout,
} from "../api";

export default function TodoPage({ user, onLogout }) {
  const [todos, setTodos] = useState([]);
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  const loadTodos = async () => {
    try {
      const res = await fetchTodos();
      setTodos(res.data);
    } catch {
      // 세션 만료 등 → 로그인으로
      navigate("/login");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadTodos();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const handleAdd = async (e) => {
    e.preventDefault();
    if (!title.trim()) return;
    await createTodo({ title, description });
    setTitle("");
    setDescription("");
    loadTodos();
  };

  const handleToggle = async (id) => {
    await toggleTodo(id);
    loadTodos();
  };

  const handleDelete = async (id) => {
    if (!window.confirm("삭제할까요?")) return;
    await deleteTodo(id);
    loadTodos();
  };

  const handleLogout = async () => {
    await logout();
    onLogout();
    navigate("/login");
  };

  return (
    <>
      <header>
        <h1>🗒️ Todo List</h1>
        <div className="user-info">
          <span>{user?.nickname}님 안녕하세요 👋</span>
          <button onClick={handleLogout}>로그아웃</button>
        </div>
      </header>

      <div className="container">
        <form className="add-box" onSubmit={handleAdd}>
          <div className="form-group">
            <input
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              placeholder="할일 제목 *"
              required
            />
          </div>
          <div className="row">
            <input
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              placeholder="설명 (선택)"
            />
            <button className="btn" type="submit">
              추가
            </button>
          </div>
        </form>

        {loading ? (
          <p className="loading">불러오는 중...</p>
        ) : todos.length === 0 ? (
          <p className="empty">등록된 할일이 없습니다.</p>
        ) : (
          todos.map((todo) => (
            <div
              key={todo.id}
              className={todo.done ? "todo-card done" : "todo-card"}
            >
              <input
                type="checkbox"
                checked={todo.done}
                onChange={() => handleToggle(todo.id)}
              />
              <div className="todo-info">
                <div className="title">{todo.title}</div>
                {todo.description && (
                  <div className="desc">{todo.description}</div>
                )}
              </div>
              <button
                className="btn-delete"
                onClick={() => handleDelete(todo.id)}
              >
                삭제
              </button>
            </div>
          ))
        )}
      </div>
    </>
  );
}
