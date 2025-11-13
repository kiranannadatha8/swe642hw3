<template>
  <BaseModal :model-value="modelValue" width="760px" @update:modelValue="emit('update:modelValue', $event)">
    <div v-if="survey" class="edit-dialog">
      <h2>Update Survey</h2>
      <form @submit.prevent="handleSave" class="edit-form">
        <div class="row g-3">
          <div class="col-12 col-md-6">
            <label class="form-label">First Name</label>
            <input
              v-model="form.firstName"
              class="form-control"
              type="text"
              @blur="onBlur('firstName')"
            />
            <p v-if="showError('firstName')" class="error-text">{{ errors.firstName }}</p>
          </div>
          <div class="col-12 col-md-6">
            <label class="form-label">Last Name</label>
            <input
              v-model="form.lastName"
              class="form-control"
              type="text"
              @blur="onBlur('lastName')"
            />
            <p v-if="showError('lastName')" class="error-text">{{ errors.lastName }}</p>
          </div>
        </div>

        <div class="row g-3">
          <div class="col-12">
            <label class="form-label">Street Address</label>
            <input v-model="form.street" class="form-control" type="text" @blur="onBlur('street')" />
            <p v-if="showError('street')" class="error-text">{{ errors.street }}</p>
          </div>
        </div>

        <div class="row g-3">
          <div class="col-12 col-md-4">
            <label class="form-label">City</label>
            <input v-model="form.city" class="form-control" type="text" @blur="onBlur('city')" />
            <p v-if="showError('city')" class="error-text">{{ errors.city }}</p>
          </div>
          <div class="col-6 col-md-4">
            <label class="form-label">State</label>
            <input v-model="form.state" class="form-control" maxlength="2" @blur="onBlur('state')" />
            <p v-if="showError('state')" class="error-text">{{ errors.state }}</p>
          </div>
          <div class="col-6 col-md-4">
            <label class="form-label">Zip Code</label>
            <input v-model="form.zip" class="form-control" type="text" @blur="onBlur('zip')" />
            <p v-if="showError('zip')" class="error-text">{{ errors.zip }}</p>
          </div>
        </div>

        <div class="row g-3">
          <div class="col-12 col-md-6">
            <label class="form-label">Telephone</label>
            <input
              v-model="form.telephone"
              class="form-control"
              type="text"
              @blur="onBlur('telephone')"
            />
            <p v-if="showError('telephone')" class="error-text">{{ errors.telephone }}</p>
          </div>
          <div class="col-12 col-md-6">
            <label class="form-label">Email</label>
            <input v-model="form.email" class="form-control" type="email" @blur="onBlur('email')" />
            <p v-if="showError('email')" class="error-text">{{ errors.email }}</p>
          </div>
        </div>

        <div class="row g-3">
          <div class="col-12 col-md-6">
            <label class="form-label">Date of Survey</label>
            <input v-model="form.dateOfSurvey" class="form-control" type="date" @blur="onBlur('dateOfSurvey')" />
            <p v-if="showError('dateOfSurvey')" class="error-text">{{ errors.dateOfSurvey }}</p>
          </div>
          <div class="col-12 col-md-6">
            <label class="form-label">Likelihood to Recommend</label>
            <select
              v-model="form.recommendLikelihood"
              class="form-select"
              @blur="onBlur('recommendLikelihood')"
            >
              <option value="" disabled>Select an option</option>
              <option v-for="option in likelihoodOptions" :key="option" :value="option">
                {{ option }}
              </option>
            </select>
            <p v-if="showError('recommendLikelihood')" class="error-text">
              {{ errors.recommendLikelihood }}
            </p>
          </div>
        </div>

        <div class="row g-3">
          <div class="col-12 col-lg-6">
            <label class="form-label">What did they like most?</label>
            <div class="checkbox-group">
              <label v-for="option in likedMostOptions" :key="option" class="form-check">
                <input
                  class="form-check-input"
                  type="checkbox"
                  :checked="form.likedMost.includes(option)"
                  @change="event => onToggle(option, event)"
                />
                <span class="form-check-label">{{ option }}</span>
              </label>
            </div>
            <p v-if="showError('likedMost')" class="error-text">{{ errors.likedMost }}</p>
          </div>
          <div class="col-12 col-lg-6">
            <label class="form-label">Interest Source</label>
            <div class="radio-group">
              <label v-for="source in interestSources" :key="source" class="form-check">
                <input
                  class="form-check-input"
                  type="radio"
                  name="interestSource"
                  :value="source"
                  v-model="form.interestSource"
                  @change="onBlur('interestSource')"
                />
                <span class="form-check-label">{{ source }}</span>
              </label>
            </div>
            <p v-if="showError('interestSource')" class="error-text">{{ errors.interestSource }}</p>
          </div>
        </div>

        <div class="row g-3">
          <div class="col-12">
            <label class="form-label">Comments</label>
            <textarea
              v-model="form.comments"
              class="form-control"
              rows="3"
              @blur="onBlur('comments')"
            ></textarea>
            <small class="text-muted">{{ form.comments.length }}/1000</small>
            <p v-if="showError('comments')" class="error-text">{{ errors.comments }}</p>
          </div>
        </div>

        <div class="dialog-actions">
          <button type="button" class="btn btn-outline-secondary" @click="emit('update:modelValue', false)" :disabled="saving">
            Cancel
          </button>
          <button type="submit" class="btn btn-primary" :disabled="saving">
            {{ saving ? 'Saving...' : 'Save Changes' }}
          </button>
        </div>
      </form>
    </div>
  </BaseModal>
