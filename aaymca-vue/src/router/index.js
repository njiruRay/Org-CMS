import { createRouter, createWebHistory } from 'vue-router'

import HomeView from '../views/HomeView.vue'
import AboutView from '../views/AboutView.vue'
import WhatWeDoView from '../views/WhatWeDoView.vue'
import MembersView from '../views/MembersView.vue'
import PartnersView from '../views/PartnersView.vue'
import NewsBlogsView from '../views/NewsBlogsView.vue'
import NewsletterView from '../views/NewsletterView.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView,
  },
  {
    path: '/about',
    name: 'about',
    component: AboutView,
  },
  {
    path: '/what-we-do',
    name: 'what-we-do',
    component: WhatWeDoView,
  },
  {
    path: '/members',
    name: 'members',
    component: MembersView,
  },
  {
    path: '/partners',
    name: 'partners',
    component: PartnersView,
  },
  {
    path: '/news-blogs',
    name: 'news-blogs',
    component: NewsBlogsView,
  },
  {
    path: '/newsletter',
    name: 'newsletter',
    component: NewsletterView,
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  },
})

export default router