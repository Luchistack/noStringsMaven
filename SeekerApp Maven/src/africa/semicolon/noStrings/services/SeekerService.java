package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.dtos.request.RegisterSeekerRequest;
import africa.semicolon.noStrings.dtos.response.RegisterSeekerResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SeekerService {


    RegisterSeekerResponse registerSeeker(RegisterSeekerRequest request);
    RegisterSeekerResponse findById(String id);
    List<RegisterSeekerResponse> findAll();
    void deleteById(String id);


    }