</template>

<script setup lang="ts">
import { watch } from 'vue';
import BaseModal from '../ui/BaseModal.vue';
import { useSurveyForm } from '../../composables/useSurveyForm';
import {
  INTEREST_SOURCES,
  LIKED_MOST_OPTIONS,
  LIKELIHOOD_OPTIONS,
  type Survey
} from '../../types/survey';

type Props = {
  modelValue: boolean;
  survey: Survey | null;
  saving?: boolean;
};

const props = defineProps<Props>();
const emit = defineEmits<{
  (event: 'update:modelValue', value: boolean): void;
  (event: 'save', value: Survey): void;
}>();

const {
  form,
  errors,
  touched,
  touchField,
  touchAll,
  validateField,
  validateAll,
  toggleLiked,
  setFromSurvey,
  buildPayload
} = useSurveyForm();

const likedMostOptions = LIKED_MOST_OPTIONS;
const interestSources = INTEREST_SOURCES;
const likelihoodOptions = LIKELIHOOD_OPTIONS;

function showError(field: keyof typeof errors) {
  return touched[field] && !!errors[field];
}

function onBlur(field: keyof typeof errors) {
  touchField(field);
  validateField(field);
}

function onToggle(option: string, event: Event) {
  const target = event.target as HTMLInputElement | null;
  if (!target) {
    return;
  }
  touchField('likedMost');
  toggleLiked(option, target.checked);
}

function handleSave() {
  touchAll();
  if (!validateAll()) {
    return;
  }
  emit('save', buildPayload());
}

watch(
  () => props.modelValue,
  value => {
    if (value && props.survey) {
      setFromSurvey(props.survey);
    }
  },
  { immediate: true }
);

watch(
  () => props.survey,
  survey => {
    if (props.modelValue && survey) {
      setFromSurvey(survey);
    }
  }
);
</script>

<style scoped lang="scss">
  .edit-dialog {
    padding: 2.25rem;

    h2 {
      margin-top: 0;
      margin-bottom: 1.5rem;
    }
  }

  .form-check {
    display: flex;
    align-items: center;
    gap: 0.5rem;
  }

  .dialog-actions {
    display: flex;
    justify-content: flex-end;
    gap: 0.75rem;
    margin-top: 1.5rem;
  }

  .edit-form .row {
    margin-bottom: 1rem;
  }


  .edit-form .form-label {
    margin-bottom: 0.35rem;
  }


  .edit-form .form-control,
  .edit-form .form-select,
  .edit-form textarea {
    margin-bottom: 0.25rem;
  }


  .error-text {
    margin-top: 0.15rem;
    margin-bottom: 0.25rem;
  }

  .checkbox-group,
  .radio-group {
    display: flex;
    flex-direction: column;
    gap: 0.4rem;
    margin-top: 0.25rem;
  }


  .edit-form textarea + small {
    margin-top: 0.3rem;
    display: inline-block;
  }


  .dialog-actions {
    margin-top: 2rem !important;
  }
</style>
