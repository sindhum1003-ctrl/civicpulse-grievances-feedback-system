<template>
  <div style="padding:16px;">
    <h2>Welcome</h2>
    <p><router-link to="/login">Login</router-link> | <router-link to="/register">Register</router-link> | <router-link to="/submit">Submit Complaint</router-link></p>
  </div>
</template>
<script lang="ts">
export default { name: 'Home' };
</script>
