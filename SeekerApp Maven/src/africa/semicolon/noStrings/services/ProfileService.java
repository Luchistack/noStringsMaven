package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.dtos.request.CreateProfileRequest;
import africa.semicolon.noStrings.dtos.request.DeleteProfileRequest;
import africa.semicolon.noStrings.dtos.request.UpdateProfileRequest;
import africa.semicolon.noStrings.dtos.request.ViewProfileRequest;
import africa.semicolon.noStrings.dtos.response.CreateProfileResponse;
import africa.semicolon.noStrings.dtos.response.DeleteProfileResponse;
import africa.semicolon.noStrings.dtos.response.UpdateProfileResponse;
import africa.semicolon.noStrings.dtos.response.ViewProfileResponse;

public interface ProfileService {

    CreateProfileResponse createProfile(CreateProfileRequest request);
    UpdateProfileResponse updateProfile(UpdateProfileRequest request);
    ViewProfileResponse viewProfile(String senderId);
    DeleteProfileResponse deleteProfile(String senderId);

}
