package africa.semicolon.noStrings.dtos.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeleteFriendRequestResponse {
    private String message;
    private String friendRequestId;
}
