package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.BodyType;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;


@Data
public class ViewMatchResponse {

    private String id;
    private String name;
    private String location;
    private Gender gender;
    private BodyType bodyType;
    private String bio;
    private String message;

}
