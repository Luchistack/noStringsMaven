package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.SubscriptionType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateSubscriptionResponse {
    private String seekerId;
    private SubscriptionType subscriptionType;
    private LocalDateTime endDate;
    private String message;
}
