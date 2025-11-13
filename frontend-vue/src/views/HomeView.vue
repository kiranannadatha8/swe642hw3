<template>
  <section class="hero">
    <div class="hero-overlay">
      <div class="page-container hero-content">
        <div class="row align-items-center">
          <div class="col-12 col-lg-6">
            <h1 class="display-5 fw-bold">Shape the Future of Mason Nation</h1>
            <p class="lead mt-3">
              Share your experience to help us foster an inclusive, vibrant, and student-centered campus.
              Your voice guides our next big leap.
            </p>
            <div class="cta-buttons mt-4">
              <RouterLink class="btn btn-primary me-3" to="/survey">Start Survey</RouterLink>
              <RouterLink class="btn btn-outline-light" to="/surveys">View Responses</RouterLink>
            </div>
          </div>
          <div class="col-12 col-lg-6 hero-visual">
            <div class="glass-card">
              <h2 class="h4 mb-3">At a Glance</h2>
              <p class="mb-3">
                Stay in sync with student life pulse. Access insightful feedback and streamline survey management
                with our modern dashboard.
              </p>
              <ul class="list-unstyled mb-0">
                <li><span class="material-icon">insights</span> Real-time survey analytics</li>
                <li><span class="material-icon">diversity_3</span> Student-centric design</li>
                <li><span class="material-icon">security</span> Secure &amp; accessible</li>
              </ul>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>

  <section class="page-container cards-section">
    <div class="row g-4">
      <div class="col-12 col-md-6">
        <div class="nav-card card-surface h-100">
          <div class="card-icon">
            <span class="material-icon">edit_note</span>
          </div>
          <h3>Student Survey</h3>
          <p class="text-muted">
            A guided form covering academics, campus life, and recommendations. Designed to work beautifully on any
            device.
          </p>
          <RouterLink class="btn btn-primary" to="/survey">Open Form</RouterLink>
        </div>
      </div>
      <div class="col-12 col-md-6">
        <div class="nav-card card-surface h-100">
          <div class="card-icon">
            <span class="material-icon">table_view</span>
          </div>
          <h3>List All Surveys</h3>
          <p class="text-muted">
            Explore an interactive table with smart filters, quick edits, and data insights to keep a pulse on student
            sentiment.
          </p>
          <RouterLink class="btn btn-outline-primary" to="/surveys">Browse Surveys</RouterLink>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup lang="ts">
import { RouterLink } from 'vue-router';
</script>

<style scoped lang="scss">
  .hero {
    min-height: 70vh;
    background: linear-gradient(
      135deg,
      #a0ecdaff 0%,   
      #67696bff 100%  
    );
    color: white;
    display: flex;
    align-items: stretch;

    .hero-overlay {
      width: 100%;
      background: linear-gradient(
        120deg,
        rgba(134, 141, 168, 0.8),   
        rgba(196, 213, 231, 0.35) 
      );
      padding: 4rem 0;
    }

    .hero-content {
      position: relative;
    }

    .hero-visual {
      display: flex;
      justify-content: center;
      margin-top: 3rem;

      @media (min-width: 992px) {
        margin-top: 0;
      }
    }

    .glass-card {
      backdrop-filter: blur(12px);
      background: rgba(255, 255, 255, 0.12);
      border-radius: 20px;
      padding: 2rem;
      box-shadow: 0 20px 50px rgba(0, 0, 0, 0.2);

      ul li {
        display: flex;
        align-items: center;
        gap: 0.75rem;
        font-weight: 500;
        margin-bottom: 0.5rem;
      }
    }
  }

  .cards-section {
    margin-top: -4rem;
    position: relative;
    z-index: 2;

    .nav-card {
      transition: transform 0.3s ease, box-shadow 0.3s ease;

      .card-icon {
        width: 54px;
        height: 54px;
        display: grid;
        place-items: center;
        background: rgba(16, 125, 91, 0.12);
        border-radius: 50%;
        color: #107d5b;
        margin-bottom: 1rem;
      }

      &:hover {
        transform: translateY(-6px);
        box-shadow: 0 24px 50px rgba(16, 125, 91, 0.2);
      }

      h3 {
        font-weight: 600;
      }
    }
  }
</style>
