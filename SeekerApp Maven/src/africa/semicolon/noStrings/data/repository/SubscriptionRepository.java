package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.data.models.Subscription;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SubscriptionRepository extends MongoRepository<Subscription, String> {

    Subscription findBySeekerId(String seekerId);

}
