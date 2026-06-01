package africa.semicolon.noStrings.controllers;


import africa.semicolon.noStrings.dtos.request.SendMessageRequest;

import africa.semicolon.noStrings.dtos.response.DeleteMessageResponse;
import africa.semicolon.noStrings.dtos.response.SendMessageResponse;
import africa.semicolon.noStrings.dtos.response.ViewMessageResponse;
import africa.semicolon.noStrings.dtos.response.ViewMessagesResponse;
import africa.semicolon.noStrings.services.ChatMessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
public class ChatMessageController {

    private final ChatMessageService chatMessageService;

    public ChatMessageController(ChatMessageService chatMessageService) {
        this.chatMessageService = chatMessageService;
    }
    @PostMapping("/Send")
    public SendMessageResponse sendMessage(@RequestBody SendMessageRequest request){
        return chatMessageService.sendMessage(request);
    }
    @PostMapping("/View-messages")
    public ViewMessageResponse viewMessage(@RequestBody String senderId){
        return chatMessageService.viewMessage(senderId);
    }
    @PostMapping("/View-message")
    public ViewMessagesResponse viewMessages(@RequestBody String seekerId){
        return chatMessageService.viewMessages(seekerId);
    }
    @PostMapping("/delete")
    public DeleteMessageResponse deleteMessage(@RequestBody String senderId){
        return chatMessageService.deleteMessage(senderId);
    }
}


