package africa.semicolon.noStrings.data.models;

import africa.semicolon.noStrings.data.enums.BodyType;
import africa.semicolon.noStrings.data.enums.Complexion;
import africa.semicolon.noStrings.data.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Builder
@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Preference {

    @Id
    private String seekerId;
    private Gender preferedGender;
    private BodyType preferredBodyType;
    private int minAge;
    private int maxAge;
    private String preferredLocation;

}
