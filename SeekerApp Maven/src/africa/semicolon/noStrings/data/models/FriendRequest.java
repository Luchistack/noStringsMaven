package africa.semicolon.noStrings.data.models;

import africa.semicolon.noStrings.data.enums.FriendRequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document
@Data

public class FriendRequest {

    @Id
    private String id;
    private String senderId;
    private String receiverId;
    private FriendRequestStatus friendRequestStatus;
}
