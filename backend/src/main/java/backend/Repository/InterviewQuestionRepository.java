package backend.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import backend.Models.InterviewQuestion;

public interface InterviewQuestionRepository extends MongoRepository<InterviewQuestion , String>{

}
