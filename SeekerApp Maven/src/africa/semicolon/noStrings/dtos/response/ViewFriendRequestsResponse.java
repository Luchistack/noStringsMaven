package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.FriendRequestStatus;
import lombok.Data;

@Data
public class ViewFriendRequestsResponse {

        private String message;
        private String friendRequestId;
        private FriendRequestStatus friendRequestStatus;
    }


