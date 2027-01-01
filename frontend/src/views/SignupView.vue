<script setup lang="ts">
import axios from "axios";
import { reactive, ref } from "vue";
import { signup } from "../api/members";

const form = reactive({ username: "", password: "", passwordConfirm: "" });
const fields = [
  {
    key: "username",
    label: "아이디",
    type: "text",
    hint: "영문 소문자로 시작하는 소문자와 숫자 4~20자",
  },
  {
    key: "password",
    label: "비밀번호",
    type: "password",
    hint: "15~128자",
  },
  {
    key: "passwordConfirm",
    label: "비밀번호 확인",
    type: "password",
    hint: "비밀번호를 한 번 더 입력하세요.",
  },
] as const;

const errors = ref<Record<string, string>>({});
const notice = ref("");
const busy = ref(false);
const joined = ref("");

function clearError(key: string) {
  delete errors.value[key];
  if (key === "password") delete errors.value.passwordConfirm;
  notice.value = "";
}

async function submit() {
  if (busy.value || joined.value) return;
  busy.value = true;
  errors.value = {};
  notice.value = "";
  try {
    const member = await signup({ ...form });
    joined.value = member.username;
    form.username = "";
    form.password = "";
    form.passwordConfirm = "";
  } catch (cause) {
    const error = axios.isAxiosError(cause)
      ? cause
      : { response: undefined, message: String(cause) };
    const res = error.response;
    if (res?.status === 400 || res?.status === 409) {
      errors.value = res.data?.errors ?? {};
      notice.value = res.data?.message ?? "입력값을 확인해 주세요.";
    } else {
      notice.value = "가입 결과를 확인할 수 없습니다. 서버 연결을 확인해 주세요.";
    }
  } finally {
    busy.value = false;
  }
}
</script>
<template>
  <main class="signup">
    <h1>회원가입</h1>
    <section v-if="joined" role="status">
      <h2>{{ joined }}님, 가입을 마쳤습니다.</h2>
      <p>아직 로그인하지 않은 상태입니다.</p>
      <RouterLink to="/">할 일 화면으로 돌아가기</RouterLink>
    </section>
    <form v-else @submit.prevent="submit" novalidate>
      <div v-for="field in fields" :key="field.key">
        <label :for="field.key">{{ field.label }}</label>
        <input
          :id="field.key"
          :name="field.key"
          :type="field.type"
          v-model="form[field.key]"
          :disabled="busy"
          required
          :autocomplete="field.type === 'text' ? 'username' : 'new-password'"
          :aria-invalid="!!errors[field.key]"
          :aria-describedby="field.key + '-info'"
          @input="clearError(field.key)"
        />
        <small :id="field.key + '-info'" :class="{ danger: errors[field.key] }">
          {{ errors[field.key] || field.hint }}
        </small>
      </div>
      <p v-if="notice" role="alert">{{ notice }}</p>
      <button type="submit" :disabled="busy">{{ busy ? "가입 중..." : "가입하기" }}</button>
    </form>
  </main>
</template>

<style scoped>
.signup {
  max-width: 560px;
}
form,
form div {
  display: grid;
  grid-template-columns: minmax(0, 1fr);
}
form {
  gap: 18px;
  margin-bottom: 0;
}
form div {
  gap: 5px;
}
input[aria-invalid="true"] {
  border: 2px solid #a32c2c;
}
p {
  margin: 0;
}
section {
  padding: 18px;
  margin-top: 20px;
  background: #e4f7ef;
}
h2 {
  color: #00735c;
  font-size: 21px;
  margin-top: 0;
  overflow-wrap: anywhere;
}
a {
  display: inline-block;
  margin-top: 18px;
  color: #006350;
}
</style>
