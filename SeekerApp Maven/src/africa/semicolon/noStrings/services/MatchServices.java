package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.dtos.response.ViewMatchResponse;
import africa.semicolon.noStrings.dtos.response.ViewMatchesResponse;

public interface MatchServices {

    ViewMatchResponse viewMatch(String seekerId);
    ViewMatchesResponse viewMatches(String seekerId);

}
