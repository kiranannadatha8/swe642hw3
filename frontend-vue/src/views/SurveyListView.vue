<template>
  <div class="page-container">
    <div class="table-card">
      <header class="table-header">
        <div>
          <p class="text-uppercase text-muted mb-1">Manage and monitor student feedback</p>
          <h1 class="h3 mb-0">Survey Submissions</h1>
        </div>
        <div class="header-actions">
          <button class="btn btn-outline-secondary btn-icon" type="button" @click="refresh" :disabled="isLoading">
            <span class="material-icon">refresh</span>
          </button>
        </div>
      </header>

      <div v-if="banner" class="status-banner" :class="banner.type">
        {{ banner.message }}
      </div>

      <div class="table-toolbar d-flex flex-column flex-lg-row align-items-start align-items-lg-center justify-content-between">
        <div class="search-field w-100 w-lg-50">
          <label class="form-label">Search surveys</label>
          <div class="position-relative">
            <input
              type="search"
              class="form-control"
              placeholder="Search by name, email, city, or interest"
              v-model="searchTerm"
            />
            <span class="material-icon search-icon">search</span>
          </div>
        </div>
        <div class="badge-counter mt-lg-0">
          <span class="material-icon">groups</span>
          <span>{{ totalResponses }} responses</span>
        </div>
      </div>

      <div class="table-wrapper">
        <div v-if="isLoading" class="loading-overlay">
          <span class="loading-spinner"></span>
        </div>

        <table class="table align-middle">
          <thead>
            <tr>
              <th @click="changeSort('id')">
                #
                <SortIcon column="id" :active-column="sortKey" :direction="sortDirection" />
              </th>
              <th @click="changeSort('name')">
                Name
                <SortIcon column="name" :active-column="sortKey" :direction="sortDirection" />
              </th>
              <th>Contact</th>
              <th>Liked Most</th>
              <th>Source</th>
              <th>Recommend</th>
              <th @click="changeSort('dateOfSurvey')">
                Date
                <SortIcon column="dateOfSurvey" :active-column="sortKey" :direction="sortDirection" />
              </th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="survey in paginatedSurveys" :key="survey.id">
              <td>{{ survey.id }}</td>
              <td>
                <div class="cell-primary">{{ survey.firstName }} {{ survey.lastName }}</div>
                <div class="cell-secondary">{{ survey.city }}, {{ survey.state }}</div>
              </td>
              <td>
                <div class="contact-info">
                  <a :href="`mailto:${survey.email}`">{{ survey.email }}</a>
                  <span>{{ survey.telephone }}</span>
                </div>
              </td>
              <td>
                <div>
                  <span v-for="item in survey.likedMost" :key="item" class="chip">{{ item }}</span>
                </div>
              </td>
              <td>{{ survey.interestSource }}</td>
              <td>{{ survey.recommendLikelihood }}</td>
              <td>{{ formatDate(survey.dateOfSurvey) }}</td>
              <td>
                <div class="action-buttons">
                  <button class="btn btn-outline-primary btn-sm" type="button" @click="openEditDialog(survey)">
                    <span class="material-icon">edit</span>
                    Update
                  </button>
                  <button class="btn btn-outline-danger btn-sm" type="button" @click="promptDelete(survey)">
                    <span class="material-icon">delete</span>
                    Delete
                  </button>
                </div>
              </td>
            </tr>
            <tr v-if="!isLoading && !paginatedSurveys.length">
              <td colspan="8" class="text-center py-4">
                No surveys found
                <template v-if="searchTerm"> matching "{{ searchTerm }}"</template>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="table-footer d-flex flex-column flex-md-row align-items-center justify-content-between gap-3">
        <div class="d-flex align-items-center gap-2">
          <label class="form-label">Rows per page</label>
          <select class="form-select" v-model.number="pageSize">
            <option v-for="option in pageSizeOptions" :key="option" :value="option">{{ option }}</option>
          </select>
        </div>
        <div class="d-flex align-items-center gap-3">
          <button class="btn btn-outline-secondary btn-sm" type="button" @click="prevPage" :disabled="currentPage === 1">
            Previous
          </button>
          <span>Page {{ currentPage }} of {{ totalPages }}</span>
          <button
            class="btn btn-outline-secondary btn-sm"
            type="button"
            @click="nextPage"
            :disabled="currentPage === totalPages"
          >
            Next
          </button>
        </div>
      </div>
    </div>
    <SurveyEditDialog
      v-if="editingSurvey"
      v-model="showEditDialog"
      :survey="editingSurvey"
      :saving="editSaving"
      @save="handleEditSave"
    />

    <ConfirmDialog
      v-model="showConfirmDialog"
      v-if="deletingSurvey"
      title="Delete Survey"
      :message="`Are you sure you want to delete the survey submitted by ${deletingSurvey.firstName} ${deletingSurvey.lastName}?`"
      confirm-label="Delete"
      confirm-variant="danger"
      :busy="deleteBusy"
      @confirm="handleDelete"
    />
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue';
import SortIcon from '../components/ui/SortIcon.vue';
import SurveyEditDialog from '../components/modals/SurveyEditDialog.vue';
import ConfirmDialog from '../components/modals/ConfirmDialog.vue';
import type { Survey } from '../types/survey';
import { deleteSurvey, getSurveys, updateSurvey } from '../services/surveyService';

