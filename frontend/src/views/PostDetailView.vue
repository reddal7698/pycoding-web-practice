<script setup lang="ts">
import axios from "axios";
import { computed, onMounted, ref } from "vue";
import { useRoute, useRouter } from "vue-router";
import { getPost, deletePost } from "../api/posts.ts";
import PostEditor from "../components/PostEditor.vue";
import { userAuthStore } from "../stores/auth.ts";

const editing = ref(false);

const id = String(useRoute().params.id ?? "");
const post = ref<PostDetail | null>(null);
const auth = userAuthStore();
const canEdit = computed(
  () => !!auth.user && !!post.value && auth.user.username === post.value.author,
);
const loading = ref(true);
const error = ref("");

async function load() {
  loading.value = true;
  error.value = "";
  try {
    if (!/^[1-9][0-9]*$/.test(id)) {
      error.value = "게시글 번호는 양의 정수로 입력하세요";
      return;
    }
    post.value = await getPost(id);
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    error.value =
      err.response?.status === 404 ? "게시글을 찾을 수 없습니다." : "글을 불러오지 못했습니다.";
  } finally {
    loading.value = false;
  }
}

function modified(saved: PostDetail) {
  post.value = saved;
  editing.value = false;
}

const router = useRouter();
const confirming = ref(false);
const deleting = ref(false);
const deleteError = ref("");

async function remove() {
  if (!confirming.value || deleting.value) return;
  deleting.value = true;
  deleteError.value = "";
  try {
    await deletePost(id);
    await router.replace("/posts");
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    deleteError.value =
      err.response?.data?.message || "삭제 결과를 확인할 수 없습니다. 목록을 확ㅇ니 하세요.";
  } finally {
    deleting.value = false;
    confirming.value = false;
  }
}

onMounted(load);
</script>
<template>
  <main class="board">
    <header>
      <h1>게시글 상세</h1>
      <RouterLink to="/posts">목록으로</RouterLink>
    </header>
    <p v-if="loading" role="status">글을 불러오는 중입니다.</p>
    <div v-else-if="error" role="alert">{{ error }} <button @click="load">다시 시도</button></div>
    <template v-else-if="post">
      <article>
        <h2>{{ post.title }}</h2>
        <small>{{ post.author }} - {{ post.createdAt.replace("T", " ") }}</small>
        <p class="body">{{ post.content }}</p>
      </article>
      <template v-if="canEdit">
        <div v-if="!editing && !confirming" class="actions">
          <button
            @click="
              editing = true;
              deleteError = ``;
            "
          >
            수정
          </button>
          <button
            class="danger"
            @click="
              confirming = true;
              deleteError = ``;
            "
          >
            삭제
          </button>
        </div>
        <PostEditor v-if="editing" :initial="post" @cancel="editing = false" @saved="modified" />
        <section v-if="confirming" class="confirm">
          <strong>"{{ post.title }}" 글을 삭제할까요?</strong>
          <p>삭제하면 되돌릴 수 없습니다.</p>
          <div class="actions">
            <button :disabled="deleting" @click="confirming = false">취소</button>
            <button :disabled="deleting" class="danger" @click="remove">
              {{ deleting ? "삭제 중..." : "삭제 확정" }}
            </button>
          </div>
        </section>
        <p v-if="deleteError" role="alert">{{ deleteError }}</p>
      </template>
      <small v-else>작성자만 수정하거나 삭제할 수 있습니다.</small>
    </template>
  </main>
</template>
