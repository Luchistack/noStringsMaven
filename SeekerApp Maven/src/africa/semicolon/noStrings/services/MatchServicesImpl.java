package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.Match;
import africa.semicolon.noStrings.data.repository.MatchServicesRepository;
import africa.semicolon.noStrings.dtos.response.ViewMatchResponse;
import africa.semicolon.noStrings.dtos.response.ViewMatchesResponse;
import africa.semicolon.noStrings.exceptions.MatchNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class MatchServicesImpl implements MatchServices{

   private final MatchServicesRepository matchServicesRepository;

    public MatchServicesImpl(MatchServicesRepository matchServicesRepository) {
        this.matchServicesRepository = matchServicesRepository;
    }

    @Override
    public ViewMatchResponse viewMatch(String seekerId) {

        Match match = matchServicesRepository.findById(seekerId)
                .orElseThrow(() -> new MatchNotFoundException("Match not found"));

        ViewMatchResponse response = new ViewMatchResponse();

        response.setId(match.getId());
        response.setName(match.getName());
        response.setBio(match.getBio());
        response.setLocation(match.getLocation());
        response.setGender(match.getGender());
        response.setBodyType(match.getBodyType());
        response.setMessage("Match Found");

        return response;

    }

    @Override
    public ViewMatchesResponse viewMatches(String seekerId) {
        List<Match> matches = matchServicesRepository.findBySeekerId(seekerId);


        ViewMatchesResponse response = new ViewMatchesResponse();

        response.setMatches(matches.stream()
                        .map(match -> {

        ViewMatchResponse viewMatchesResponse = new ViewMatchResponse();

        viewMatchesResponse.setId(match.getId());
        viewMatchesResponse.setName(match.getName());
        viewMatchesResponse.setBio(match.getBio());
        viewMatchesResponse.setLocation(match.getLocation());
        viewMatchesResponse.setGender(match.getGender());
        viewMatchesResponse.setBodyType(match.getBodyType());
                return viewMatchesResponse;
            }).toList());
        response.setMessage("Match Found");
        return response;


    }
}
//matches.stream()          // go through each match one by one
//    .map(match -> {        // for each match, convert it to a ViewMatchResponse
//ViewMatchResponse viewMatchResponse = new ViewMatchResponse();
//        viewMatchResponse.setId(match.getId());
//        viewMatchResponse.setName(match.getName());
//        // etc...
//        return viewMatchResponse;  // return the converted DTO
//    })
//            .toList()             // collect all converted DTOs into a List
//

