package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.repository.FriendRequestRepository;
import africa.semicolon.noStrings.data.enums.FriendRequestStatus;
import africa.semicolon.noStrings.data.models.FriendRequest;
import africa.semicolon.noStrings.dtos.request.AcceptFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.DeclineFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.DeleteFriendRequestRequest;
import africa.semicolon.noStrings.dtos.request.SendFriendRequestRequest;
import africa.semicolon.noStrings.dtos.response.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FriendRequestServicesImpl implements FriendRequestServices{

    private final FriendRequestRepository friendRequestRepository;

    public FriendRequestServicesImpl(FriendRequestRepository friendRequestRepository) {
        this.friendRequestRepository = friendRequestRepository;
    }


    @Override
    public SendFriendRequestResponse sendFriendRequest(SendFriendRequestRequest sendFriendRequestRequest) {
        FriendRequest friendRequest = new FriendRequest();

        friendRequest.setId(UUID.randomUUID().toString());
        friendRequest.setSenderId(sendFriendRequestRequest.getSenderId());
        friendRequest.setReceiverId(sendFriendRequestRequest.getReceiverId());
        friendRequest.setFriendRequestStatus(FriendRequestStatus.PENDING);

        friendRequestRepository.save(friendRequest);

        SendFriendRequestResponse response =
                new SendFriendRequestResponse();

        response.setMessage("Friend request sent successfully");

        return response;
    }


    @Override
    public SendFriendRequestResponse acceptFriendRequest(AcceptFriendRequestRequest acceptFriendRequestRequest) {
        FriendRequest friendRequest =
                friendRequestRepository.findById(
                                acceptFriendRequestRequest.getFriendRequestId())
                        .orElseThrow(() ->
                                new RuntimeException("Request not found"));

        friendRequest.setFriendRequestStatus(FriendRequestStatus.ACCEPTED);

        friendRequestRepository.save(friendRequest);

        SendFriendRequestResponse response =
                new SendFriendRequestResponse();

        response.setMessage("Friend request accepted");

        return response;
    }

    @Override
    public DeclineFriendRequestResponse declineFriendRequest(DeclineFriendRequestRequest declineFriendRequestRequest) {

        FriendRequest friendRequest =
                friendRequestRepository.findById(
                                declineFriendRequestRequest.getFriendRequestId())
                        .orElseThrow(() ->
                                new RuntimeException("Request not found"));

        friendRequest.setFriendRequestStatus(FriendRequestStatus.DECLINED);

        friendRequestRepository.save(friendRequest);

        DeclineFriendRequestResponse response =
                new DeclineFriendRequestResponse();

        response.setMessage("Friend request declined");

        return response;
    }

    @Override
    public DeleteFriendRequestResponse deleteFriendRequest(DeleteFriendRequestRequest deleteFriendRequestRequest) {

        friendRequestRepository.deleteById(
                deleteFriendRequestRequest.getFriendRequestId());

        DeleteFriendRequestResponse response =
                new DeleteFriendRequestResponse();

        response.setMessage("Friend request deleted");

        return response;
    }

    @Override
    public ViewFriendRequestResponse viewFriendRequest(String friendRequestId) {

        FriendRequest friendRequest =
                friendRequestRepository.findById(friendRequestId)
                        .orElseThrow(() ->
                                new RuntimeException("Request not found"));

        ViewFriendRequestResponse response =
                new ViewFriendRequestResponse();

        response.setSenderId(friendRequest.getId());
        response.setSenderId(friendRequest.getSenderId());
        response.setReceiverId(friendRequest.getReceiverId());
        response.setFriendRequestStatus(friendRequest.getFriendRequestStatus());

        return response;
    }

    @Override
    public ViewFriendRequestsResponse viewFriendsRequests(String seekerId) {

        ViewFriendRequestsResponse response =
                new ViewFriendRequestsResponse();

        response.setMessage("All friend requests fetched");

        return response;

    }
}
