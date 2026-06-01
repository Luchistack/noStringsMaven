package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.SubscriptionType;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class SubscribeResponse {

    private String id;
    private String seekerId;
    private SubscriptionType subscriptionType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String message;

}
