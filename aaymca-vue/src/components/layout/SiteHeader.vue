<template>
  <header>
    <div class="bg-gray p-1 d-none d-md-block">
      <div class="container d-flex flex-row-reverse align-items-center">
        <a href="#" class="fs-7 text-white header-hover ms-4">FRENCH</a>
        <a href="#" class="fs-7 text-white header-hover ms-4">DONATE</a>
        <a href="#" class="fs-7 text-white header-hover ms-4">CONTACT US</a>

        <a href="https://www.flickr.com" class="text-white header-hover ms-4">
          <i class="bi bi-flickr"></i>
        </a>

        <a href="https://x.com/Africa_YMCA" class="text-white header-hover ms-4">
          <span class="bi bi-youtube"></span>
        </a>

        <a href="https://x.com/Africa_YMCA" class="text-white header-hover ms-4">
          <span class="bi bi-twitter-x"></span>
        </a>

        <a href="https://www.instagram.com/africa_ymca/" class="text-white header-hover ms-4">
          <span class="bi bi-instagram"></span>
        </a>

        <a
          href="https://www.linkedin.com/in/africa-ymca-726016141/recent-activity/all/"
          class="text-white header-hover ms-4"
        >
          <span class="bi bi-linkedin"></span>
        </a>

        <a href="https://www.facebook.com/AfricaYMCA" class="text-white header-hover">
          <span class="bi bi-facebook"></span>
        </a>
      </div>
    </div>

    <nav class="navbar navbar-expand-md navbar-light bg-white shadow py-2" id="top-navbar">
      <div class="container">
        <button
          class="navbar-toggler border-0"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#navbarNav"
          aria-controls="navbarNav"
          aria-expanded="false"
          aria-label="Toggle navigation"
        >
          <span class="navbar-toggler-icon"></span>
        </button>

        <RouterLink class="navbar-brand d-none d-md-block" to="/">
          <img src="/images/1.png" alt="Africa YMCA Logo" height="51" />
        </RouterLink>

        <div class="collapse navbar-collapse" id="navbarNav">
          <ul class="navbar-nav ms-auto fw-bold">
            <li class="nav-item dropdown me-5">
              <a
                class="nav-link dropdown-toggle"
                href="#"
                id="aboutDropdown"
                role="button"
                data-bs-toggle="dropdown"
                aria-expanded="false"
              >
                About Us
              </a>

              <ul class="dropdown-menu" aria-labelledby="aboutDropdown">
                <li><a class="dropdown-item" href="#">Africa YMCA History</a></li>
                <li><a class="dropdown-item" href="#">Executive Committee</a></li>
                <li><a class="dropdown-item" href="#">Staff Team</a></li>
              </ul>
            </li>

            <li class="nav-item me-5">
              <RouterLink class="nav-link" to="/what-we-do">What We Do</RouterLink>
            </li>

            <li class="nav-item me-5">
              <RouterLink class="nav-link" to="/members">Members</RouterLink>
            </li>

            <li class="nav-item me-5">
              <RouterLink class="nav-link" to="/partners">Partners</RouterLink>
            </li>

            <li class="nav-item dropdown me-5">
              <a
                class="nav-link dropdown-toggle"
                href="#"
                id="newsDropdown"
                role="button"
                data-bs-toggle="dropdown"
                aria-expanded="false"
              >
                News & Blogs
              </a>

              <ul class="dropdown-menu" aria-labelledby="newsDropdown">
                <li><a class="dropdown-item" href="#">Blogs</a></li>
                <li><a class="dropdown-item" href="#">Upcoming Events</a></li>
                <li><a class="dropdown-item" href="#">Call Outs</a></li>
              </ul>
            </li>

            <li class="nav-item">
              <RouterLink
                to="/newsletter"
                class="nav-link btn btn-outline-primary rounded-0 text-orange px-3"
              >
                NEWSLETTER
              </RouterLink>
            </li>
          </ul>
        </div>
      </div>
    </nav>
  </header>
</template>

<script setup>
import { RouterLink } from 'vue-router'
</script>