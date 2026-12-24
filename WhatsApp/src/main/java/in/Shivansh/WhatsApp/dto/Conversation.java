package in.Shivansh.WhatsApp.dto;

import in.Shivansh.WhatsApp.entity.ChatMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Conversation {
    private Person person;
    private ChatMessage lastMessage;
}
