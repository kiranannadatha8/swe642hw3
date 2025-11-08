// Team members: 
// 1.	Anusha Gurram – G01514835
// 2.	Bala Naga Tirumala Kiran Annadata – G01508483 

// This service class contains the business logic for managing surveys.  
// It handles creating, retrieving, updating, and deleting surveys while mapping between DTOs and entities.


package com.example.studentsurveymanager.service;

import com.example.studentsurveymanager.dto.SurveyRequest;
import com.example.studentsurveymanager.dto.SurveyResponse;
import com.example.studentsurveymanager.entity.Survey;
import com.example.studentsurveymanager.exception.SurveyNotFoundException;
import com.example.studentsurveymanager.repository.SurveyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SurveyService {

    private final SurveyRepository surveyRepository;

    public SurveyService(SurveyRepository surveyRepository) {
        this.surveyRepository = surveyRepository;
    }

    public SurveyResponse createSurvey(SurveyRequest request) {
        Survey survey = mapToEntity(request, new Survey());
        Survey savedSurvey = surveyRepository.save(survey);
        return SurveyResponse.fromEntity(savedSurvey);
    }

    @Transactional(readOnly = true)
    public List<SurveyResponse> getAllSurveys() {
        return surveyRepository.findAll().stream()
                .map(SurveyResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public SurveyResponse getSurveyById(Long id) {
        Survey survey = surveyRepository.findById(id)
                .orElseThrow(() -> new SurveyNotFoundException(id));
        return SurveyResponse.fromEntity(survey);
    }

    public SurveyResponse updateSurvey(Long id, SurveyRequest request) {
        Survey existingSurvey = surveyRepository.findById(id)
                .orElseThrow(() -> new SurveyNotFoundException(id));
        Survey updatedSurvey = mapToEntity(request, existingSurvey);
        Survey savedSurvey = surveyRepository.save(updatedSurvey);
        return SurveyResponse.fromEntity(savedSurvey);
    }

    public void deleteSurvey(Long id) {
        Survey existingSurvey = surveyRepository.findById(id)
                .orElseThrow(() -> new SurveyNotFoundException(id));
        surveyRepository.delete(existingSurvey);
    }

    private Survey mapToEntity(SurveyRequest request, Survey survey) {
        survey.setFirstName(request.getFirstName());
        survey.setLastName(request.getLastName());
        survey.setStreet(request.getStreet());
        survey.setCity(request.getCity());
        survey.setState(request.getState());
        survey.setZip(request.getZip());
        survey.setTelephone(request.getTelephone());
        survey.setEmail(request.getEmail());
        survey.setDateOfSurvey(request.getDateOfSurvey());
        survey.setLikedMost(request.getLikedMost());
        survey.setInterestSource(request.getInterestSource());
        survey.setRecommendLikelihood(request.getRecommendLikelihood());
        survey.setComments(request.getComments());
        return survey;
    }
}
