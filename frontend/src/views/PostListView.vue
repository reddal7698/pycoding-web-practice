<script setup lang="ts">
import { onMounted, ref } from "vue";
import { useRouter } from "vue-router";
import { getPosts } from "../api/posts";
import PostEditor from "../components/PostEditor.vue";
import { userAuthStore } from "../stores/auth.ts";

const auth = userAuthStore();
const writing = ref(false);
const posts = ref<PostRow[]>([]);
const loading = ref(true);
const error = ref("");
const router = useRouter();

async function load() {
  loading.value = true;
  error.value = "";
  try {
    posts.value = await getPosts();
  } catch {
    error.value = "목록을 불러오지 못했습니다.";
  } finally {
    loading.value = false;
  }
}

function added(saved: PostDetail) {
  writing.value = false;
  router.push(`/posts/${saved.id}`);
}

onMounted(load);
</script>
<template>
  <main class="board">
    <header>
      <h1>스터디 게시판</h1>
      <strong>최근 글 10건 까지</strong>
    </header>
    <!-- <button v-if="!writing" @click="writing = true">글쓰기</button> -->
    <!-- <PostEditor v-if="writing" @cancel="writing = false" @saved="added" /> -->
    <template v-if="auth.user">
      <button v-if="!writing" @click="writing = true">글쓰기</button>
      <PostEditor v-if="writing" @cancel="writing = false" @saved="added" />
    </template>
    <p v-if="loading" role="status">목록을 불러오는 중입니다.</p>
    <div v-else-if="error" role="alert">{{ error }} <button @click="load">다시 시도</button></div>
    <p v-else-if="posts.length === 0">등록된 글이 없습니다.</p>
    <ul v-else>
      <li v-for="post in posts" :key="post.id">
        <span class="number">{{ post.id }}</span>
        <RouterLink :to="`/posts/${post.id}`">{{ post.title }}</RouterLink>
        <small>{{ post.author }} - {{ post.createdAt.slice(0, 10) }}</small>
      </li>
    </ul>
  </main>
</template>
