package com.unitutor.client.service;

import com.unitutor.client.model.Feedback;
import com.unitutor.client.repository.FeedbackRepository;
import java.util.List;

public class FeedbackService {
    private FeedbackRepository repository;

    public FeedbackService(FeedbackRepository repository) {
        this.repository = repository;
    }

    public void saveFeedback(Feedback feedback) {
        repository.save(feedback);
    }

    public void saveFeedbackForTutoring(int tutoriaId, int rating, String comment) {
        repository.saveFeedbackForTutoring(tutoriaId, rating, comment);
    }

    public void sendFeedback(int studentId, int tutorId, int rating, String comment) {
        Feedback feedback = new Feedback(studentId, tutorId, rating, comment);
        repository.save(feedback);
    }

    public List<Feedback> getTutorFeedbacks(int tutorId) {
        return repository.findByTutorId(tutorId);
    }

    public double getTutorAverageRating(int tutorId) {
        return repository.calculateAverageRating(tutorId);
    }
}
