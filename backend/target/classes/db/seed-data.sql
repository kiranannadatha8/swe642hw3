-- Team members: 
-- 1.	Anusha Gurram – G01514835
-- 2.	Bala Naga Tirumala Kiran Annadata – G01508483 

-- Inserts a survey record for Alex Morgan if it doesn't already exist.  
-- Inserts a survey record for Jordan Lee if it doesn't already exist.


INSERT INTO surveys (id, first_name, last_name, street, city, state, zip, telephone, email, date_of_survey,
                     liked_most, interest_source, recommend_likelihood, comments)
SELECT 1, 'Alex', 'Morgan', '123 Campus Drive', 'Fairfax', 'VA', '22030', '703-555-1234',
       'alex.morgan@example.edu', '2024-04-01', 'students,campus,sports', 'Internet',
       'Very Likely', 'I really enjoyed the campus tour.'
WHERE NOT EXISTS (SELECT 1 FROM surveys WHERE id = 1);

INSERT INTO surveys (id, first_name, last_name, street, city, state, zip, telephone, email, date_of_survey,
                     liked_most, interest_source, recommend_likelihood, comments)
SELECT 2, 'Jordan', 'Lee', '456 University Way', 'Arlington', 'VA', '22201', '703-555-5678',
       'jordan.lee@example.edu', '2024-04-05', 'location,students', 'Friends',
       'Likely', 'Excited to join the student community.'
WHERE NOT EXISTS (SELECT 1 FROM surveys WHERE id = 2);
