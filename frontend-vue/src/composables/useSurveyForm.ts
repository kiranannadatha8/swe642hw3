import { reactive, watch } from 'vue';
import type { Survey } from '../types/survey';

export interface SurveyFormState {
  firstName: string;
  lastName: string;
  street: string;
  city: string;
  state: string;
  zip: string;
  telephone: string;
  email: string;
  dateOfSurvey: string;
  likedMost: string[];
  interestSource: string;
  recommendLikelihood: string;
  comments: string;
}

type FieldKey = keyof SurveyFormState;

const FIELD_ORDER: FieldKey[] = [
  'firstName',
  'lastName',
  'telephone',
  'email',
  'street',
  'city',
  'state',
  'zip',
  'dateOfSurvey',
  'likedMost',
  'interestSource',
  'recommendLikelihood',
  'comments'
];

const MAX_LENGTH: Partial<Record<FieldKey, number>> = {
  firstName: 100,
  lastName: 100,
  street: 200,
  city: 100,
  state: 2,
  email: 150,
  comments: 1000
};

const PATTERNS: Partial<Record<FieldKey, RegExp>> = {
  state: /^[A-Za-z]{2}$/,
  zip: /^\d{5}(?:-\d{4})?$/,
  telephone: /^[0-9 ()+-]{7,25}$/,
  email:
    /^(?:[a-zA-Z0-9_'^&\/+-])+(?:\.(?:[a-zA-Z0-9_'^&\/+-])+)*@(?:[a-zA-Z0-9-]+\.)+[a-zA-Z]{2,}$/
};

function defaultState(): SurveyFormState {
  return {
    firstName: '',
    lastName: '',
    street: '',
    city: '',
    state: '',
    zip: '',
    telephone: '',
    email: '',
    dateOfSurvey: '',
    likedMost: [],
    interestSource: '',
    recommendLikelihood: '',
    comments: ''
  };
}

export function useSurveyForm(initial?: Survey) {
  const form = reactive<SurveyFormState>(defaultState());
  const errors = reactive<Partial<Record<FieldKey, string>>>({});
  const touched = reactive<Record<FieldKey, boolean>>({
    firstName: false,
    lastName: false,
    street: false,
    city: false,
    state: false,
    zip: false,
    telephone: false,
    email: false,
    dateOfSurvey: false,
    likedMost: false,
    interestSource: false,
    recommendLikelihood: false,
    comments: false
  });

  function setError(field: FieldKey, message: string) {
    if (message) {
      errors[field] = message;
    } else {
      delete errors[field];
    }
  }

  function touchField(field: FieldKey) {
    touched[field] = true;
  }

  function touchAll() {
    FIELD_ORDER.forEach(field => {
      touched[field] = true;
    });
  }

  function reset() {
    Object.assign(form, defaultState());
    Object.keys(errors).forEach(key => delete errors[key as FieldKey]);
    FIELD_ORDER.forEach(field => {
      touched[field] = false;
    });
  }

  function toInputDate(value?: string): string {
    if (!value) {
      return '';
    }
    const date = new Date(value);
    if (Number.isNaN(date.getTime())) {
      return '';
    }
    const [isoDate] = date.toISOString().split('T');
    return isoDate ?? '';
  }

  function setFromSurvey(survey?: Survey) {
    reset();
    if (!survey) {
      return;
    }
    form.firstName = survey.firstName ?? '';
    form.lastName = survey.lastName ?? '';
    form.street = survey.street ?? '';
    form.city = survey.city ?? '';
    form.state = survey.state ?? '';
    form.zip = survey.zip ?? '';
    form.telephone = survey.telephone ?? '';
    form.email = survey.email ?? '';
    form.dateOfSurvey = toInputDate(survey.dateOfSurvey ?? '');
    form.likedMost = [...(survey.likedMost ?? [])];
    form.interestSource = survey.interestSource ?? '';
    form.recommendLikelihood = survey.recommendLikelihood ?? '';
    form.comments = survey.comments ?? '';
  }

  function validateField(field: FieldKey): boolean {
    const value = form[field];
    let message = '';

    if (['comments'].includes(field)) {
      if (MAX_LENGTH[field] && typeof value === 'string' && value.length > MAX_LENGTH[field]!) {
        message = 'Exceeded the character limit';
      }
    } else if (field === 'likedMost') {
      if (!form.likedMost.length) {
        message = 'Select at least one option';
      }
    } else if (field === 'dateOfSurvey') {
      if (!form.dateOfSurvey) {
        message = 'Date is required';
      }
    } else {
      if (typeof value === 'string') {
        const trimmed = value.trim();
        if (!trimmed) {
          message = 'This field is required';
        } else if (MAX_LENGTH[field] && trimmed.length > MAX_LENGTH[field]!) {
          message = 'Exceeded the character limit';
        } else if (PATTERNS[field] && !PATTERNS[field]!.test(trimmed)) {
          if (field === 'state') {
            message = 'Use a valid 2-letter state code';
          } else if (field === 'zip') {
            message = 'Zip code must be 5 digits (optionally with 4-digit extension)';
          } else if (field === 'telephone') {
            message = 'Phone number should contain 7-25 digits';
          } else if (field === 'email') {
            message = 'Please enter a valid email address';
          } else {
            message = 'Invalid format';
          }
        }
      }
    }

    setError(field, message);
    return !message;
  }

  function validateAll(): boolean {
    return FIELD_ORDER.map(field => validateField(field)).every(Boolean);
  }

  function toggleLiked(option: string, checked: boolean) {
    const currentIndex = form.likedMost.indexOf(option);
    if (checked && currentIndex === -1) {
      form.likedMost.push(option);
    } else if (!checked && currentIndex !== -1) {
      form.likedMost.splice(currentIndex, 1);
    }
    validateField('likedMost');
  }

  function buildPayload(): Survey {
    return {
      firstName: form.firstName.trim(),
      lastName: form.lastName.trim(),
      street: form.street.trim(),
      city: form.city.trim(),
      state: form.state.trim().toUpperCase(),
      zip: form.zip.trim(),
      telephone: form.telephone.trim(),
      email: form.email.trim(),
      dateOfSurvey: form.dateOfSurvey,
      likedMost: [...form.likedMost],
      interestSource: form.interestSource.trim(),
      recommendLikelihood: form.recommendLikelihood.trim(),
      comments: form.comments.trim() ? form.comments.trim() : undefined
    };
  }

  if (initial) {
    setFromSurvey(initial);
  }

  watch(
    () => form.state,
    value => {
      const normalized = value ? value.toUpperCase().slice(0, 2) : '';
      if (normalized !== value) {
        form.state = normalized;
      }
    }
  );

  watch(
    () => form.comments,
    value => {
      if (value && value.length > (MAX_LENGTH.comments ?? Infinity)) {
        form.comments = value.slice(0, MAX_LENGTH.comments);
      }
    }
  );

  return {
    form,
    errors,
    touched,
    touchField,
    touchAll,
    validateField,
    validateAll,
    toggleLiked,
    reset,
    setFromSurvey,
    buildPayload
  };
}
