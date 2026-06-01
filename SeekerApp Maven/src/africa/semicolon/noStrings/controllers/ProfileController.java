package africa.semicolon.noStrings.controllers;

import africa.semicolon.noStrings.dtos.request.*;
import africa.semicolon.noStrings.dtos.response.*;
import africa.semicolon.noStrings.services.ProfileService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }


    @PostMapping("/Create")
    public CreateProfileResponse createProfile(@RequestBody CreateProfileRequest request){
        return profileService.createProfile(request);
    }
    @PutMapping("/Update")
    public UpdateProfileResponse updateProfile(@RequestBody UpdateProfileRequest request){
        return profileService.updateProfile(request);
    }

    @DeleteMapping("/delete")
    public DeleteProfileResponse deleteProfile(@PathVariable String senderId){
        return profileService.deleteProfile(senderId);
    }

    @GetMapping("/view")
    public ViewProfileResponse viewProfile(@PathVariable String senderId){
        return profileService.viewProfile(senderId);
    }


}
