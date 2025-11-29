import { createRouter, createWebHistory } from 'vue-router';
import Home from './views/Home.vue';
import Login from './views/Login.vue';
import Register from './views/Register.vue';
import Submit from './views/ComplaintForm.vue';
import List from './views/ComplaintList.vue';
import Admin from './views/AdminDashboard.vue';
import Reports from './views/Reports.vue';

const routes = [
  { path: '/', component: Home },
  { path: '/login', component: Login },
  { path: '/register', component: Register },
  { path: '/submit', component: Submit },
  { path: '/my-complaints', component: List },
  { path: '/admin', component: Admin },
  { path: '/reports', component: Reports }
];

export default createRouter({ history: createWebHistory(), routes });
