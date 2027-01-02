<script setup lang="ts">
import { ref } from "vue";
import { useRouter } from "vue-router";
import { userAuthStore } from "./stores/auth.ts";

const auth = userAuthStore();
const router = useRouter();
const error = ref("");
const busy = ref(false);

async function leave() {
  if (busy.value) return;
  busy.value = true;
  error.value = "";
  try {
    await auth.signOut();
    await router.replace("/login");
  } catch {
    error.value = "로그아웃 결과를 확인하려면 새로고침하세요.";
  } finally {
    busy.value = false;
  }
}
</script>

<template>
  <nav class="menu" aria-label="주 메뉴">
    <strong>파이코딩</strong>
    <template v-if="auth.user">
      <RouterLink to="/">할 일</RouterLink>
      <RouterLink
        to="/posts"
        :class="$route.path.startsWith(`/posts/`) ? `router-link-active` : undefined"
        >게시판</RouterLink
      >
      <span>{{ auth.user.username }}님</span>
      <button @click="leave" :disabled="busy">로그아웃</button>
    </template>
    <template v-else>
      <RouterLink to="/login">로그인</RouterLink>
      <RouterLink to="/signup">회원가입</RouterLink>
    </template>
  </nav>
  <RouterView :key="$route.path" />
</template>

<style>
.menu {
  max-width: 820px;
  margin: 24px auto 0;
  padding: 0 16px;
}
.menu strong {
  margin-right: auto;
}
.menu a {
  padding: 6px 10px;
  text-decoration: none;
  color: #35556a;
}
.menu .router-link-active {
  border-bottom: 3px solid #00735c;
  color: #00735c;
  font-weight: bold;
}
</style>