type SortKey = 'id' | 'name' | 'dateOfSurvey';

const surveys = ref<Survey[]>([]);
const isLoading = ref(false);
const searchTerm = ref('');
const pageSizeOptions = [5, 10, 25];
const pageSize = ref(5);
const currentPage = ref(1);
const sortKey = ref<SortKey>('dateOfSurvey');
const sortDirection = ref<'asc' | 'desc'>('desc');
const banner = ref<{ type: 'success' | 'error'; message: string } | null>(null);
const showEditDialog = ref(false);
const editingSurvey = ref<Survey | null>(null);
const editSaving = ref(false);
const showConfirmDialog = ref(false);
const deletingSurvey = ref<Survey | null>(null);
const deleteBusy = ref(false);

const totalResponses = computed(() => surveys.value.length);

const filteredSurveys = computed(() => {
  const term = searchTerm.value.trim().toLowerCase();
  if (!term) {
    return surveys.value;
  }
  return surveys.value.filter(survey => {
    const haystack = [
      survey.firstName,
      survey.lastName,
      survey.email,
      survey.telephone,
      survey.city,
      survey.state,
      survey.likedMost?.join(', ') ?? ''
    ]
      .map(value => value?.toLowerCase?.() ?? '')
      .join(' ');
    return haystack.includes(term);
  });
});

const sortedSurveys = computed(() => {
  const data = [...filteredSurveys.value];
  const direction = sortDirection.value === 'asc' ? 1 : -1;
  return data.sort((a, b) => {
    if (sortKey.value === 'id') {
      return ((a.id ?? 0) - (b.id ?? 0)) * direction;
    }
    if (sortKey.value === 'name') {
      const nameA = `${a.lastName ?? ''} ${a.firstName ?? ''}`.trim().toLowerCase();
      const nameB = `${b.lastName ?? ''} ${b.firstName ?? ''}`.trim().toLowerCase();
      return nameA.localeCompare(nameB) * direction;
    }
    const dateA = new Date(a.dateOfSurvey).getTime();
    const dateB = new Date(b.dateOfSurvey).getTime();
    return (dateA - dateB) * direction;
  });
});

const totalPages = computed(() => Math.max(1, Math.ceil(sortedSurveys.value.length / pageSize.value)));

const paginatedSurveys = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value;
  return sortedSurveys.value.slice(start, start + pageSize.value);
});

watch([searchTerm, pageSize], () => {
  currentPage.value = 1;
});

watch(showEditDialog, value => {
  if (!value && !editSaving.value) {
    editingSurvey.value = null;
  }
});

watch(showConfirmDialog, value => {
  if (!value && !deleteBusy.value) {
    deletingSurvey.value = null;
  }
});

function setBanner(type: 'success' | 'error', message: string) {
  banner.value = { type, message };
  setTimeout(() => {
    if (banner.value?.type === type && banner.value?.message === message) {
      banner.value = null;
    }
  }, 4000);
}

import { useRoute, useRouter } from 'vue-router';
const route = useRoute();
const router = useRouter();

watch(
  () => route.query.submitted,
  value => {
    if (value === 'true') {
      setBanner('success', 'Survey submitted successfully!');
      router.replace({ query: { ...route.query, submitted: undefined } });
    }
  },
  { immediate: true }
);


async function loadSurveys() {
  isLoading.value = true;
  try {
    surveys.value = await getSurveys();
  } catch (error) {
    console.error(error);
    setBanner('error', 'Unable to load surveys. Please refresh.');
  } finally {
    isLoading.value = false;
  }
}

