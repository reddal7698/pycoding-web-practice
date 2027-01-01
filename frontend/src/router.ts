import { createRouter, createWebHashHistory, createWebHistory } from "vue-router";
import TodoView from "./views/TodoView.vue";
import SignupView from "./views/SignupView.vue";

export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: "/", component: TodoView },
    { path: "/signup", component: SignupView },
  ],
});
