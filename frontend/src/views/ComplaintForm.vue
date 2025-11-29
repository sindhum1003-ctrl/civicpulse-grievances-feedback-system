<template>
  <div style="padding:16px;">
    <h3>Submit Complaint</h3>
    <input v-model="title" placeholder="title" /><br/>
    <textarea v-model="description" placeholder="description"></textarea><br/>
    <select v-model="category"><option>Roads</option><option>Sanitation</option><option>Water</option><option>Electricity</option><option>Other</option></select><br/>
    <select v-model="priority"><option value="LOW">Low</option><option value="MEDIUM">Medium</option><option value="HIGH">High</option></select><br/>
    <input type="file" multiple @change="onFiles" /><br/>
    <button @click="submit">Submit</button>
  </div>
</template>
<script lang="ts">
import { ref } from 'vue';
import axios from 'axios';
export default {
  setup(){
    const title=ref(''); const description=ref(''); const category=ref('Roads'); const priority=ref('LOW'); const files = ref<any[]>([]);
    const onFiles = (e:any) => files.value = Array.from(e.target.files || []);
    const submit = async () => {
      try {
        const token = localStorage.getItem('token');
        const fd = new FormData();
        fd.append('title', title.value); fd.append('description', description.value); fd.append('category', category.value); fd.append('priority', priority.value);
        files.value.forEach(f=>fd.append('images', f));
        const res = await axios.post('http://localhost:8081/api/complaints', fd, { headers: { Authorization: token?`Bearer ${token}`:'', 'Content-Type':'multipart/form-data' }});
        alert('Submitted id='+res.data.id);
        window.location.href='/my-complaints';
      } catch (e:any) { alert(e.response?.data?.message || 'Submit failed'); }
    };
    return { title, description, category, priority, onFiles, submit };
  }
}
</script>
