package africa.semicolon.noStrings.data.models;

import africa.semicolon.noStrings.data.enums.SubscriptionType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@Data
public class Subscription {

    @Id
    private String id;
    private String seekerId;
    private SubscriptionType subscriptionType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean isActive;

}
