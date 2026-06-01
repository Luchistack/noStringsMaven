package africa.semicolon.noStrings.dtos.request;

import lombok.Data;

@Data
public class SendMessageRequest {
    private String SenderId;
    private String receiverId;
    private String message;
}
