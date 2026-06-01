package africa.semicolon.noStrings.controllers;


import africa.semicolon.noStrings.dtos.request.SetPreferenceRequest;
import africa.semicolon.noStrings.dtos.request.UpdatePreferenceRequest;
import africa.semicolon.noStrings.dtos.response.SetPreferenceResponse;
import africa.semicolon.noStrings.dtos.response.UpdatePreferenceResponse;
import africa.semicolon.noStrings.dtos.response.ViewPreferenceResponse;
import africa.semicolon.noStrings.services.PreferenceServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Preference")
public class PreferenceController {

    private final PreferenceServices preferenceServices;

    public PreferenceController(PreferenceServices preferenceServices) {
        this.preferenceServices = preferenceServices;
    }

    @PostMapping("/set")
    public SetPreferenceResponse setPreference(@RequestBody SetPreferenceRequest request) {
        return preferenceServices.setPreference(request);
    }

    @PutMapping("/update")
    public UpdatePreferenceResponse updatePreference(@RequestBody UpdatePreferenceRequest request){
        return preferenceServices.updatePreference(request);
    }

    @GetMapping("/view")
    public ViewPreferenceResponse viewPreference(@PathVariable String seekerId){
        return preferenceServices.viewPreference(seekerId);
    }



}
