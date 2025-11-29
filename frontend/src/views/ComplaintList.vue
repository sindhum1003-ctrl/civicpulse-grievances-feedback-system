<template>
  <div style="padding:16px;">
    <h3>Complaints</h3>
    <button @click="load">Load</button>

    <ul style="margin-top:12px;">
      <li v-for="c in complaints" :key="c.id" style="margin-bottom:10px;">
        <b>{{ c.title }}</b> - {{ c.status }} - {{ c.priority }} <br/>
        <small>{{ c.category }}</small><br/>
        <button @click="toggleStatus(c)">Mark Resolved</button>
      </li>
    </ul>

    <div v-if="complaints.length === 0" style="margin-top:12px;">
      <i>No complaints found</i>
    </div>
  </div>
</template>

<script lang="ts">
import { ref } from 'vue';
import axios from 'axios';

export default {
  setup() {
    const complaints = ref<any[]>([]);

    const load = async () => {
      const token = localStorage.getItem('token');
      console.log('Token:', token);
      try {
        const res = await axios.get('http://localhost:8081/api/complaints/my', {
          headers: { Authorization: token ? `Bearer ${token}` : '' },
        });
        console.log('Response:', res.data);
        complaints.value = res.data;
      } catch (err: any) {
        console.error('Error while loading complaints:', err);
        alert(err.response?.data?.message || err.message || 'Failed to load complaints');
      }
    };

    const toggleStatus = async (c: any) => {
      const token = localStorage.getItem('token');
      try {
        await axios.patch(
          `http://localhost:8081/api/complaints/${c.id}/status`,
          null,
          {
            params: { status: 'RESOLVED' },
            headers: { Authorization: token ? `Bearer ${token}` : '' },
          }
        );
        alert('Updated');
        await load();
      } catch (err: any) {
        console.error('Error while updating status:', err);
        alert(err.response?.data?.message || err.message || 'Failed to update');
      }
    };

    return { complaints, load, toggleStatus };
  },
};
</script>
