package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.Preference;
import africa.semicolon.noStrings.data.models.Profile;
import africa.semicolon.noStrings.data.models.Seeker;
import africa.semicolon.noStrings.data.repository.SeekerRepository;
import africa.semicolon.noStrings.dtos.request.CreateProfileRequest;
import africa.semicolon.noStrings.dtos.request.RegisterSeekerRequest;
import africa.semicolon.noStrings.dtos.response.CreateProfileResponse;
import africa.semicolon.noStrings.dtos.response.RegisterSeekerResponse;

public interface OnboardingServices {

    RegisterSeekerResponse registerSeeker(RegisterSeekerRequest request);
    CreateProfileResponse createProfile(CreateProfileRequest request);
    public void setPreference(Seeker seeker, Preference preference);


}
