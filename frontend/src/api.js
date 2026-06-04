import axios from "axios";

// 백엔드 Spring Boot 서버 주소
const api = axios.create({
  baseURL: "http://localhost:8080/api",
  withCredentials: true, // 세션 쿠키 포함 (인증에 필수)
});

// ── 인증 ──────────────────────────────────────────────
export const signup = (data) => api.post("/signup", data);
export const login = (data) => api.post("/login", data);
export const logout = () => api.post("/logout");
export const fetchMe = () => api.get("/me");

// ── 투두 ──────────────────────────────────────────────
export const fetchTodos = () => api.get("/todos");
export const createTodo = (data) => api.post("/todos", data);
export const toggleTodo = (id) => api.patch(`/todos/${id}/toggle`);
export const deleteTodo = (id) => api.delete(`/todos/${id}`);

export default api;
