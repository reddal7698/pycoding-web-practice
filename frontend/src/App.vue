<script setup lang="ts"></script>

<template>
  <nav class="menu" aria-label="주 메뉴">
    <strong>파이코딩</strong>
    <RouterLink to="/">할 일</RouterLink>
    <RouterLink to="/signup">회원가입</RouterLink>
  </nav>
  <RouterView />
</template>

<style>
.menu {
  max-width: 820px;
  margin: 24px auto 0;
  padding: 0 16px;
}
.menu strong {
  margin-right: auto;
}
.menu a {
  padding: 6px 10px;
  text-decoration: none;
  color: #35556a;
}
.menu .router-link-active {
  border-bottom: 3px solid #00735c;
  color: #00735c;
  font-weight: bold;
}
</style>
