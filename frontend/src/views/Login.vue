<template>
  <div style="padding:16px;">
    <h3>Login</h3>
    <input v-model="email" placeholder="email" /><br />
    <input v-model="password" type="password" placeholder="password" /><br />
    <button @click="login">Login</button>
  </div>
</template>

<script lang="ts">
import { ref } from 'vue';
import axios from 'axios';

export default {
  setup() {
    const email = ref('');
    const password = ref('');

    const login = async () => {
      try {
        const res = await axios.post('http://localhost:8081/api/auth/login', {
          email: email.value,
          password: password.value,
        });

        console.log('Response:', res.data); // 👈 See backend output in console

        if (!res.data.token) {
          alert('No token returned — backend login failed');
          return;
        }

        localStorage.setItem('token', res.data.token);
        localStorage.setItem('role', res.data.role);
        localStorage.setItem('name', res.data.name);
        alert('Logged in successfully!');
        window.location.href = '/my-complaints';
      } catch (e: any) {
        console.error('Error:', e.response ? e.response.data : e.message);
        alert(e.response?.data?.message || 'Login failed');
      }
    };

    return { email, password, login };
  },
};
</script>
