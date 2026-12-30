<script setup lang="ts">
import { onMounted, ref } from "vue";
import axios from "axios";

const project = "pycoding-practice";
const message = ref("");
const loading = ref(false);
const error = ref("");

async function loadGreeting() {
  loading.value = true;
  error.value = "";
  try {
    const response = await axios.get("/api/greeting");
    if (typeof response.data?.message !== "string") {
      error.value = "응답에서 인사말을 찾을 수 없습니다.";
      return;
    }
    message.value = response.data.message;
  } catch (err) {
    if (axios.isAxiosError(err)) {
      const status = err.response?.status;

      error.value = status
        ? "인사말 요청에 실패했습니다. HTTP " + status
        : "서버에 연결할 수 없습니다.";
    } else {
      error.value = "알 수 없는 오류가 발생했습니다.";
    }
  } finally {
    loading.value = false;
  }
}

onMounted(loadGreeting);
</script>

<template>
  <main class="greeting">
    <h1>{{ project }}</h1>
    <p v-if="loading">인사말을 불러오는 중입니다.</p>
    <p v-else-if="error" role="alert">{{ error }}</p>
    <p v-else>{{ message }}</p>
    <button type="button" :disabled="loading" @click="loadGreeting">다시 불러오기</button>
  </main>
</template>

<style scoped>
.greeting {
  padding: 24px;
}

.greeting button {
  padding: 8px 16px;
  color: white;
  background: #00735c;
  border: 0;
  border-radius: 6px;
  cursor: pointer;
}

.greeting button:disabled {
  opacity: 0.5;
  cursor: wait;
}

.greeting [role="alert"] {
  color: #a52a2a;
}
</style>
