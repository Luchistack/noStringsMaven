package africa.semicolon.noStrings.data.repository;


import africa.semicolon.noStrings.data.enums.BodyType;
import africa.semicolon.noStrings.data.enums.Complexion;
import africa.semicolon.noStrings.data.enums.Gender;
import africa.semicolon.noStrings.data.models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ProfileRepositoryImplTest {

    private Seeker seeker;
    private ProfileRepositoryImpl repository;

    @BeforeEach
    public void setUp() {


        repository = new ProfileRepositoryImpl();

        seeker = new Seeker(
                "1",
                "Faith",
                LocalDate.of(2000, 5, 24),
                Gender.FEMALE,
                "Lagos",
                170,
                Complexion.EBONY,
                "ftoluchi@gmail.com",
                "@Semicolon123"

        );
    }

        @Test
        public void testThatProfileCanBeAdded () {


        Profile profile = new Profile(
                "1",
                seeker,
                "Software Developer",
                BodyType.CURVY,
                "Simple and easy going person");

        repository.add(profile);

        assertEquals(profile, repository.findById("1"));
    }

        @Test
        public void testThatProfileCanAddXYZAndReturnXZ () {

        repository = new ProfileRepositoryImpl();

            Profile profileOne = new Profile(
                    "1",
                    seeker,
                    "Software Developer",
                    BodyType.CURVY,
                    "Simple and easy going person");

            Profile profileTwo = new Profile(
                    "2",
                    seeker,
                    "Chef",
                    BodyType.SLIM,
                    "easy going person");

            Profile profileThree = new Profile(
                    "3",
                    seeker,
                    "Developer",
                    BodyType.CHUBY,
                    "Simple person");


            repository.add(profileOne);
        repository.add(profileTwo);
        repository.add(profileThree);

        assertEquals(profileOne, repository.findProfile(profileOne));
        assertEquals(profileThree, repository.findProfile(profileThree));
    }
    }

