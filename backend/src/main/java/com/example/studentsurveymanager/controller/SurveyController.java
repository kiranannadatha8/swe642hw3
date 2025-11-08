// Team members: 
// 1.	Anusha Gurram – G01514835
// 2.	Bala Naga Tirumala Kiran Annadata – G01508483 

// This controller handles REST API endpoints for managing student surveys.  
// It provides CRUD operations—create, read, update, and delete—by interacting with the SurveyService layer.

package com.example.studentsurveymanager.controller;

import com.example.studentsurveymanager.dto.SurveyRequest;
import com.example.studentsurveymanager.dto.SurveyResponse;
import com.example.studentsurveymanager.service.SurveyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/surveys")
public class SurveyController {

    private final SurveyService surveyService;

    public SurveyController(SurveyService surveyService) {
        this.surveyService = surveyService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SurveyResponse createSurvey(@Valid @RequestBody SurveyRequest request) {
        return surveyService.createSurvey(request);
    }

    @GetMapping
    public List<SurveyResponse> getAllSurveys() {
        return surveyService.getAllSurveys();
    }

    @GetMapping("/{id}")
    public SurveyResponse getSurveyById(@PathVariable Long id) {
        return surveyService.getSurveyById(id);
    }

    @PutMapping("/{id}")
    public SurveyResponse updateSurvey(@PathVariable Long id, @Valid @RequestBody SurveyRequest request) {
        return surveyService.updateSurvey(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSurvey(@PathVariable Long id) {
        surveyService.deleteSurvey(id);
        return ResponseEntity.noContent().build();
    }
}
