package africa.semicolon.noStrings.data.models;

import africa.semicolon.noStrings.data.enums.BodyType;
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
public class Profile {

    @Id
    private String id;
    private String seekerId;
    private String name;
    private String location;
    private Gender gender;
    private LocalDate dob;
    private String occupation;
    private BodyType bodyType;
    private String bio;
    private String message;

}

