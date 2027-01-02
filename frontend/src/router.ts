import { createRouter, createWebHistory } from "vue-router";
import PostListView from "./views/PostListView.vue";
import PostDetailView from "./views/PostDetailView.vue";
import PendingView from "./views/PendingView.vue";
import TodoView from "./views/TodoView.vue";
import SignupView from "./views/SignupView.vue";
import LoginView from "./views/LoginView.vue";
import { userAuthStore } from "./stores/auth";

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: "/", component: TodoView },
    { path: "/login", component: LoginView },
    { path: "/signup", component: SignupView },
    { path: "/posts", component: PostListView },
    { path: "/posts/:id", component: PostDetailView },
  ],
});

router.beforeEach((to) => {
  const auth = userAuthStore();
  if (!auth.user && !["/login", "/signup"].includes(to.path)) return "/login";
  if (auth.user && ["/login", "/signup"].includes(to.path)) return "/";
});

export default router;
