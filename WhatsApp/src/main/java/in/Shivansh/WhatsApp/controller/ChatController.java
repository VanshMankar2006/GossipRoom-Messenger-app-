package in.Shivansh.WhatsApp.controller;

import in.Shivansh.WhatsApp.dto.Conversation;
import in.Shivansh.WhatsApp.dto.OutGoing;
import in.Shivansh.WhatsApp.dto.Person;
import in.Shivansh.WhatsApp.dto.Registration;
import in.Shivansh.WhatsApp.entity.ChatMessage;
import in.Shivansh.WhatsApp.service.ChatService;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/csrf")
    public Map<String,String> csrf(CsrfToken token){
        return Map.of("token",token.getToken(),"header",token.getHeaderName());
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Person register(@RequestBody Registration register){
        return chatService.register(register);
    }

    @GetMapping("/me")
    public Person csrf(Principal principal){
        return chatService.getPersonByUsername(principal.getName());
    }

    @GetMapping("/users")
    public List<Person> searchByUsername(@RequestParam String q,Principal principal){
        return chatService.searchByUsername(q,principal.getName());
    }

    @GetMapping("/conversations")
    public List<Conversation> conservation(Principal principal){
        return chatService.conversations(principal.getName());
    }

    @GetMapping("/message/{peer}")
    public List<ChatMessage>history(Principal principal,@PathVariable String peer,@RequestParam long before){
        return chatService.history(principal.getName(),peer,before);
    }

    @PostMapping("/messages")
    public ChatMessage send(@RequestBody OutGoing data, Principal principal)
    {
        return chatService.send(data,principal.getName());
    }



}
