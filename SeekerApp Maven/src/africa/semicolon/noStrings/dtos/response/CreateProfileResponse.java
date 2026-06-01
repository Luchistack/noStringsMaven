package africa.semicolon.noStrings.dtos.response;

import lombok.Data;

@Data
public class CreateProfileResponse {

    private String id;
    private String name;
    private String bio;
    private String location;
    private String message;
}
