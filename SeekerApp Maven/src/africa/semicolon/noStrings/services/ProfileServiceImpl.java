package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.Profile;
import africa.semicolon.noStrings.data.repository.ProfileRepository;
import africa.semicolon.noStrings.dtos.request.CreateProfileRequest;
import africa.semicolon.noStrings.dtos.request.UpdateProfileRequest;
import africa.semicolon.noStrings.dtos.response.CreateProfileResponse;
import africa.semicolon.noStrings.dtos.response.DeleteProfileResponse;
import africa.semicolon.noStrings.dtos.response.UpdateProfileResponse;
import africa.semicolon.noStrings.dtos.response.ViewProfileResponse;
import africa.semicolon.noStrings.exceptions.ProfileNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public CreateProfileResponse createProfile(CreateProfileRequest request) {

        Profile profile = Profile.builder()
                .seekerId(request.getSeekerId())
                .name(request.getName())
                 .bio(request.getBio())
                .location(request.getLocation())
                .gender(request.getGender())
                .dob(request.getDob())
                .occupation(request.getOccupation())
                .bodyType(request.getBodyType())
                        .build();
                profileRepository.save(profile);

                CreateProfileResponse response = new CreateProfileResponse();
                response.setId(profile.getId());
                response.setName(profile.getName());
                response.setBio(profile.getBio());
                response.setLocation(profile.getLocation());
                response.setMessage("Profile created successfully");
                return response;

    }



    @Override
    public UpdateProfileResponse updateProfile(UpdateProfileRequest request) {
        Profile profile = profileRepository.findById(request.getId())
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));

        profile.setName(request.getName());
        profile.setBio(request.getBio());
        profile.setLocation(request.getLocation());
        profile.setGender(request.getGender());
        profile.setDob(request.getDob());
        profile.setOccupation(request.getOccupation());
        profile.setBodyType(request.getBodyType());
        profileRepository.save(profile);

        UpdateProfileResponse response = new UpdateProfileResponse();

        response.setName(profile.getName());
        response.setBio(profile.getBio());
        response.setLocation(profile.getLocation());
        response.setGender(profile.getGender());
        response.setDob(profile.getDob());
        response.setMessage("Profile updated successfully");
        return response;

    }

    @Override
    public ViewProfileResponse viewProfile(String seekerId) {
        Profile profile = profileRepository.findById(seekerId)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));

        ViewProfileResponse response = new ViewProfileResponse();

        response.setId(profile.getId());
        response.setName(profile.getName());
        response.setBio(profile.getBio());
        response.setLocation(profile.getLocation());
        response.setGender(profile.getGender());
        response.setDob(profile.getDob());
       response.setMessage("Profile retrieved successful");
       return response;

    }


    @Override
    public DeleteProfileResponse deleteProfile(String senderId) {
        Profile profile = profileRepository.findById(senderId)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));

                profileRepository.delete(profile);

                DeleteProfileResponse response = new DeleteProfileResponse();
                response.setMessage("Profile deleted successfully");
                return response;
    }
}
