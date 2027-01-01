import axios from "axios";
import { defineStore } from "pinia";
import { ref } from "vue";
import { currentUser, login, logout } from "../api/auth.ts";

export const userAuthStore = defineStore("auth", () => {
  const user = ref<SignedUser | null>(null);

  async function restore() {
    try {
      user.value = await currentUser();
    } catch (cause) {
      const err = axios.isAxiosError(cause)
        ? cause
        : { response: undefined, message: String(cause) };
      user.value = null;
      if (err.response?.status !== 401) throw err;
    }
  }

  async function signIn(name: string, password: string) {
    await login(name, password);
    user.value = await currentUser();
  }

  async function signOut() {
    await logout();
    user.value = null;
  }

  return { user, restore, signIn, signOut };
});
