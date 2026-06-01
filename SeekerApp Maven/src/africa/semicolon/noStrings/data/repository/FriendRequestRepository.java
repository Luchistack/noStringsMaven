package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.data.models.FriendRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FriendRequestRepository extends MongoRepository<FriendRequest, String> {

    }