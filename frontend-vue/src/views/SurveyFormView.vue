<template>
  <div class="page-container">
    <div class="survey-card card-surface">
      <header class="mb-4">
        <div class="icon-avatar">
          <span class="material-icon">assignment</span>
        </div>
        <div>
          <p class="text-uppercase text-muted mb-1">Student Experience Survey</p>
          <h1 class="h4 mb-0">Tell us about your journey at Mason!</h1>
        </div>
      </header>

      <div v-if="banner" class="status-banner" :class="banner.type">
        {{ banner.message }}
      </div>

      <form @submit.prevent="handleSubmit" novalidate>
        <div class="section-title mt-4">
          <span class="material-icon text-primary">person</span>
          <h2>Student Details</h2>
        </div>
        <div class="row g-3">
          <div v-for="field in personalFields" :key="field.key" class="col-12 col-md-6">
            <label class="form-label required">{{ field.label }}</label>
            <input
              :type="field.type"
              class="form-control"
              v-model="form[field.key]"
              :autocomplete="field.autocomplete"
              :placeholder="field.placeholder"
              @blur="onBlur(field.key)"
            />
            <p v-if="showError(field.key)" class="error-text">{{ errors[field.key] }}</p>
          </div>
        </div>

        <div class="section-title mt-4">
          <span class="material-icon text-primary">home</span>
          <h2>Contact Information</h2>
        </div>
        <div class="row g-3">
          <div class="col-12">
            <label class="form-label required">Street Address</label>
            <input class="form-control mb-2" v-model="form.street" autocomplete="street-address" @blur="onBlur('street')" />
            <p v-if="showError('street')" class="error-text">{{ errors.street }}</p>
          </div>
          <div class="col-12 col-md-4">
            <label class="form-label required">City</label>
            <input class="form-control" v-model="form.city" autocomplete="address-level2" @blur="onBlur('city')" />
            <p v-if="showError('city')" class="error-text">{{ errors.city }}</p>
          </div>
          <div class="col-6 col-md-4">
            <label class="form-label required">State</label>
            <input class="form-control" v-model="form.state" maxlength="2" autocomplete="address-level1" @blur="onBlur('state')" />
            <p v-if="showError('state')" class="error-text">{{ errors.state }}</p>
          </div>
          <div class="col-6 col-md-4">
            <label class="form-label required">Zip Code</label>
            <input class="form-control" v-model="form.zip" autocomplete="postal-code" @blur="onBlur('zip')" />
            <p v-if="showError('zip')" class="error-text">{{ errors.zip }}</p>
          </div>
        </div>

        <div class="section-title mt-4">
          <span class="material-icon text-primary">event</span>
          <h2>Survey Preferences</h2>
        </div>
        <div class="row g-3 align-items-center">
          <div class="col-12 col-md-4">
            <label class="form-label required">Date of Survey</label>
            <input class="form-control" type="date" v-model="form.dateOfSurvey" @blur="onBlur('dateOfSurvey')" />
            <p v-if="showError('dateOfSurvey')" class="error-text">{{ errors.dateOfSurvey }}</p>
          </div>
        </div>
        <div class="row g-3 mt-2">
          <div class="col-12 col-md-8">
            <label class="form-label mt-2 mb-2 required">What did you like most about campus?</label>
            <div class="checkbox-group">
              <label v-for="option in likedMostOptions" :key="option" class="form-check">
                <input
                  type="checkbox"
                  class="form-check-input"
                  :checked="form.likedMost.includes(option)"
                  @change="event => onToggle(option, event)"
                />
                <span class="form-check-label">{{ option }}</span>
              </label>
            </div>
            <p v-if="showError('likedMost')" class="error-text">{{ errors.likedMost }}</p>
          </div>
        </div>

        <div class="row g-3 mt-2">
          <div class="col-12 col-md-6">
            <label class="form-label required">How did you learn about us?</label>
            <div class="radio-group">
              <label v-for="source in interestSources" :key="source" class="form-check">
                <input
                  type="radio"
                  class="form-check-input"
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

        <div class="row g-3 mt-2">
          <div class="col-12 col-md-6">
            <label class="form-label required">Likelihood to Recommend</label>
            <select class="form-select" v-model="form.recommendLikelihood" @blur="onBlur('recommendLikelihood')">
              <option value="" disabled>Choose an option</option>
              <option v-for="option in likelihoodOptions" :key="option" :value="option">{{ option }}</option>
            </select>
            <p v-if="showError('recommendLikelihood')" class="error-text">
              {{ errors.recommendLikelihood }}
            </p>
          </div>
        </div>

        <div class="row g-3 mt-2">
          <div class="col-12">
            <label class="form-label">Additional Comments</label>
            <textarea class="form-control" rows="4" v-model="form.comments" @blur="onBlur('comments')"></textarea>
            <div class="d-flex justify-content-between mt-1">
              <small class="text-muted">{{ form.comments.length }}/1000</small>
            </div>
            <p v-if="showError('comments')" class="error-text">{{ errors.comments }}</p>
          </div>
        </div>

        <div class="form-actions mt-4 d-flex flex-column flex-md-row gap-3">
          <button class="btn btn-primary" type="submit" :disabled="isSubmitting">
            <span v-if="isSubmitting" class="spinner" aria-hidden="true"></span>
            <span v-if="!isSubmitting">Submit Survey</span>
            <span v-else>Submitting...</span>
          </button>
          <button class="btn btn-outline-primary" type="button" :disabled="isSubmitting" @click="handleReset">
            Reset Form
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useSurveyForm } from '../composables/useSurveyForm';
import { INTEREST_SOURCES, LIKED_MOST_OPTIONS, LIKELIHOOD_OPTIONS } from '../types/survey';
import { createSurvey } from '../services/surveyService';

