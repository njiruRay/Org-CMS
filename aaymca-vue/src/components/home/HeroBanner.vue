<template>
  <section class="hero-banner">
    <img class="hero-banner__img" :src="image" alt="Africa YMCA Hero Image" />
  </section>
</template>

<script setup>
defineProps({
  image: {
    type: String,
    required: true,
  },
})
</script>