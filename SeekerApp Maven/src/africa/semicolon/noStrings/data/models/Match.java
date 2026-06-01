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

@Document
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Match {

    @Id
    private String id;
    private String seekerId;
    private String name;
    private String bio;
    private Gender gender;
    private BodyType bodyType;
    private String occupation;
    private LocalDate dob;
    private String location;
    private String message;
}
