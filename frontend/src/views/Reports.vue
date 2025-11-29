<template>
  <div style="padding:16px;">
    <h3>Reports</h3>
    <button @click="load">Load Summary</button>
    <pre>{{ summary }}</pre>
    <button @click="exportCsv">Export CSV</button>
  </div>
</template>
<script lang="ts">
import { ref } from 'vue';
import axios from 'axios';
export default {
  setup(){
    const summary = ref(null);
    const load = async () => {
      const token = localStorage.getItem('token');
      const res = await axios.get('http://localhost:8080/api/reports/summary', { headers: { Authorization: token?`Bearer ${token}`:'' }});
      summary.value = res.data;
    };
    const exportCsv = async () => {
      const token = localStorage.getItem('token');
      const res = await axios.get('http://localhost:8080/api/reports/export', { responseType:'blob', headers: { Authorization: token?`Bearer ${token}`:'' }});
      const url = window.URL.createObjectURL(new Blob([res.data]));
      const a = document.createElement('a'); a.href = url; a.download='complaints_export.csv'; a.click();
    };
    return { summary, load, exportCsv };
  }
}
</script>
