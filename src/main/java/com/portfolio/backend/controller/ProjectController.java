package com.portfolio.backend.controller;

import com.portfolio.backend.model.Project;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Arrays;
import java.util.List;

//... other imports

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "https://munnafjilani.vercel.app/") 
public class ProjectController {

 @GetMapping
 public List<Project> getAllProjects() {
     // Updated Mock Data from Resume
     return Arrays.asList(
         new Project(
             1L, 
             "Parcel Management System (Microservices Migration)", 
             "Migrated a monolithic Spring Boot application to a Microservices architecture (Customer, Booking, and Eureka services) integrated with an Angular SPA, focusing on inter-service communication via a single-port proxy and implementing advanced role-based validation for robust data integrity.", 
             new String[]{"Spring Boot", "Angular", "Microservices", "Java", "Eureka", "SQL"}, 
             "https://github.com/munnaf/parcel-system-ms", // Placeholder link
             "#"
         ),
         new Project(
             2L, 
             "Company Website Development", 
             "Led full-stack development of a foundational company website, enhancing user interface and integrating HTML, CSS, Python, and MySQL for dynamic functionality and database integration.", 
             new String[]{"HTML", "CSS", "Python", "MySQL", "JavaScript"}, 
             "https://github.com/munnaf/company-website", // Placeholder link
             "#"
         ),
         new Project(
             3L, 
             "AI/ML College Admissions Prediction Model", 
             "Developed a college admissions prediction model independently using Python and Machine Learning, showcasing advanced algorithmic skills and proficiency in relevant libraries. This includes the NIT-IIT Category-wise Rank Cut Off program.", 
             new String[]{"Python", "Machine Learning", "Algorithmic Decision-Making"}, 
             "https://github.com/munnaf/admission-predictor", // Placeholder link
             "#"
         ),
         new Project(
             4L, 
             "SMART BIKE KEYS (Award-Winning Project)", 
             "Developed a project combining fingerprint sensor and RFID tag technology to start a motorcycle engine, demonstrating hands-on expertise in electronic systems and innovative applications. Received first prize in the CRUX-2K22 electronics event.", 
             new String[]{"Electronics", "Fingerprint Sensor", "RFID", "Innovation"}, 
             "https://github.com/munnaf/smart-bike-keys", // Placeholder link
             "#"
         )
     );
 }
}