import { createApp } from "vue";
import { createPinia } from "pinia";
import "./todo.css";
import "./board.css";
import App from "./App.vue";
import router from "./router.ts";
import { userAuthStore } from "./stores/auth.ts";
import { http } from "./api/http.ts";

async function start() {
  const app = createApp(App);
  app.use(createPinia());
  const auth = userAuthStore();
  await auth.restore();

  http.interceptors.response.use(
    (response) => response,
    (error) => {
      if (error.response?.status === 401 && auth.user) {
        auth.user = null;
        router.replace("/login");
      }
      return Promise.reject(error);
    },
  );
  app.use(router).mount("#app");
}

start().catch(() => {
  document.getElementById("app")!.textContent =
    "시작할 수 없습니다. 서버와 프로젝트 설정을 확인하고 새로고침하세요.";
});
