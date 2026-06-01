package africa.semicolon.noStrings.services;


import africa.semicolon.noStrings.data.models.Seeker;
import africa.semicolon.noStrings.data.repository.SeekerRepository;
import africa.semicolon.noStrings.dtos.request.RegisterSeekerRequest;
import africa.semicolon.noStrings.dtos.response.RegisterSeekerResponse;
import africa.semicolon.noStrings.exceptions.SeekerNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


    @RequiredArgsConstructor
public class SeekerServiceImpl implements SeekerService {

        private  final SeekerRepository seekerRepository;

    @Override
    public RegisterSeekerResponse registerSeeker(RegisterSeekerRequest request) {
        return null;
    }

    @Override
    public RegisterSeekerResponse findById(String id) {
        Seeker seeker = seekerRepository.findById(id)
                .orElseThrow(() -> new SeekerNotFoundException("Seeker not found"));

        return mapToResponse(seeker);
    }


    private RegisterSeekerResponse mapToResponse(Seeker seeker) {
        RegisterSeekerResponse response = new RegisterSeekerResponse();

        response.setId(seeker.getId());
        response.setName(seeker.getName());
        response.setGender(seeker.getGender());
        response.setCurrentLocation(seeker.getCurrentLocation());

        return response;

    }

    @Override
    public List<RegisterSeekerResponse> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(String id) {

    }

}
