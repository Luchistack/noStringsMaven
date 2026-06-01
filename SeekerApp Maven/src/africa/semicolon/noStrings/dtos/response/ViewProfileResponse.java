package africa.semicolon.noStrings.dtos.response;


import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ViewProfileResponse {
    private String id;
    private String seekerId;
    private String name;
    private String bio;
    private  String location;
    private LocalDate dob;
    private Gender gender;
    private String message;

}
