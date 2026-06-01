package africa.semicolon.noStrings.data.repository;
import static org.junit.jupiter.api.Assertions.*;

import africa.semicolon.noStrings.data.enums.Complexion;
import africa.semicolon.noStrings.data.enums.Gender;
import africa.semicolon.noStrings.data.models.ChatMessage;
import africa.semicolon.noStrings.data.models.Preference;
import africa.semicolon.noStrings.data.models.Seeker;
import africa.semicolon.noStrings.exceptions.preferenceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PreferenceRepositoryImlTest {
    private PreferenceRepositoryImpl repository;


    @BeforeEach
    public void setUp(){

    repository =new PreferenceRepositoryImpl();
}


    @Test
    public void testThatRepositoryCanAddPreference(){


        Preference preference = new Preference();

        preference.setId("1");
        preference.setPreferedGender(Gender.FEMALE);
        preference.setPreferedComplexion(Complexion.DARK);
        preference.setOccupation("Model");
        preference.setMaximumAge(30);
        preference.setMinimumAge(22);
        preference.setMaximumHeight(170);
        preference.setMinimumHeight(120);
        preference.setWantsASmoker(false);
        preference.setWantsADrinker(true);
        preference.setWantsChildren(true);


        repository.addPreference(preference);

        Preference foundPreference = repository.findById("1");

        assertEquals(preference, foundPreference);


    }

    @Test
    public void testThatPreferenceRepositoryCanDeleteById(){


        Preference preference = new Preference();

        preference.setId("1");
        preference.setPreferedGender(Gender.FEMALE);
        preference.setPreferedComplexion(Complexion.DARK);
        preference.setOccupation("Model");
        preference.setMaximumAge(30);
        preference.setMinimumAge(22);
        preference.setMaximumHeight(170);
        preference.setMinimumHeight(120);
        preference.setWantsASmoker(false);
        preference.setWantsADrinker(true);
        preference.setWantsChildren(true);

        repository.addPreference(preference);
        Preference foundPreference = repository.findById("1");

        Preference preferenceTwo = new Preference();

        preferenceTwo.setId("2");
        preferenceTwo.setPreferedGender(Gender.FEMALE);
        preferenceTwo.setPreferedComplexion(Complexion.DARK);
        preferenceTwo.setOccupation("Model");
        preferenceTwo.setMaximumAge(30);
        preferenceTwo.setMinimumAge(22);
        preferenceTwo.setMaximumHeight(170);
        preferenceTwo.setMinimumHeight(120);
        preferenceTwo.setWantsASmoker(false);
        preferenceTwo.setWantsADrinker(true);
        preferenceTwo.setWantsChildren(true);

        repository.addPreference(preferenceTwo);
        Preference foundPreferenceTwo = repository.findById("2");

        repository.delete("2");

        assertEquals(1, repository.count());






    }

    @Test
    public void testThatPreferenceRepositoryCanCountAllPreference() {

        Preference preference = new Preference();

        preference.setId("1");
        preference.setPreferedGender(Gender.FEMALE);
        preference.setPreferedComplexion(Complexion.DARK);
        preference.setOccupation("Model");
        preference.setMaximumAge(30);
        preference.setMinimumAge(22);
        preference.setMaximumHeight(170);
        preference.setMinimumHeight(120);
        preference.setWantsASmoker(false);
        preference.setWantsADrinker(true);
        preference.setWantsChildren(true);

        repository.addPreference(preference);
        Preference foundPreference = repository.findById("1");

        Preference preferenceTwo = new Preference();

        preferenceTwo.setId("2");
        preferenceTwo.setPreferedGender(Gender.FEMALE);
        preferenceTwo.setPreferedComplexion(Complexion.DARK);
        preferenceTwo.setOccupation("Model");
        preferenceTwo.setMaximumAge(30);
        preferenceTwo.setMinimumAge(22);
        preferenceTwo.setMaximumHeight(170);
        preferenceTwo.setMinimumHeight(120);
        preferenceTwo.setWantsASmoker(false);
        preferenceTwo.setWantsADrinker(true);
        preferenceTwo.setWantsChildren(true);

        repository.addPreference(preferenceTwo);
        Preference foundPreferenceTwo = repository.findById("2");


        assertEquals(2, repository.count());


    }

    @Test
    void testFindById_returnsNullForNonExistentPreference() {


        preferenceNotFoundException exception =
                assertThrows(preferenceNotFoundException.class, ()-> repository.findById("999"));

        assertEquals("Preference Id does not exist", exception.getMessage());

    }



    }
