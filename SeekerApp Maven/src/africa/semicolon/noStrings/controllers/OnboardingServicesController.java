package africa.semicolon.noStrings.controllers;

import africa.semicolon.noStrings.dtos.request.RegisterSeekerRequest;
import africa.semicolon.noStrings.dtos.response.RegisterSeekerResponse;
import africa.semicolon.noStrings.services.OnboardingServices;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/onboarding")
public class OnboardingServicesController  {

    private final OnboardingServices onboardingServices;


    public OnboardingServicesController(OnboardingServices onboardingServices) {
        this.onboardingServices = onboardingServices;
    }

    @PostMapping("/register")
    public RegisterSeekerResponse registerSeeker(@RequestBody RegisterSeekerRequest request){
        return onboardingServices.registerSeeker(request);
    }
}