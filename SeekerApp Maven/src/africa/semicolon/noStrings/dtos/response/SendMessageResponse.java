package africa.semicolon.noStrings.dtos.response;


import lombok.Data;

@Data
public class SendMessageResponse {

    private String SenderId;
    private String receiverId;
    private String message;
    private String chatMessageId;

}
