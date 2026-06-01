package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.FriendRequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeclineFriendRequestResponse {

    private String message;
    private String friendRequestId;
    private FriendRequestStatus friendRequestStatus;

}
