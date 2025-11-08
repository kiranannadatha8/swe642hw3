<template>
  <BaseModal :model-value="modelValue" width="420px" @update:modelValue="emit('update:modelValue', $event)">
    <div class="dialog-body">
      <h2>{{ title }}</h2>
      <p>{{ message }}</p>
    </div>
    <div class="dialog-actions">
      <button type="button" class="btn btn-outline-secondary" @click="emit('update:modelValue', false)" :disabled="busy">
        Cancel
      </button>
      <button
        type="button"
        class="btn"
        :class="confirmClass"
        @click="emit('confirm')"
        :disabled="busy"
      >
        {{ busy ? 'Processing...' : confirmLabel }}
      </button>
    </div>
  </BaseModal>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import BaseModal from '../ui/BaseModal.vue';

type Props = {
  modelValue: boolean;
  title: string;
  message: string;
  confirmLabel?: string;
  confirmVariant?: 'danger' | 'primary';
  busy?: boolean;
};

const props = defineProps<Props>();
const emit = defineEmits<{
  (event: 'update:modelValue', value: boolean): void;
  (event: 'confirm'): void;
}>();

const confirmClass = computed(() => {
  return props.confirmVariant === 'danger' ? 'btn-danger' : 'btn-primary';
});

const confirmLabel = computed(() => props.confirmLabel ?? 'Confirm');
</script>

<style scoped lang="scss">
.dialog-body {
  padding: 2rem 2rem 0;

  h2 {
    margin-top: 0;
    margin-bottom: 0.5rem;
    font-size: 1.5rem;
  }

  p {
    margin: 0;
    color: #3c4043;
    line-height: 1.45;
  }
}

.dialog-actions {
  padding: 1.5rem 2rem 2rem;
  display: flex;
  justify-content: flex-end;
  gap: 0.75rem;
}
</style>
