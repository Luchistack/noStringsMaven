//package africa.semicolon.noStrings.data.repository;
//import africa.semicolon.noStrings.data.models.ChatMessage;
//
//
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class ChatMessageRepositoryImplTest {
//
//
//    @Test
//    public void testThatRepositoryCanAddMessage(){
//
//        ChatMessageRepositoryImpl repository = new ChatMessageRepositoryImpl();
//
//        ChatMessage message = new ChatMessage();
//
//        message.setId("1");
//
//        message.setContent("Hello beautiful");
//
//        repository.saveMessage(message);
//
//        ChatMessage foundMessage = repository.findMessageById("1");
//
//        assertEquals(message, foundMessage);
//
//
//    }
//
//    @Test
//    void testThatRepoCanDeleteById(){
//
//        ChatMessageRepositoryImpl repository = new ChatMessageRepositoryImpl();
//        ChatMessage message = new ChatMessage();
//
//        message.setId("2");
//        message.setContent("Whats up Gbasa?");
//
//        repository.saveMessage(message);
//
//        ChatMessage foundMessage = repository.findMessageById("2");
//
//        repository.deleteMessageById("2");
//
//        assertEquals(message, foundMessage);
//
//    }
//
//
//
//}