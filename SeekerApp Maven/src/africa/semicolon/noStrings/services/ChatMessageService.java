package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.ChatMessage;
import africa.semicolon.noStrings.data.models.Seeker;
import africa.semicolon.noStrings.dtos.request.SendMessageRequest;
import africa.semicolon.noStrings.dtos.response.*;

public interface ChatMessageService {


    SendMessageResponse sendMessage(SendMessageRequest request);

    DeleteMessageResponse deleteMessage(String senderId);

    DeleteMessagesResponse deleteMessages(ChatMessage chatMessageId);

    ViewMessageResponse viewMessage(String senderId);

    ViewMessagesResponse viewMessages(String seekerId);

}