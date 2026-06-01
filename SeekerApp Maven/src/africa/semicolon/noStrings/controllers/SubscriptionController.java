package africa.semicolon.noStrings.controllers;

import africa.semicolon.noStrings.dtos.request.SubscribeRequest;
import africa.semicolon.noStrings.dtos.request.UpdateSubscriptionRequest;
import africa.semicolon.noStrings.dtos.response.*;
import africa.semicolon.noStrings.services.SubscriptionServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscription")
public class SubscriptionController {

    private final SubscriptionServices subscriptionServices;

    public SubscriptionController(SubscriptionServices subscriptionServices) {
        this.subscriptionServices = subscriptionServices;
    }


    @PostMapping("/subscribe")
    public SubscribeResponse subscribe(@RequestBody SubscribeRequest request){
        return subscriptionServices.subscribe(request);
    }

    @PutMapping("/update")
    public UpdateSubscriptionResponse update(@RequestBody UpdateSubscriptionRequest request){
        return subscriptionServices.update(request);
    }

    @DeleteMapping("/cancel/{seekerId}")
    public CancelSubscriptionResponse cancel(@PathVariable String seekerId){
        return subscriptionServices.cancel(seekerId);
    }

    @GetMapping("/view/{seekerId}")
    public ViewSubscriptionResponse viewSubscription(@PathVariable String seekerId){
        return  subscriptionServices.viewSubscription(seekerId);
    }
}
