package com.cartible.chatappliaction.config;

import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@org.springframework.context.annotation.Configuration
@EnableWebSocketMessageBroker
public class Configuration implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws") // endpoint for clients
                .setAllowedOriginPatterns("*") // allow cross-origin
                .withSockJS(); // fallback option for browsers that don’t support WebSocket
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Enable a simple in-memory broker
        registry.enableSimpleBroker("/topic", "/queue");

        // Application destination prefix
        registry.setApplicationDestinationPrefixes("/app");
    }
}
