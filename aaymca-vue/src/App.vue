<template>
  <SiteHeader />
  <router-view />
  <SiteFooter />
</template>

<script setup>
import SiteHeader from './components/layout/SiteHeader.vue'
import SiteFooter from './components/layout/SiteFooter.vue'
</script>