function refresh() {
  loadSurveys();
}

function changeSort(column: SortKey) {
  if (sortKey.value === column) {
    sortDirection.value = sortDirection.value === 'asc' ? 'desc' : 'asc';
  } else {
    sortKey.value = column;
    sortDirection.value = column === 'dateOfSurvey' ? 'desc' : 'asc';
  }
}

function prevPage() {
  currentPage.value = Math.max(1, currentPage.value - 1);
}

function nextPage() {
  currentPage.value = Math.min(totalPages.value, currentPage.value + 1);
}

function openEditDialog(survey: Survey) {
  editingSurvey.value = { ...survey };
  showEditDialog.value = true;
}

async function handleEditSave(updated: Survey) {
  if (!editingSurvey.value?.id) {
    return;
  }
  editSaving.value = true;
  try {
    await updateSurvey(editingSurvey.value.id, updated);
    setBanner('success', 'Survey updated successfully!');
    showEditDialog.value = false;
    editingSurvey.value = null;
    await loadSurveys();
  } catch (error) {
    console.error(error);
    setBanner('error', 'Failed to update survey. Please try again.');
  } finally {
    editSaving.value = false;
  }
}

function promptDelete(survey: Survey) {
  deletingSurvey.value = survey;
  showConfirmDialog.value = true;
}

async function handleDelete() {
  if (!deletingSurvey.value?.id) {
    return;
  }
  deleteBusy.value = true;
  try {
    await deleteSurvey(deletingSurvey.value.id);
    setBanner('success', 'Survey deleted.');
    showConfirmDialog.value = false;
    deletingSurvey.value = null;
    await loadSurveys();
  } catch (error) {
    console.error(error);
    setBanner('error', 'Unable to delete survey. Please try again.');
  } finally {
    deleteBusy.value = false;
  }
}

function formatDate(value: string) {
  if (!value) {
    return '—';
  }
  const date = new Date(value);
  if (Number.isNaN(date.getTime())) {
    return value;
  }
  return new Intl.DateTimeFormat('en-US', { dateStyle: 'medium' }).format(date);
}

onMounted(() => {
  loadSurveys();
});
</script>

 <style scoped lang="scss">
  .table-card {
    padding: 2.25rem;          
    position: relative;
    border-radius: 16px;       
  }


  .table-header {
    display: flex;
    justify-content: space-between;
    align-items: flex-start;
    gap: 1.25rem;
    margin-bottom: 2rem;        
  }

  .header-actions .btn-icon {
    width: 44px;
    height: 44px;
    display: inline-flex;
    align-items: center;
    justify-content: center;
    border-radius: 12px;
  }


  .table-toolbar {
    margin-bottom: 1.75rem;   
    gap: 1.25rem;
  }

  .search-field {
    position: relative;

    label {
      margin-bottom: 0.4rem;
    }

    .search-icon {
      position: absolute;
      right: 1rem;
      top: 50%;
      transform: translateY(-50%);
      color: #9aa0a6;
    }
  }


  .table-wrapper {
    position: relative;
    overflow-x: auto;
  }

  table.table {
    margin-bottom: 1.5rem;      
  }


  table.table td,
  table.table th {
    padding: 0.95rem 1rem;     
  }


  .cell-primary {
    font-weight: 600;
    margin-bottom: 0.15rem;
  }

  .cell-secondary {
    font-size: 0.85rem;
    color: #5f6368;
  }


  .contact-info {
    display: flex;
    flex-direction: column;
    gap: 0.3rem;
  }

  .chip {
    margin: 0.15rem 0.25rem 0.15rem 0;
  }


  .action-buttons {
    display: flex;
    flex-direction: column;
    gap: 0.6rem;

    .btn-sm {
      display: inline-flex;
      align-items: center;
      gap: 0.25rem;
      padding: 0.35rem 0.6rem;  
    }
  }


  .table-footer {
    margin-top: 1.75rem;       
    padding-top: 0.75rem;
    border-top: 1px solid #e5e7eb;
  }
  .badge-counter {
    display: inline-flex;      
    align-items: center;
    gap: 0.35rem;            
    white-space: nowrap;     
    margin-top: 30px !important; 
    line-height: 1;
    border-radius: 0;           
    padding: 10px;              
  }


  .badge-counter .material-icon {
    font-size: 1.2rem;
  }

</style>

