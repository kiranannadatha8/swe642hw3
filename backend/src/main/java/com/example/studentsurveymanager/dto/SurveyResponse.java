// Team members: 
// 1.	Anusha Gurram – G01514835
// 2.	Bala Naga Tirumala Kiran Annadata – G01508483 

// This DTO class represents the survey data sent back to the client as a response.  
// It maps entity data to a clean API-friendly format using the fromEntity() conversion method.


package com.example.studentsurveymanager.dto;

import com.example.studentsurveymanager.entity.Survey;

import java.time.LocalDate;
import java.util.List;

public class SurveyResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String street;
    private String city;
    private String state;
    private String zip;
    private String telephone;
    private String email;
    private LocalDate dateOfSurvey;
    private List<String> likedMost;
    private String interestSource;
    private String recommendLikelihood;
    private String comments;

    public static SurveyResponse fromEntity(Survey survey) {
        SurveyResponse response = new SurveyResponse();
        response.setId(survey.getId());
        response.setFirstName(survey.getFirstName());
        response.setLastName(survey.getLastName());
        response.setStreet(survey.getStreet());
        response.setCity(survey.getCity());
        response.setState(survey.getState());
        response.setZip(survey.getZip());
        response.setTelephone(survey.getTelephone());
        response.setEmail(survey.getEmail());
        response.setDateOfSurvey(survey.getDateOfSurvey());
        response.setLikedMost(survey.getLikedMost());
        response.setInterestSource(survey.getInterestSource());
        response.setRecommendLikelihood(survey.getRecommendLikelihood());
        response.setComments(survey.getComments());
        return response;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateOfSurvey() {
        return dateOfSurvey;
    }

    public void setDateOfSurvey(LocalDate dateOfSurvey) {
        this.dateOfSurvey = dateOfSurvey;
    }

    public List<String> getLikedMost() {
        return likedMost;
    }

    public void setLikedMost(List<String> likedMost) {
        this.likedMost = likedMost;
    }

    public String getInterestSource() {
        return interestSource;
    }

    public void setInterestSource(String interestSource) {
        this.interestSource = interestSource;
    }

    public String getRecommendLikelihood() {
        return recommendLikelihood;
    }

    public void setRecommendLikelihood(String recommendLikelihood) {
        this.recommendLikelihood = recommendLikelihood;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
