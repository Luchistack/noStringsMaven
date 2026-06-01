package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.FriendRequestStatus;
import lombok.Data;

@Data
public class ViewFriendRequestResponse {

    private String message;
    private String receiverId;
    private String SenderId;
    private FriendRequestStatus friendRequestStatus;

}
