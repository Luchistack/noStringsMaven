package africa.semicolon.noStrings.data.models;

import africa.semicolon.noStrings.data.enums.Complexion;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;


@Builder
@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seeker {

    @Id
    private String id;
    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String currentLocation;
    private int heightInCM;
    private Complexion complexion;
    private String email;
    private String password;



}