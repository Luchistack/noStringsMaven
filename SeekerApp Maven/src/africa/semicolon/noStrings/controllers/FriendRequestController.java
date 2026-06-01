package africa.semicolon.noStrings.controllers;


import africa.semicolon.noStrings.dtos.request.AcceptFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.DeclineFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.DeleteFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.SendFriendRequestRequest;
import africa.semicolon.noStrings.dtos.response.*;
import africa.semicolon.noStrings.services.FriendRequestServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/FriendRequest")
public class FriendRequestController {

    private final FriendRequestServices friendRequestServices;


    public FriendRequestController(FriendRequestServices friendRequestServices) {
        this.friendRequestServices = friendRequestServices;
    }

    @PostMapping("/Send")
    public SendFriendRequestResponse sendFriendRequest(@RequestBody SendFriendRequestRequest request){
        return friendRequestServices.sendFriendRequest(request);
    }
    @PostMapping("/accept")
    public SendFriendRequestResponse acceptFriendRequest(@RequestBody AcceptFriendRequestRequest request){
        return friendRequestServices.acceptFriendRequest(request);
    }

    @PostMapping("/decline")
    public DeclineFriendRequestResponse declineFriendRequest(@RequestBody DeclineFriendRequestRequest request){
        return friendRequestServices.declineFriendRequest(request);
    }

    @PostMapping("/delete")
    public DeleteFriendRequestResponse deleteFriendRequest(@RequestBody DeleteFriendRequestRequest request){
        return friendRequestServices.deleteFriendRequest(request);
    }

    @GetMapping("/{friendRequestId}")
    public ViewFriendRequestResponse viewFriendRequest(@PathVariable String friendRequestId){
        return friendRequestServices.viewFriendRequest(friendRequestId);

    }

    @GetMapping("/seeker/{seekerId}")
    public ViewFriendRequestsResponse viewFriendRequests(@PathVariable String seekerId){
        return friendRequestServices.viewFriendsRequests(seekerId);
    }

}
