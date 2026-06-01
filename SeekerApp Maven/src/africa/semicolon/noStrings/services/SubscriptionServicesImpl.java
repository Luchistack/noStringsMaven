package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.Subscription;
import africa.semicolon.noStrings.data.repository.SubscriptionRepository;
import africa.semicolon.noStrings.dtos.request.SubscribeRequest;
import africa.semicolon.noStrings.dtos.request.UpdateSubscriptionRequest;
import africa.semicolon.noStrings.dtos.response.CancelSubscriptionResponse;
import africa.semicolon.noStrings.dtos.response.SubscribeResponse;
import africa.semicolon.noStrings.dtos.response.UpdateSubscriptionResponse;
import africa.semicolon.noStrings.dtos.response.ViewSubscriptionResponse;
import africa.semicolon.noStrings.services.SubscriptionServices;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;


@Service
public class SubscriptionServicesImpl implements SubscriptionServices {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionServicesImpl(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }


    @Override
    public SubscribeResponse subscribe(SubscribeRequest request) {
        Subscription subscription = new Subscription();

        subscription.setSeekerId(request.getSeekerId());
        subscription.setSubscriptionType(request.getSubscriptionType());
        subscription.setStartDate(LocalDateTime.now());
        switch(request.getSubscriptionType()) {
            case FREE -> subscription.setEndDate(LocalDateTime.now().plusDays(7));
            case BASIC -> subscription.setEndDate(LocalDateTime.now().plusMonths(1));
            case PREMIUM -> subscription.setEndDate(LocalDateTime.now().plusMonths(3));
        }
        subscription.setActive(true);
        subscriptionRepository.save(subscription);


        SubscribeResponse response = new SubscribeResponse();
        response.setId(subscription.getId());
        response.setSeekerId(subscription.getSeekerId());
        response.setSubscriptionType(subscription.getSubscriptionType());
        response.setStartDate(subscription.getStartDate());
        response.setEndDate(subscription.getEndDate());
        response.setMessage("Subscribed successfully");

        return response;

    }

    @Override
    public UpdateSubscriptionResponse update(UpdateSubscriptionRequest request) {
        Subscription subscription = subscriptionRepository.findBySeekerId(request.getSeekerId());
        if(subscription == null) throw new RuntimeException("Subscription not found");

        subscription.setSubscriptionType(request.getSubscriptionType());
        switch(request.getSubscriptionType()) {
            case FREE -> subscription.setEndDate(LocalDateTime.now().plusDays(7));
            case BASIC -> subscription.setEndDate(LocalDateTime.now().plusMonths(1));
            case PREMIUM -> subscription.setEndDate(LocalDateTime.now().plusMonths(3));
        }
        subscriptionRepository.save(subscription);

        UpdateSubscriptionResponse response = new UpdateSubscriptionResponse();

        response.setSeekerId(subscription.getSeekerId());
        response.setSubscriptionType(subscription.getSubscriptionType());
        response.setEndDate(subscription.getEndDate());
        response.setMessage("Subscription updated successfully");

        return response;
    }


    @Override
    public CancelSubscriptionResponse cancel(String seekerId) {
        Subscription subscription = subscriptionRepository.findBySeekerId(seekerId);
        if(subscription == null) throw new RuntimeException("Subscription not found");
        subscription.setActive(false);
        subscriptionRepository.save(subscription);

        CancelSubscriptionResponse response = new CancelSubscriptionResponse();
        response.setMessage("Subscription cancelled successful");
        return response;
    }

    @Override
    public ViewSubscriptionResponse viewSubscription(String seekerId) {
        Subscription subscription = subscriptionRepository.findBySeekerId(seekerId);
        if(subscription == null) throw new RuntimeException("Subscription not found");

        ViewSubscriptionResponse response = new ViewSubscriptionResponse();
        response.setId(subscription.getId());
        response.setSeekerId(subscription.getSeekerId());
        response.setSubscriptionType(subscription.getSubscriptionType());
        response.setStartDate(subscription.getStartDate());
        response.setEndDate(subscription.getEndDate());
        response.setActive(subscription.isActive());
        response.setMessage("Subscription retrieved successfully");
        return response;

    }
}