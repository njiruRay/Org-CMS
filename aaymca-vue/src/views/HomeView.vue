<template>
  <main>
    <HeroBanner :image="heroImage" />
    <StatsStrip :stats="stats" />
    <VisionPillars :vision-image="visionImage" :pillars="pillars" />
  </main>
</template>

<script setup>
import HeroBanner from '../components/home/HeroBanner.vue'
import StatsStrip from '../components/home/StatsStrip.vue'
import VisionPillars from '../components/home/VisionPillars.vue'
import { heroImage, stats, visionImage, pillars } from '../data/home'
</script>