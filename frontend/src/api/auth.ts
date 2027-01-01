import { http } from "./http.ts";

export async function login(username: string, password: string) {
  await http.post("/login", new URLSearchParams({ username, password }));
}

export async function currentUser() {
  const { data } = await http.get("/me");
  return data;
}

export async function logout() {
  await http.post("/logout");
}
