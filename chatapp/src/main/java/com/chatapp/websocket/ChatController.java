package com.chatapp.websocket;

import java.time.Instant;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.chatapp.dto.ChatMessage;
import com.chatapp.model.Message;
import com.chatapp.repository.MessageRepository;

@Controller
public class ChatController {

    private final MessageRepository messageRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(MessageRepository messageRepository,
                          SimpMessagingTemplate messagingTemplate) {
        this.messageRepository = messageRepository;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessage chatMessage) {

        Message message = Message.builder()
                .conversationId(chatMessage.getConversationId())
                .senderId(chatMessage.getSenderId())
                .content(chatMessage.getContent())
                .createdAt(Instant.now())
                .build();

        messageRepository.save(message);

        // Send to specific conversation topic
        messagingTemplate.convertAndSend(
                "/topic/conversation/" + chatMessage.getConversationId(),
                chatMessage
        );
    }
}