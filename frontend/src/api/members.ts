import { http } from "./http.ts";

export async function signup(form: SignupInput) {
  const { data } = await http.post("/members", form);
  if (!data?.id || data.username !== form.username) {
    throw new Error("가입 응답 형식을 확인하세요.");
  }
  return data;
}
