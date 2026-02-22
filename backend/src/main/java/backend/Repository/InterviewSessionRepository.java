package backend.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import backend.Models.InterviewSession;

public interface InterviewSessionRepository
        extends MongoRepository<InterviewSession, String> {
}
