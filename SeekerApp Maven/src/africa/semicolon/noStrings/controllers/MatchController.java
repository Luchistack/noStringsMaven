package africa.semicolon.noStrings.controllers;

import africa.semicolon.noStrings.dtos.response.ViewMatchResponse;
import africa.semicolon.noStrings.dtos.response.ViewMatchesResponse;
import africa.semicolon.noStrings.services.MatchServices;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/match")
public class MatchController {

    private final MatchServices matchServices;

    public MatchController(MatchServices matchServices) {
        this.matchServices = matchServices;
    }

    @GetMapping("/view-match/{seekerId}")
    public ViewMatchResponse viewMatch(@PathVariable String seekerId){
       return matchServices.viewMatch(seekerId);
    }

    @GetMapping("/view-matches/{seekerId}")
    public ViewMatchesResponse viewMatches(@PathVariable String seekerId){
        return matchServices.viewMatches(seekerId);
    }



}
