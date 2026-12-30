<script setup lang="ts">
import { ref } from "vue";

const project = "pycoding-practice";
const message = ref("버튼을 눌러 보세요.");

function changeMessage() {
  message.value = "안녕하세요, 파이코딩입니다!";
}
</script>

<template>
  <main class="greeting">
    <h1>{{ project }}</h1>
    <p>{{ message }}</p>
    <button type="button" @click="changeMessage">인사말 바꾸기</button>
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
</style>
