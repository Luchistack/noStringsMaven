package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.data.models.Match;
import africa.semicolon.noStrings.services.MatchServices;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MatchServicesRepository extends MongoRepository<Match, String> {

    List<Match> findBySeekerId(String seekerId);


}
