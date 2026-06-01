package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.BodyType;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;


@Data
public class ViewPreferenceResponse {

        private String id;
        private String seekerId;
        private Gender preferedGender;
        private BodyType preferedBodyType;
        private int minAge;
        private int maxAge;
        private String preferredLocation;
        private String message;

    }


