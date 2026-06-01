package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.data.enums.Complexion;
import africa.semicolon.noStrings.data.enums.Gender;
import africa.semicolon.noStrings.data.models.Preference;
import africa.semicolon.noStrings.data.models.Seeker;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PreferenceRepository extends MongoRepository<Preference, String> {



}


