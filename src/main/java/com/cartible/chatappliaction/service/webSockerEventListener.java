package com.cartible.chatappliaction.service;

import com.cartible.chatappliaction.model.ChatMessage;
import com.cartible.chatappliaction.model.EVENT;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class webSockerEventListener {

    private final SimpMessageSendingOperations simpMessageSender;

    @EventListener
    public void SessionDisconnectEvent(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        String username = (String) headerAccessor.getSessionAttributes().get("username");
        if (username != null) {
            log.info("User Disconnected : {}", username);
        } else{
            return;
        }
        var chatMessage = ChatMessage.builder()
                .type(EVENT.LEFT)
                .sender(username)
                .build();

        simpMessageSender.convertAndSend("/topic/public", chatMessage);
    }
}
