package com.cartible.chatappliaction.model;

import lombok.*;

import java.net.SocketOption;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class ChatMessage {
    private String content;
    private String sender;
    private EVENT type;


}
