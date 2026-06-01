package africa.semicolon.noStrings.dtos.response;

import lombok.Data;


@Data
public class ViewMessagesResponse {


    private String message;
    private String receiverId;
    private String SenderId;

}
