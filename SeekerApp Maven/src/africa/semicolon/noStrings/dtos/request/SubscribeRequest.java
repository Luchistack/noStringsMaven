package africa.semicolon.noStrings.dtos.request;

import africa.semicolon.noStrings.data.enums.SubscriptionType;
import lombok.Data;

@Data
public class SubscribeRequest {


    private String seekerId;
    private SubscriptionType subscriptionType;
}
