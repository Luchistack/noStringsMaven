package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.dtos.request.SetPreferenceRequest;
import africa.semicolon.noStrings.dtos.request.UpdatePreferenceRequest;
import africa.semicolon.noStrings.dtos.response.SetPreferenceResponse;
import africa.semicolon.noStrings.dtos.response.UpdatePreferenceResponse;
import africa.semicolon.noStrings.dtos.response.ViewPreferenceResponse;

public interface PreferenceServices {

    SetPreferenceResponse setPreference(SetPreferenceRequest request);
    UpdatePreferenceResponse updatePreference(UpdatePreferenceRequest request);
    ViewPreferenceResponse viewPreference(String seekerId);
}
