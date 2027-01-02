<script setup lang="ts">
import { ref } from "vue";

const props = defineProps({
  initial: { type: Object, default: null },
  errors: { type: Object, default: () => ({}) },
  busy: Boolean,
});
const emit = defineEmits(["save", "cancel"]);
const title = ref(props.initial?.title ?? "");
const content = ref(props.initial?.content ?? "");

function submit() {
  if (!props.busy) emit("save", { title: title.value, content: content.value });
}
</script>
<template>
  <form @submit.prevent="submit" novalidate>
    <label
      >제목
      <input
        v-model="title"
        :disabled="busy"
        required
        :aria-invalid="!!errors.title"
        aria-describedby="title-info"
      />
    </label>
    <small id="title-info" :class="{ danger: errors.title }">
      {{ errors.title || "100자 이내" }}
    </small>
    <label
      >본문
      <textarea
        v-model="content"
        rows="5"
        :disabled="busy"
        required
        :aria-invalid="!!errors.content"
        aria-describedby="content-info"
      ></textarea>
    </label>
    <small id="content-info" :class="{ danger: errors.content }">
      {{ errors.content || "5000자 이내" }}
    </small>
    <div class="actions">
      <button type="submit" :disabled="busy">
        {{ busy ? "저장 중..." : initial ? "수정 저장" : "등록" }}
      </button>
      <button type="button" :disabled="busy" @click="emit(`cancel`)">취소</button>
    </div>
  </form>
</template>
