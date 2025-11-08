<template>
  <span v-if="isActive" class="material-icon sort-icon">
    {{ direction === 'asc' ? 'arrow_upward' : 'arrow_downward' }}
  </span>
</template>

<script setup lang="ts">
import { computed } from 'vue';

type Props = {
  column: string;
  activeColumn: string;
  direction: 'asc' | 'desc';
};

const props = defineProps<Props>();

const isActive = computed(() => props.column === props.activeColumn);
const direction = computed(() => props.direction);
</script>

<style scoped>
.sort-icon {
  font-size: 1.1rem;
  vertical-align: middle;
  margin-left: 0.35rem;
}
</style>
