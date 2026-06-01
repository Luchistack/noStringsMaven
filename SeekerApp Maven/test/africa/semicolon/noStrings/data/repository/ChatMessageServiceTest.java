package africa.semicolon.noStrings.data.repository;

import africa.semicolon.noStrings.dtos.request.SendMessageRequest;
import africa.semicolon.noStrings.dtos.response.SendMessageResponse;
import africa.semicolon.noStrings.services.ChatMessageService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class ChatMessageServiceTest {

    @Autowired
    private ChatMessageService chatMessageService;

    @Test
    void testSendMessage() {
        SendMessageRequest request = new SendMessageRequest();

        request.setSenderId("1");
        request.setReceiverId("2");
        request.setMessage("Hello");

        SendMessageResponse response = chatMessageService.sendMessage(request);

        assertNotNull(response);

    }

    }

