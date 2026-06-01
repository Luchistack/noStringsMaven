package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.data.models.ChatMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {


}