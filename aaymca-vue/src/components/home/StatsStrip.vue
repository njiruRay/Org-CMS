<template>
  <section class="aaymca-stats">
    <div class="container-fluid px-0">
      <div class="aaymca-stats-grid">
        <div
          v-for="item in stats"
          :key="`${item.number}-${item.label}`"
          class="aaymca-stat"
          :class="styleMap[item.style] || styleMap.red"
        >
          <div class="aaymca-stat__number">{{ item.number }}</div>
          <div class="aaymca-stat__label">{{ item.label }}</div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
defineProps({
  stats: {
    type: Array,
    required: true,
  },
})

const styleMap = {
  red: 'aaymca-stat--red',
  yellow: 'aaymca-stat--yellow',
  grey: 'aaymca-stat--grey',
  orange: 'aaymca-stat--orange',
}
</script>