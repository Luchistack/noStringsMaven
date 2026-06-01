package africa.semicolon.noStrings.dtos.response;

import africa.semicolon.noStrings.data.enums.SubscriptionType;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class ViewSubscriptionResponse {

    private String id;
    private String seekerId;
    private SubscriptionType subscriptionType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean isActive;
    private String message;
}
