<template>
  <main v-if="homeData">
    <section class="hero-banner">
      <img
        class="hero-banner__img"
        :src="homeData.heroImage"
        alt="Africa YMCA Hero Image"
      />
    </section>

    <section class="aaymca-stats">
      <div class="container-fluid px-0">
        <div class="aaymca-stats-grid">
          <div
            v-for="stat in homeData.stats"
            :key="stat.id"
            class="aaymca-stat"
            :class="getStatClass(stat.style)"
          >
            <div class="aaymca-stat__number">{{ stat.numberText }}</div>
            <div class="aaymca-stat__label">{{ stat.label }}</div>
          </div>
        </div>
      </div>
    </section>

    <VisionPillars
      :vision-image="homeData.visionImage"
      :pillars="homeData.pillars"
    />
  </main>

  <div v-else class="home-loading">
    Loading homepage...
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import VisionPillars from '@/components/home/VisionPillars.vue'

const homeData = ref(null)

const getStatClass = (style) => {
  const map = {
    red: 'aaymca-stat--red',
    yellow: 'aaymca-stat--yellow',
    grey: 'aaymca-stat--grey',
    orange: 'aaymca-stat--orange',
  }

  return map[style] || 'aaymca-stat--red'
}

const fetchHomeData = async () => {
  try {
    const response = await fetch('http://localhost:8080/api/home')
    if (!response.ok) {
      throw new Error('Failed to fetch homepage data')
    }

    homeData.value = await response.json()
  } catch (error) {
    console.error('Error loading homepage:', error)
  }
}

onMounted(() => {
  fetchHomeData()
})
</script>