package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.data.models.Seeker;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SeekerRepository extends MongoRepository<Seeker, String> {

}
