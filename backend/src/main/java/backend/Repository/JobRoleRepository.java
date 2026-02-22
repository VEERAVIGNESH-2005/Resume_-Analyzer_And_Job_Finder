package backend.Repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import backend.Models.JobRole;

@Repository
public interface JobRoleRepository extends MongoRepository<JobRole, String> {
    Optional<JobRole> findByRoleName(String roleName);
}
