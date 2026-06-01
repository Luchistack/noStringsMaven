package africa.semicolon.noStrings.dtos.request;

import africa.semicolon.noStrings.data.enums.Complexion;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.Data;

import java.time.LocalDate;


@Data
public class RegisterSeekerRequest {

    private String name;
    private Gender gender;
    private String email;
    private String password;
    private LocalDate date0fDate;
    private String currentLocation;
    private int heightInCM;
    private Complexion complexion;
}
