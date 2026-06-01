package africa.semicolon.noStrings.dtos.request;

import africa.semicolon.noStrings.dtos.response.ViewMessagesResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ViewMessageRequest {

    private String id;
    private String senderId;
    private String receiverId;
    private LocalDateTime timeSent;

}
