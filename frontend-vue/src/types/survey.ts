export interface Survey {
  id?: number;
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
  comments?: string;
}

export const LIKED_MOST_OPTIONS = [
  'Students',
  'Location',
  'Campus',
  'Atmosphere',
  'Dorm Rooms',
  'Sports'
];

export const INTEREST_SOURCES = ['Friends', 'Television', 'Internet', 'Other'];

export const LIKELIHOOD_OPTIONS = ['Very Likely', 'Likely', 'Unlikely'];
