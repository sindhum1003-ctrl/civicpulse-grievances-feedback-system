<template>
  <div style="padding:16px;">
    <h3>Register</h3>
    <input v-model="name" placeholder="name" /><br/>
    <input v-model="email" placeholder="email" /><br/>
    <input v-model="password" type="password" placeholder="password" /><br/>
    <button @click="register">Register</button>
  </div>
</template>
<script lang="ts">
import { ref } from 'vue';
import axios from 'axios';
export default {
  setup(){
    const name=ref(''); const email=ref(''); const password=ref('');
    const register = async () => {
      try {
        const res = await axios.post('http://localhost:8081/api/auth/register', { name: name.value, email: email.value, password: password.value });
        localStorage.setItem('token', res.data.token);
        alert('Registered');
        window.location.href = '/my-complaints';
      } catch (e:any) { alert(e.response?.data?.message || 'Register failed'); }
    };
    return { name, email, password, register };
  }
}
</script>
