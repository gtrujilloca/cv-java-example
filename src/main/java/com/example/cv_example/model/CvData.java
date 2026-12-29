package com.example.cv_example.model;

import lombok.Data;

import java.util.List;

@Data
public class CvData {
  private PersonalDetails personalDetails;
  private List<Education> educationList;
  private List<Experience> experienceList;
  private List<Skill> skillList;
}
