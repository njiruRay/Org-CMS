<template>
  <section class="facilities">
    <div class="container py-5 text-center">
      <img
        :src="visionImage"
        alt="Vision 2030"
        class="vision-logo mt-4 img-fluid"
      />

      <div class="pillars-grid mt-5">
        <div
          v-for="pillar in pillars"
          :key="pillar.id"
          class="pillar-card"
        >
          <div class="pillar-card__top">
            <img class="pillar-card__icon" :src="pillar.icon" :alt="pillar.title" />
            <h3 class="pillar-card__title">{{ pillar.title }}</h3>
            <p class="pillar-card__text">{{ pillar.text }}</p>
          </div>

          <img class="pillar-card__image" :src="pillar.image" :alt="pillar.title" />

          <div class="pillar-card__bottom">
            <div class="pillar-card__linkwrap">
              <a
                class="pillar-card__link"
                :href="pillar.link"
                target="_blank"
                rel="noopener"
              >
                READ MORE
              </a>
              <img class="pillar-card__arrow" src="/images/arrow.png" alt="Arrow" />
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
defineProps({
  visionImage: {
    type: String,
    required: true,
  },
  pillars: {
    type: Array,
    required: true,
  },
})
</script>