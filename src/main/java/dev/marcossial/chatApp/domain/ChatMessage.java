package dev.marcossial.chatApp.domain;

import java.time.Instant;

public record ChatMessage(
    MessageType type,
    String content,
    String sender,
    Instant timestamp) {

        public enum MessageType {
            CHAT,
            JOIN,
            LEAVE
        }

    public static ChatMessage chat(String sender, String content) {
        return new ChatMessage(MessageType.CHAT, content, sender, Instant.now());
    }
    
}
