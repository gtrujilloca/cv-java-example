package com.example.cv_example.service;

import com.example.cv_example.model.*;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class CvInitializationServiceImpl implements CvInitializationService {
  @Override
  public CvData initializeCvData() {
    CvData cvData = new CvData();

    // Personal details
    PersonalDetails personalDetails = new PersonalDetails();
    personalDetails.setFirstName("John");
    personalDetails.setLastName("Doe");
    personalDetails.setEmail("johndoe@email.com");
    personalDetails.setPhone("123-456-7890");
    personalDetails.setAddress("123 Main St");
    personalDetails.setCity("Anytown");
    personalDetails.setProvince("State");
    personalDetails.setPostalCode("12345");
    personalDetails.setProfessionalSummary("Experienced software developer with a passion for creating innovative solutions.");

    cvData.setPersonalDetails(personalDetails);

    // Education Data
    Education education = new Education();
    education.setInstitution("University of Example");
    education.setDegree("Bachelor of Science in Computer Science");
    education.setPeriod("2010 - 2014");
    education.setDescription("Graduated with honors, focusing on software development and algorithms.");

    cvData.setEducationList(Collections.singletonList(education));

    // Experience data
    Experience experience = new Experience();
    experience.setJobTitle("Software Engineer");
    experience.setCompany("Tech Solutions Inc.");
    experience.setPeriod("2015 - Present");
    experience.setDescription("Developed and maintained web applications, collaborating with cross-functional teams to deliver high-quality software solutions.");

    cvData.setExperienceList(List.of(experience));

    // Skills data
    Skill skill = new Skill();
    skill.setName("Java");
    skill.setLevel("Advanced");

    Skill skill2 = new Skill();
    skill2.setName("Spring Boot");
    skill2.setLevel("Intermediate");

    cvData.setSkillList(Arrays.asList(skill, skill2));


    return cvData;
  }
}
