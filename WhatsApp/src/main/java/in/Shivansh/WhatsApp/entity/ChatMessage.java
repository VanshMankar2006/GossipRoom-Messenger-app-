package in.Shivansh.WhatsApp.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;

@Entity
@Getter
@Table(name = "chat_messages",
        indexes = {
            @Index(name = "idx_sender_receiver_id",columnList = "sender,receiver,id"),
            @Index(name = "idx_receiver_id",columnList = "receiver,id")
        })

public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 32)
    private String sender;

    @Column(nullable = false,length = 32)
    private  String receiver;

    @Column(nullable = false,length = 4000,updatable = false)
    private String message;

    @Column(nullable = false, updatable = false)
    private Instant messageAt;

    public ChatMessage(String sender, String receiver, String message) {
        this.sender = sender;
        this.receiver = receiver;
        this.message = message;
        this.messageAt = Instant.now();
    }

    protected ChatMessage(){};
}
