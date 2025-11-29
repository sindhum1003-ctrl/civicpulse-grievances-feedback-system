<template>
  <div style="padding:16px;">
    <h3>Admin Dashboard</h3>
    <button @click="load">Load Complaints</button>
    <ul>
      <li v-for="c in complaints" :key="c.id">
        <b>{{ c.title }}</b> - {{ c.status }} 
        <button @click="assign(c.id)">Assign</button>
      </li>
    </ul>
  </div>
</template>
<script lang="ts">
import { ref } from 'vue';
import axios from 'axios';
export default {
  setup(){
    const complaints = ref<any[]>([]);
    const load = async () => {
      const token = localStorage.getItem('token');
      const res = await axios.get('http://localhost:8080/api/admin/complaints', { headers: { Authorization: token?`Bearer ${token}`:'' }});
      complaints.value = res.data;
    };
    const assign = async (id:number) => {
      const officerId = prompt('Enter officer user id:');
      const token = localStorage.getItem('token');
      await axios.post(`http://localhost:8080/api/admin/complaint/${id}/assign`, null, { params: { officerId }, headers: { Authorization: token?`Bearer ${token}`:'' }});
      alert('Assigned');
      load();
    };
    return { complaints, load, assign };
  }
}
</script>