type PersonalFieldKey = 'firstName' | 'lastName' | 'telephone' | 'email';
type PersonalField = {
  key: PersonalFieldKey;
  label: string;
  type: string;
  autocomplete?: string;
  placeholder?: string;
};

const personalFields: PersonalField[] = [
  { key: 'firstName', label: 'First Name', type: 'text', autocomplete: 'given-name' },
  { key: 'lastName', label: 'Last Name', type: 'text', autocomplete: 'family-name' },
  { key: 'telephone', label: 'Telephone', type: 'text', placeholder: '(703) 555-1234' },
  { key: 'email', label: 'Email', type: 'email', autocomplete: 'email' }
];

const router = useRouter();
const banner = ref<{ type: 'success' | 'error'; message: string } | null>(null);
const isSubmitting = ref(false);

const {
  form,
  errors,
  touched,
  touchField,
  touchAll,
  validateField,
  validateAll,
  toggleLiked,
  reset,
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

function handleReset() {
  reset();
  banner.value = null;
}

function setBanner(type: 'success' | 'error', message: string) {
  banner.value = { type, message };
}

async function handleSubmit() {
  touchAll();
  if (!validateAll()) {
    setBanner('error', 'Please address the highlighted fields.');
    return;
  }
  isSubmitting.value = true;
  try {
    await createSurvey(buildPayload());
    setBanner('success', 'Survey submitted successfully! Redirecting to responses...');
    reset();
    setTimeout(() => router.push({ path: '/surveys', query: { submitted: 'true' } }), 600);
  } catch (error) {
    console.error(error);
    setBanner('error', 'Unable to submit survey. Please try again.');
  } finally {
    isSubmitting.value = false;
  }
}
</script>

<style scoped lang="scss">
.survey-card header {
  display: flex;
  gap: 1rem;
  align-items: center;
}

.icon-avatar {
  width: 64px;
  height: 64px;
  border-radius: 50%;
  background: rgba(236, 236, 236, 0.12);
  display: grid;
  place-items: center;
  color: #0b3d91;
}

.form-check {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}




.form-actions .spinner {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  border: 3px solid rgba(255, 255, 255, 0.4);
  border-top-color: white;
  margin-right: 0.5rem;
  display: inline-block;
  animation: spin 0.9s linear infinite;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}
.required::after {
  content: " *";
  color: #d32f2f;   /* a clean red */
  font-weight: 600;
}
</style>
