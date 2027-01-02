<script setup lang="ts">
import { computed, ref, watch } from "vue";
import { useRoute, useRouter } from "vue-router";
import { userAuthStore } from "../stores/auth.ts";
import { getPosts } from "../api/posts.ts";
import PostEditor from "../components/PostEditor.vue";

const auth = userAuthStore();
const router = useRouter();
const writing = ref(false);
const draft = ref("");
const keyword = ref("");
const page = ref(1);
const pages = ref(0);
const total = ref(0);
const posts = ref<PostRow[]>([]);
const loading = ref(true);
const error = ref("");
let latest = 0;

const numbers = computed(() => {
  const start = Math.max(1, Math.min(page.value - 2, pages.value - 4));
  return Array.from({ length: Math.min(5, pages.value) }, (_, i) => start + i);
});

async function load() {
  const ticket = ++latest;
  loading.value = true;
  error.value = "";
  try {
    const data = await getPosts(keyword.value, page.value);
    if (ticket !== latest) return;
    const last = Math.max(1, data.totalPages);
    if (page.value > last) {
      move(last, keyword.value, true);
      return;
    }
    posts.value = data.items;
    total.value = data.totalElements;
    pages.value = data.totalPages;
  } catch {
    if (ticket === latest) error.value = "목록을 불러오지 못했습니다.";
  } finally {
    if (ticket === latest) loading.value = false;
  }
}

const route = useRoute();

function queryFor(n: number, word: string) {
  const query: Record<string, string> = {};
  if (word) query.keyword = word;
  if (n > 1) query.page = String(n);
  return query;
}

function move(next: number, word = keyword.value, replace = false) {
  const target = { path: "/posts", query: queryFor(next, word.trim()) };
  if (router.resolve(target).fullPath === route.fullPath) {
    draft.value = keyword.value;
    load();
  } else if (replace) {
    router.replace(target);
  } else {
    router.push(target);
  }
}

function detailLink(id: number) {
  return { path: `/posts/${id}`, query: queryFor(page.value, keyword.value) };
}

watch(
  () => route.fullPath,
  () => {
    if (route.path !== "/posts") return;
    const raw = route.query.keyword;
    const word = typeof raw === "string" && raw.trim().length <= 100 ? raw.trim() : "";
    const p = route.query.page;
    const n =
      typeof p === "string" && /^[1-9][0-9]*$/.test(p) && Number(p) <= 1000000 ? Number(p) : 1;
    const target = { path: "/posts", query: queryFor(n, word) };
    if (router.resolve(target).fullPath !== route.fullPath) {
      router.replace(target);
      return;
    }
    page.value = n;
    keyword.value = word;
    draft.value = word;
    load();
  },
  { immediate: true },
);

function added(saved: PostDetail) {
  writing.value = false;
  router.push(detailLink(saved.id));
}
</script>

<template>
  <main class="board">
    <header>
      <h1>스터디 게시판</h1>
      <button v-if="auth.user && !writing" @click="writing = true">글쓰기</button>
    </header>
    <PostEditor v-if="auth.user && writing" @cancel="writing = false" @saved="added" />
    <form class="search" role="search" @submit.prevent="move(1, draft)">
      <input v-model="draft" type="search" maxlength="100"
             placeholder="제목 또는 본문 검색" aria-label="제목 또는 본문 검색" />
      <button type="submit">검색</button>
      <button type="button" @click="move(1, ``)">초기화</button>
    </form>
    <p v-if="loading" role="status">목록을 불러오는 중입니다.</p>
    <div v-else-if="error" role="alert">
      {{ error }} <button @click="load">다시 시도</button>
    </div>
    <p v-else-if="!posts.length" role="status">
      {{ keyword ? "검색 결과가 없습니다." : "등록된 글이 없습니다." }}
    </p>
    <template v-else>
      <p class="summary" role="status">
        <strong v-if="keyword">‘{{ keyword }}’</strong>
        총 {{ total }}건 · {{ page }} / {{ pages }}쪽
      </p>
      <ul>
        <li v-for="post in posts" :key="post.id">
          <span class="number">{{ post.id }}</span>
          <RouterLink :to="detailLink(post.id)">{{ post.title }}</RouterLink>
          <small>{{ post.author }} · {{ post.createdAt.slice(0, 10) }}</small>
        </li>
      </ul>
      <nav v-if="pages > 1" class="pages" aria-label="게시글 페이지">
        <button :disabled="page === 1" @click="move(page - 1)">이전</button>
        <button v-for="n in numbers" :key="n"
                :aria-current="n === page ? `page` : undefined"
                @click="move(n)">{{ n }}</button>
        <button :disabled="page === pages" @click="move(page + 1)">다음</button>
      </nav>
    </template>
  </main>
</template>
