import { http } from "./http.ts";

export async function getPosts(keyword: string, page: number) {
  const { data } = await http.get("/posts", {
    params: { keyword, page: page - 1 },
  });
  if (!Array.isArray(data?.items) || data.page !== page - 1) throw new Error("목록 응답 형식 오류");
  return data;
}

export async function getPost(id: string) {
  const { data } = await http.get("/posts/" + id);
  if (String(data?.id) !== id) throw new Error("상세 응답 형식 오류");
  return data;
}

export async function createPost(body: PostInput) {
  const { data } = await http.post("/posts", body);
  return data;
}

export async function updatePost(id: number, body: PostInput) {
  const { data } = await http.put(`/posts/${id}`, body);
  return data;
}

export async function deletePost(id: string) {
  await http.delete(`/posts/${id}`);
}
