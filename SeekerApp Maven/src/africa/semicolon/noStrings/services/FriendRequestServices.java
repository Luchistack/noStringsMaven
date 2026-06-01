package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.dtos.request.AcceptFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.DeclineFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.DeleteFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.SendFriendRequestRequest;
import africa.semicolon.noStrings.dtos.response.*;

public interface FriendRequestServices {

    SendFriendRequestResponse sendFriendRequest(SendFriendRequestRequest sendFriendRequestRequest);

    SendFriendRequestResponse acceptFriendRequest(AcceptFriendRequestRequest acceptFriendRequestRequest);

    DeclineFriendRequestResponse declineFriendRequest(DeclineFriendRequestRequest declineFriendRequestRequest);

    DeleteFriendRequestResponse deleteFriendRequest(DeleteFriendRequestRequest deleteFriendRequestRequest);

    ViewFriendRequestResponse viewFriendRequest(String friendRequestId);

    ViewFriendRequestsResponse viewFriendsRequests(String seekerId);



}
