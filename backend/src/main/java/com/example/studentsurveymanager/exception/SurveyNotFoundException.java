// Team members: 
// 1.	Anusha Gurram – G01514835
// 2.	Bala Naga Tirumala Kiran Annadata – G01508483 

// This custom exception is thrown when a survey with a given ID does not exist.  

package com.example.studentsurveymanager.exception;

public class SurveyNotFoundException extends RuntimeException {
    public SurveyNotFoundException(Long id) {
        super("Survey with id " + id + " not found");
    }
}
