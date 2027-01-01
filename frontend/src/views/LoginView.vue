<script setup lang="ts">
import axios from "axios";

import { ref } from "vue";
import { useRouter } from "vue-router";
import { userAuthStore } from "../stores/auth.ts";

const router = useRouter();
const auth = userAuthStore();

const username = ref("");
const password = ref("");
const busy = ref(false);
const error = ref("");

async function submit() {
  if (busy.value) return;
  busy.value = true;
  error.value = "";
  try {
    await auth.signIn(username.value, password.value);
    await router.replace("/");
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    const status = err.response?.status;
    error.value =
      status === 401
        ? "아이디 또는 비밀번호를 확인해 주세요."
        : status === 403
          ? "요청이 거절됐습니다. 새로고침해 주세요."
          : "서버 연결과 로그인 상태를 확인해 주세요.";
  } finally {
    password.value = "";
    busy.value = false;
  }
}

// async function leave() {
//   try {
//     await logout();
//     user.value = null;
//   } catch {
//     error.value = "로그아웃 결과를 확인해 주세요.";
//   }
// }
</script>

<template>
  <main class="login">
    <h1>로그인</h1>
    <form @submit.prevent="submit">
      <label
        >아이디
        <input v-model="username" autocomplete="username" required :disabled="busy" />
      </label>
      <label
        >비밀번호
        <input
          type="password"
          v-model="password"
          autocomplete="current-password"
          required
          :disabled="busy"
        />
      </label>
      <button type="submit" :disabled="busy">{{ busy ? "확인 중..." : "로그인" }}</button>
    </form>
    <p v-if="error" role="alert">{{ error }}</p>
  </main>
</template>

<style scoped>
.login {
  max-width: 500px;
}
form {
  display: grid;
  grid-template-columns: minmax(0, 1fr);
  gap: 18px;
}
section {
  margin-top: 18px;
  background: #e4f7ef;
  padding: 16px;
}
</style>
