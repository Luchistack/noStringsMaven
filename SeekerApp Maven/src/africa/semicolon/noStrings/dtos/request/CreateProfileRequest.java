package africa.semicolon.noStrings.dtos.request;

import africa.semicolon.noStrings.data.enums.BodyType;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateProfileRequest {

    private String seekerId;
    private String name;
    private LocalDate dob;
    private String occupation;
    private BodyType bodyType;
    private String bio;
    private String location;
    private Gender gender;
}
