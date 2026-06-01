package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;


@Data
public class RegisterSeekerResponse {

    private String id;
    private String name;
    private Gender gender;
    private String currentLocation;
    private String password;
    private String email;
    private String message;



}
