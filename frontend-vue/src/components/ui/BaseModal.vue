<template>
  <Teleport to="body">
    <transition name="fade">
      <div
        v-if="modelValue"
        class="modal-backdrop"
        role="presentation"
        @click.self="handleClose"
      >
        <div class="modal-panel" :style="{ maxWidth: width }" role="dialog" aria-modal="true">
          <slot />
        </div>
      </div>
    </transition>
  </Teleport>
</template>

<script setup lang="ts">
import { computed, onBeforeUnmount, watch } from 'vue';

type Emits = (event: 'update:modelValue', value: boolean) => void;

type Props = {
  modelValue: boolean;
  width?: string;
};

const props = defineProps<Props>();
const emit = defineEmits<Emits>();

const width = computed(() => props.width ?? '640px');

function handleClose() {
  emit('update:modelValue', false);
}

function onKeydown(event: KeyboardEvent) {
  if (event.key === 'Escape') {
    handleClose();
  }
}

watch(
  () => props.modelValue,
  value => {
    if (value) {
      document.body.classList.add('modal-open');
      window.addEventListener('keydown', onKeydown);
    } else {
      document.body.classList.remove('modal-open');
      window.removeEventListener('keydown', onKeydown);
    }
  },
  { immediate: true }
);

onBeforeUnmount(() => {
  document.body.classList.remove('modal-open');
  window.removeEventListener('keydown', onKeydown);
});
</script>

<style scoped>
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
