<template>
  <div class="app-shell">
    <header class="app-toolbar" role="navigation">
      <div class="toolbar-content">
        <RouterLink class="brand" to="/">Mason Student Affairs</RouterLink>
        <nav class="toolbar-nav">
          <RouterLink class="nav-link" to="/survey" active-class="active-link">Student Survey</RouterLink>
          <RouterLink class="nav-link" to="/surveys" active-class="active-link">List All Surveys</RouterLink>
        </nav>
      </div>
    </header>

    <main class="app-content">
      <RouterView />
    </main>

    <footer class="app-footer">
      <div class="footer-content">
        &copy; {{ currentYear }} George Mason University · Student Survey Manager
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router';

const currentYear = new Date().getFullYear();
</script>

<style scoped lang="scss">
.app-toolbar {
  position: sticky;
  top: 0;
  z-index: 1000;
  background: linear-gradient(120deg, #0b3d91, #107d5b);
  color: white;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.2);

  .toolbar-content {
    display: flex;
    align-items: center;
    justify-content: space-between;
    max-width: 1200px;
    margin: 0 auto;
    padding: 0.75rem 1.5rem;
  }

  .brand {
    font-weight: 600;
    letter-spacing: 0.5px;
    color: white;
  }

  .toolbar-nav {
    display: flex;
    gap: 0.75rem;
  }

  .nav-link {
    color: white;
    font-weight: 500;
    padding: 0.4rem 1rem;
    border-radius: 999px;

    &.active-link {
      background: rgba(255, 255, 255, 0.18);
    }
  }
}

.app-content {
  min-height: calc(100vh - 150px);
}

.app-footer {
  background: #0b3d91;
  color: white;
  padding: 1.25rem 1rem;
  margin-top: 4rem;

  .footer-content {
    max-width: 1200px;
    margin: 0 auto;
    text-align: center;
    font-size: 0.95rem;
  }
}
</style>
