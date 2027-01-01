<script setup lang="ts">
import axios from "axios";
import { computed, onMounted, ref } from "vue";
import { getTodos, createTodo, updateTodo, deleteTodo, setCompleted } from "../api/todos";

const todos = ref<TodoItem[]>([]);
const loading = ref(true);
const loadError = ref("");

async function loadTodos() {
  loading.value = true;
  loadError.value = "";
  try {
    todos.value = await getTodos();
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    loadError.value = err.response?.data?.message || err.message;
  } finally {
    loading.value = false;
  }
}

onMounted(loadTodos);

const title = ref("");
const dueDate = ref("");
const editingId = ref<number | null>(null);
const busy = ref(false);
const error = ref("");

function startEdit(todo: TodoItem) {
  editingId.value = todo.id;
  title.value = todo.title;
  dueDate.value = todo.dueDate ?? "";
  error.value = "";
}

function resetForm() {
  editingId.value = null;
  title.value = "";
  dueDate.value = "";
  error.value = "";
}

function replaceTodo(saved: TodoItem) {
  todos.value = todos.value.map((todo) => (todo.id === saved.id ? saved : todo));
}

function showError(err: unknown) {
  if (!axios.isAxiosError(err)) {
    error.value = String(err);
    return;
  }
  const body = err.response?.data;
  error.value =
    body?.errors?.title ||
    body?.message ||
    "저장 결과를 확인할 수 없습니다. 목록을 다시 확인하세요.";
}

async function submit() {
  if (busy.value) return;
  const body = { title: title.value.trim(), dueDate: dueDate.value || null };
  if (!body.title) {
    error.value = "할 일 제목을 입력해 주세요";
    return;
  }
  error.value = "";
  busy.value = true;
  try {
    if (editingId.value === null) {
      const saved = await createTodo(body);
      todos.value.unshift(saved);
    } else {
      const current = todos.value.find((todo) => todo.id === editingId.value);
      const saved = await updateTodo(current.id, {
        ...body,
        completed: current?.completed,
      });
      replaceTodo(saved);
    }
    resetForm();
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    showError(err);
  } finally {
    busy.value = false;
  }
}

async function removeTodo(todo: TodoItem) {
  if (busy.value || !window.confirm("'" + todo.title + "'을 삭제할까요?")) return;
  busy.value = true;
  error.value = "";
  try {
    await deleteTodo(todo.id);
    todos.value = todos.value.filter((item) => item.id !== todo.id);
  } catch (cause) {
    const err = axios.isAxiosError(cause) ? cause : { response: undefined, message: String(cause) };
    showError(err);
  } finally {
    busy.value = false;
  }
}

async function toggleTodo(todo: TodoItem, event: Event) {
  if (!(event.target instanceof HTMLInputElement)) return;
  const next = event.target.checked;
  event.target.checked = todo.completed;
  if (busy.value) return;
  busy.value = true;
  error.value = "";
  try {
    const saved = await setCompleted(todo.id, next);
    replaceTodo(saved);
  } catch (err) {
    showError(err);
  } finally {
    busy.value = false;
  }
}

const filter = ref("all");
const filters = [
  { key: "all", label: "전체" },
  { key: "active", label: "진행 중" },
  { key: "done", label: "완료" },
];

const remaining = computed(() => todos.value.filter((todo) => !todo.completed).length);

const visibleTodos = computed(() => {
  if (filter.value === "active") return todos.value.filter((todo) => !todo.completed);
  if (filter.value === "done") return todos.value.filter((todo) => todo.completed);
  return todos.value;
});
</script>

<template>
  <main>
    <h1>내 할 일</h1>
    <strong v-if="!loading && !loadError" aria-live="polite">남은 할일 {{ remaining }}개</strong>
    <form @submit.prevent="submit">
      <label
        >제목
        <input v-model="title" placeholder="할 일을 입력하세요" />
      </label>
      <label
        >마감일
        <input v-model="dueDate" type="date" />
      </label>
      <button type="submit" :disabled="busy">
        {{ editingId === null ? "추가" : "수정" }}
      </button>
      <button v-if="editingId !== null" type="button" :disabled="busy" @click="resetForm">
        취소
      </button>
    </form>
    <p v-if="error" role="alert">{{ error }}</p>
    <nav v-if="!loading && !loadError" aria-label="할 일 필터">
      <button
        v-for="option in filters"
        :key="option.key"
        type="button"
        :aria-pressed="filter === option.key"
        :disabled="busy || editingId !== null"
        @click="filter = option.key"
      >
        {{ option.label }}
      </button>
    </nav>
    <p v-if="loading">목록을 불러오는 중입니다.</p>
    <div v-else-if="loadError" role="alert">
      {{ loadError }}
      <button type="button" @click="loadTodos">다시 시도</button>
    </div>
    <p v-else-if="todos.length === 0">아직 등록한 할 일이 없습니다.</p>
    <p v-else-if="visibleTodos.length === 0">선택한 조건에 맞는 할 일이 없습니다.</p>
    <ul v-else>
      <li v-for="todo in visibleTodos" :key="todo.id">
        <label class="item">
          <input
            type="checkbox"
            :checked="todo.completed"
            :disabled="busy || editingId !== null"
            @click="toggleTodo(todo, $event)"
          />
          <span :class="{ done: todo.completed }">{{ todo.title }}</span>
        </label>
        <small>{{ todo.dueDate || "마감일 없음" }}</small>
        <div class="actions">
          <button type="button" :disabled="busy || editingId !== null" @click="startEdit(todo)">
            수정
          </button>
          <button
            type="button"
            class="danger"
            :disabled="busy || editingId !== null"
            @click="removeTodo(todo)"
          >
            삭제
          </button>
        </div>
      </li>
    </ul>
  </main>
</template>

<style scoped></style>
