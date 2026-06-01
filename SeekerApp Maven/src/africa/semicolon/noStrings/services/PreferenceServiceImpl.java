package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.Preference;
import africa.semicolon.noStrings.data.models.Profile;
import africa.semicolon.noStrings.data.repository.PreferenceRepository;
import africa.semicolon.noStrings.dtos.request.SetPreferenceRequest;
import africa.semicolon.noStrings.dtos.request.UpdatePreferenceRequest;
import africa.semicolon.noStrings.dtos.response.SetPreferenceResponse;
import africa.semicolon.noStrings.dtos.response.UpdatePreferenceResponse;
import africa.semicolon.noStrings.dtos.response.ViewPreferenceResponse;
import africa.semicolon.noStrings.exceptions.PreferenceNotFoundException;
import africa.semicolon.noStrings.exceptions.ProfileNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class PreferenceServiceImpl implements PreferenceServices{

    private final PreferenceRepository preferenceRepository;

    public PreferenceServiceImpl(PreferenceRepository preferenceRepository) {
        this.preferenceRepository = preferenceRepository;
    }


    @Override
    public SetPreferenceResponse setPreference(SetPreferenceRequest request) {
        Preference preference = Preference.builder()
                .seekerId(request.getSeekerId())
                .preferedGender(request.getPreferedGender())
                .preferredLocation(request.getPreferredLocation())
                .preferredBodyType(request.getPreferredBodyType())
                .minAge(request.getMinAge())
                .maxAge(request.getMaxAge())
                .build();

        preferenceRepository.save(preference);

        SetPreferenceResponse response = new SetPreferenceResponse();

        response.setSeekerId(preference.getSeekerId());
        response.setPreferedGender(preference.getPreferedGender());
        response.setPreferredLocation(preference.getPreferredLocation());
        response.setPreferedBodyType(preference.getPreferredBodyType());
        response.setMinAge(preference.getMinAge());
        response.setMaxAge(preference.getMaxAge());
        return response;
    }

    @Override
    public UpdatePreferenceResponse updatePreference(UpdatePreferenceRequest request) {
        Preference preference = preferenceRepository.findById(request.getSeekerId())
                  .orElseThrow(() -> new PreferenceNotFoundException("Preference not found"));

        preference.setSeekerId(preference.getSeekerId());
        preference.setPreferedGender(preference.getPreferedGender());
        preference.setPreferredLocation(preference.getPreferredLocation());
        preference.setPreferredBodyType(preference.getPreferredBodyType());
        preference.setMinAge(preference.getMinAge());
        preference.setMaxAge(preference.getMaxAge());

        preferenceRepository.save(preference);


        UpdatePreferenceResponse response = new UpdatePreferenceResponse();

        response.setSeekerId(preference.getSeekerId());
        response.setPreferedGender(preference.getPreferedGender());
        response.setPreferredLocation(preference.getPreferredLocation());
        response.setPreferredBodyType(preference.getPreferredBodyType());
        response.setMinAge(preference.getMinAge());
        response.setMaxAge(preference.getMaxAge());

        return response;


    }

    @Override
    public ViewPreferenceResponse viewPreference(String seekerId) {
        Preference preference = preferenceRepository.findById(seekerId)
                .orElseThrow(() -> new PreferenceNotFoundException("Preference not found"));


        ViewPreferenceResponse response = new ViewPreferenceResponse();

        response.setSeekerId(preference.getSeekerId());
        response.setPreferedGender(preference.getPreferedGender());
        response.setPreferredLocation(preference.getPreferredLocation());
        response.setPreferedBodyType(preference.getPreferredBodyType());
        response.setMinAge(preference.getMinAge());
        response.setMaxAge(preference.getMaxAge());
        response.setMessage("Preference updated successfully");

        return response;

    }
}
