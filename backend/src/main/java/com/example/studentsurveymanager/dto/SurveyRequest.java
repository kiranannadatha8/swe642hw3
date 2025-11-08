// Team members: 
// 1.	Anusha Gurram – G01514835
// 2.	Bala Naga Tirumala Kiran Annadata – G01508483
 
// This DTO class captures and validates the incoming survey data from the client side.  
// It includes personal details, survey preferences, and validation constraints to ensure input accuracy.


package com.example.studentsurveymanager.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public class SurveyRequest {

    @NotBlank
    @Size(max = 100)
    private String firstName;

    @NotBlank
    @Size(max = 100)
    private String lastName;

    @NotBlank
    @Size(max = 200)
    private String street;

    @NotBlank
    @Size(max = 100)
    private String city;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{2}$", message = "State must be a valid 2-letter code")
    private String state;

    @NotBlank
    @Pattern(regexp = "^\\d{5}(?:-\\d{4})?$", message = "Zip must be a valid US zip code")
    private String zip;

    @NotBlank
    @Pattern(regexp = "^[0-9 ()+-]{7,25}$", message = "Telephone must contain 7-25 digits")
    private String telephone;

    @NotBlank
    @Email
    @Size(max = 150)
    private String email;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfSurvey;

    @NotNull
    @Size(min = 1, message = "Select at least one option")
    private List<@NotBlank String> likedMost;

    @NotBlank
    private String interestSource;

    @NotBlank
    private String recommendLikelihood;

    @Size(max = 1000)
    private String comments;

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
