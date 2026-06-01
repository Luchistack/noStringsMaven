package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.Preference;
import africa.semicolon.noStrings.data.models.Profile;
import africa.semicolon.noStrings.data.models.Seeker;
import africa.semicolon.noStrings.data.repository.PreferenceRepository;
import africa.semicolon.noStrings.data.repository.ProfileRepository;
import africa.semicolon.noStrings.data.repository.SeekerRepository;
import africa.semicolon.noStrings.dtos.request.CreateProfileRequest;
import africa.semicolon.noStrings.dtos.request.RegisterSeekerRequest;
import africa.semicolon.noStrings.dtos.response.CreateProfileResponse;
import africa.semicolon.noStrings.dtos.response.RegisterSeekerResponse;
import org.springframework.stereotype.Service;

@Service
public class OnboardingServiceImpl implements OnboardingServices{


    private final SeekerRepository seekerRepository;
    private final ProfileRepository profileRepository;
    private final PreferenceRepository preferenceRepository;


    public OnboardingServiceImpl(SeekerRepository seekerRepository, ProfileRepository profileRepository, PreferenceRepository preferenceRepository) {
        this.seekerRepository = seekerRepository;
        this.profileRepository = profileRepository;
        this.preferenceRepository = preferenceRepository;
    }


    @Override
    public RegisterSeekerResponse registerSeeker(RegisterSeekerRequest request) {
        Seeker seeker = Seeker.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .gender(request.getGender())
                .dateOfBirth(request.getDate0fDate())
                .currentLocation(request.getCurrentLocation())
                .heightInCM(request.getHeightInCM())
                .complexion(request.getComplexion())
                .build();
        seekerRepository.save(seeker);

        RegisterSeekerResponse response = new RegisterSeekerResponse();

        response.setId(seeker.getId());
        response.setName(seeker.getName());
        response.setGender(seeker.getGender());
        response.setEmail(seeker.getEmail());
        response.setCurrentLocation(seeker.getCurrentLocation());
        response.setMessage("Seeker registered successfully");
        return response;

    }


    @Override
    public CreateProfileResponse createProfile(CreateProfileRequest request) {

        Profile profile = new Profile();

        profile.setSeekerId(request.getSeekerId());
        profile.setName(request.getName());
        profile.setGender(request.getGender());
        profile.setBodyType(request.getBodyType());
        profile.setBio(request.getBio());
        profile.setLocation(request.getLocation());
        profile.setDob(request.getDob());

        profileRepository.save(profile);

        CreateProfileResponse response = new CreateProfileResponse();

        response.setId(profile.getId());
        response.setName(profile.getName());
        response.setMessage("Profile created successfully");
        return response;

    }

    @Override
    public void setPreference(Seeker seeker, Preference preference) {



    }

    }