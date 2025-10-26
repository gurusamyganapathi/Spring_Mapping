package com.example.service;

import com.example.exception.TutorNotFound;
import com.example.model.Tutor;
import com.example.repo.TutorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TutorService {

    private static final Logger logger = LoggerFactory.getLogger(TutorService.class);

    @Autowired
    private TutorRepository tutorRepository;

    public List<Tutor> getAllTutors() {
        logger.debug("Reterieving all tutors from database.");
        return tutorRepository.findAll();
    }

    public Optional<Tutor> getTutorById(Long tutorId) {
        logger.debug("Reterieving tutor by ID: {}", tutorId);
        return Optional.ofNullable(tutorRepository.findById(tutorId).orElseThrow(() -> new TutorNotFound(tutorId)));

    }

    public Tutor saveTutor(Tutor tutor) {
        logger.debug("Create a new tutor: {}", tutor.getTutorName());
        return tutorRepository.save(tutor);
    }

    public Tutor updateTutor(Long tutorId, Tutor updatedTutor) {
        logger.debug("Updating tutor with ID: {}", tutorId);
        Optional<Tutor> existingTutorOpt = tutorRepository.findById(tutorId);

        if (existingTutorOpt.isPresent()) {

            Tutor existingTutor = existingTutorOpt.get();

            existingTutor.setTutorName(updatedTutor.getTutorName());
            existingTutor.setTutorSubject(updatedTutor.getTutorSubject());
            existingTutor.setTutorSalary(updatedTutor.getTutorSalary());

            return tutorRepository.save(existingTutor);
        } else {
            throw new RuntimeException("Tutor not found with ID: " + tutorId);
        }
    }

    public void deleteTutor(Long tutorId) {
        logger.debug("Deleting tutor with ID: {}", tutorId);
        tutorRepository.deleteById(tutorId);
    }

}
