<script setup lang="ts">
import axios from "axios";

import { ref } from "vue";
import PostForm from "./PostForm.vue";
import { createPost, updatePost } from "../api/posts";

const props = defineProps({ initial: { type: Object, default: null } });
const emit = defineEmits(["cancel", "saved"]);
const busy = ref(false);
const errors = ref<Record<string, string>>({});
const message = ref("");

async function save(body: PostInput) {
  if (busy.value) return;
  busy.value = true;
  errors.value = {};
  message.value = "";
  try {
    const saved = props.initial ? await updatePost(props.initial.id, body) : await createPost(body);
    emit("saved", saved);
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    const res = err.response;
    errors.value = res?.data?.errors ?? {};
    message.value =
      res?.data?.message ||
      (res?.status === 403
        ? "요청이 거절됐습니다. 로그인 상태와 권한을 확인하세요."
        : "저장 결과를 확ㅇ니할 수 없습니다. 목록을 먼저 확인하세요.");
  } finally {
    busy.value = false;
  }
}
</script>

<template>
  <PostForm
    :initial="initial"
    :errors="errors"
    :busy="busy"
    @save="save"
    @cancel="emit(`cancel`)"
  />
  <p v-if="message" role="alert">{{ message }}</p>
</template>
