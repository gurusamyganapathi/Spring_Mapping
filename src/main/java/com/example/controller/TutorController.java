package com.example.controller;

import com.example.model.Tutor;
import com.example.service.TutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tutors")
public class TutorController {

    private static final Logger logger = LoggerFactory.getLogger(TutorController.class);

    @Autowired
    private TutorService tutorService;


    @GetMapping("/all")
    public List<Tutor> getAllTutors(){
        return tutorService.getAllTutors();
    }

    @GetMapping("/{tutorId}")
    public ResponseEntity<Tutor> getEmployeeById(@PathVariable Long tutorId) {
        logger.info("Reteriving tutor with ID: {}", tutorId);
        return tutorService.getTutorById(tutorId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public Tutor createEmployee(@Valid @RequestBody Tutor tutor) {
        logger.info("Create a tutor: {}", tutor.getTutorName());
        return tutorService.saveTutor(tutor);

    }

    @PutMapping("/{tutorId}")
    public ResponseEntity<Tutor> updateEmployee(@PathVariable Long tutorId, @Valid @RequestBody Tutor tutor) {
        try {
            Tutor updated = tutorService.updateTutor(tutorId, tutor);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{tutorId}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long tutorId) {
        logger.info("Received to delete tutor with ID: {}", tutorId);
        tutorService.deleteTutor(tutorId);
        return ResponseEntity.noContent().build();
    }
}
