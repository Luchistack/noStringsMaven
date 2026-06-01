package africa.semicolon.noStrings.dtos.response;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ViewMatchesResponse {

    private List<ViewMatchResponse> matches;
    private String message;
}
