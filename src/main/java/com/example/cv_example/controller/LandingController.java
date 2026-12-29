package com.example.cv_example.controller;

import com.example.cv_example.model.CvData;
import com.example.cv_example.service.CvInitializationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;


@Controller
@RequiredArgsConstructor
public class LandingController {

  private final CvInitializationService cvInitializationService;

  @GetMapping("/")
  public String redirectToForm(){
    return "redirect:/cv-form";
  }

  @GetMapping("/cv-form")
  public String showCvForm(Model model) {

    CvData cvData = cvInitializationService.initializeCvData();
//    model.addAttribute("firstName", cvData.getPersonalDetails().getFirstName());

//    model.addAllAttributes(Map.of(
//        "firstName", cvData.getPersonalDetails().getFirstName(),
//        "lastName", cvData.getPersonalDetails().getLastName(),
//        "email", cvData.getPersonalDetails().getEmail(),
//        "phone", cvData.getPersonalDetails().getPhone(),
//        "address", cvData.getPersonalDetails().getAddress(),
//        "city", cvData.getPersonalDetails().getCity(),
//        "province", cvData.getPersonalDetails().getProvince(),
//        "postalCode", cvData.getPersonalDetails().getPostalCode(),
//        "summary", cvData.getPersonalDetails().getProfessionalSummary()
//    ));

    model.addAttribute("cvData", cvData);

    return "cv-form";
  }

  @PostMapping("/generate-cv")
  public String generateCv(@ModelAttribute CvData cvData, RedirectAttributes redirectAttributes) {
    redirectAttributes.addFlashAttribute("cvData", cvData);
    return "redirect:/cv-preview";
  }

  @GetMapping("/cv-preview")
  public String cvPreview(@ModelAttribute("cvData") CvData cvData, Model model) {
    if (cvData.getPersonalDetails() == null) {
      cvData = cvInitializationService.initializeCvData();
    }

    model.addAttribute("cvData", cvData);
    return "index";
  }
}
