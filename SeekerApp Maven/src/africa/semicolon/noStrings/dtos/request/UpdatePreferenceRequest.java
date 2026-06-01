package africa.semicolon.noStrings.dtos.request;

import africa.semicolon.noStrings.data.enums.BodyType;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;


@Data
public class UpdatePreferenceRequest {

    private String seekerId;
    private Gender preferedGender;
    private BodyType preferredBodyType;
    private int minAge;
    private int maxAge;
    private String preferredLocation;
}
