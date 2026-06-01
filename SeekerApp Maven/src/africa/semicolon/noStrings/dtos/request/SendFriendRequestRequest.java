package africa.semicolon.noStrings.dtos.request;

import lombok.Data;

@Data
public class SendFriendRequestRequest {
    public String senderId;
    private String receiverId;

}
