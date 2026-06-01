package africa.semicolon.noStrings.services;

import africa.semicolon.noStrings.data.models.ChatMessage;
import africa.semicolon.noStrings.data.repository.ChatMessageRepository;
import africa.semicolon.noStrings.dtos.request.SendMessageRequest;
import africa.semicolon.noStrings.dtos.response.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ChatMessageServiceImpl implements ChatMessageService{

   private final ChatMessageRepository chatMessageRepository;

    public ChatMessageServiceImpl(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @Override
    public SendMessageResponse sendMessage(SendMessageRequest request) {
        ChatMessage chatMessage =
                new ChatMessage();

        chatMessage.setId(
                UUID.randomUUID().toString());

        chatMessage.setSenderId(
                request.getSenderId());

        chatMessage.setReceiverId(
                request.getReceiverId());

        chatMessage.setMessage(
                request.getMessage());

        chatMessage.setSentAt(
                LocalDateTime.now());

        chatMessageRepository.save(chatMessage);

        SendMessageResponse response =
                new SendMessageResponse();

        response.setMessage(
                "Message sent successfully");

        response.setChatMessageId(
                chatMessage.getId());

        return response;


    }

    @Override
    public DeleteMessageResponse deleteMessage(String senderId) {
        return null;
    }

    @Override
    public DeleteMessagesResponse deleteMessages(ChatMessage chatMessageId) {
        return null;
    }

    @Override
    public ViewMessageResponse viewMessage(String senderId) {
        return null;
    }

    @Override
    public ViewMessagesResponse viewMessages(String seekerId) {
        return null;
    }
}
