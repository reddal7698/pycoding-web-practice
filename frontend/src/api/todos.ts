import axios from "axios";

const http = axios.create({ baseURL: "/api" });

export async function getTodos() {
  const { data } = await http.get("/todos");
  if (!Array.isArray(data)) {
    throw new Error("목록 응답이 배열이 아닙니다. 프록시 설정을 확인하세요.");
  }
  return data;
}

export async function createTodo(body: TodoInput) {
  const { data } = await http.post("/todos", body);
  return data;
}

export async function updateTodo(id: number, body: TodoInput & { completed: boolean }) {
  const { data } = await http.put("/todos/" + id, body);
  return data;
}

export async function deleteTodo(id: number) {
  await http.delete("/todos/" + id);
}

export async function setCompleted(id: number, completed: boolean) {
  const { data } = await http.patch("/todos/" + id, { completed });
  return data;
}
