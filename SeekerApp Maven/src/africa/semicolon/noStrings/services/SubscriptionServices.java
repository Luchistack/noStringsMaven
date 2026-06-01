package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.dtos.request.SubscribeRequest;
import africa.semicolon.noStrings.dtos.request.UpdateSubscriptionRequest;
import africa.semicolon.noStrings.dtos.response.CancelSubscriptionResponse;
import africa.semicolon.noStrings.dtos.response.SubscribeResponse;
import africa.semicolon.noStrings.dtos.response.UpdateSubscriptionResponse;
import africa.semicolon.noStrings.dtos.response.ViewSubscriptionResponse;

public interface SubscriptionServices {

    SubscribeResponse subscribe(SubscribeRequest request);
    UpdateSubscriptionResponse update(UpdateSubscriptionRequest request);
    CancelSubscriptionResponse cancel(String seekerId);
    ViewSubscriptionResponse viewSubscription(String seekerId);



}
