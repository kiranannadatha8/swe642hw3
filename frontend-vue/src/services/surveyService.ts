import type { Survey } from '../types/survey';

const API_URL = (import.meta.env.VITE_API_URL as string | undefined) ?? '/api';
const SURVEYS_ENDPOINT = `${API_URL.replace(/\/$/, '')}/surveys`;

async function handleResponse<T>(response: Response): Promise<T> {
  if (!response.ok) {
    const message = await response.text();
    throw new Error(message || 'Request failed');
  }
  if (response.status === 204) {
    return undefined as T;
  }
  return (await response.json()) as T;
}

export async function getSurveys(): Promise<Survey[]> {
  const response = await fetch(SURVEYS_ENDPOINT);
  return handleResponse<Survey[]>(response);
}

export async function getSurvey(id: number): Promise<Survey> {
  const response = await fetch(`${SURVEYS_ENDPOINT}/${id}`);
  return handleResponse<Survey>(response);
}

export async function createSurvey(payload: Survey): Promise<Survey> {
  const response = await fetch(SURVEYS_ENDPOINT, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(payload)
  });
  return handleResponse<Survey>(response);
}

export async function updateSurvey(id: number, payload: Survey): Promise<Survey> {
  const response = await fetch(`${SURVEYS_ENDPOINT}/${id}`, {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(payload)
  });
  return handleResponse<Survey>(response);
}

export async function deleteSurvey(id: number): Promise<void> {
  const response = await fetch(`${SURVEYS_ENDPOINT}/${id}`, {
    method: 'DELETE'
  });
  await handleResponse<void>(response);
}
