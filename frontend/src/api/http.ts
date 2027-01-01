import axios from "axios";

export const http = axios.create({ baseURL: "/api" });

http.interceptors.request.use(async (config) => {
  if (["post", "put", "patch", "delete"].includes(config.method ?? "")) {
    const { data } = await http.get("/csrf");
    config.headers.set(data.headerName, data.token);
  }
  return config;
});
