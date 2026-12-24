package in.Shivansh.WhatsApp.service;

import in.Shivansh.WhatsApp.dto.Conversation;
import in.Shivansh.WhatsApp.dto.OutGoing;
import in.Shivansh.WhatsApp.dto.Person;
import in.Shivansh.WhatsApp.dto.Registration;
import in.Shivansh.WhatsApp.entity.Account;
import in.Shivansh.WhatsApp.entity.ChatMessage;
import in.Shivansh.WhatsApp.repository.AccountRepository;
import in.Shivansh.WhatsApp.repository.ChatMessageRepository;
import in.Shivansh.WhatsApp.webSockets.LiveUpdates;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@Service
public class ChatService {

    private final AccountRepository accountRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final PasswordEncoder passwordEncoder;
    private final LiveUpdates liveUpdates;

    public ChatService(AccountRepository accountRepository, ChatMessageRepository chatMessageRepository,
                       PasswordEncoder passwordEncoder, LiveUpdates liveUpdates) {
        this.accountRepository = accountRepository;
        this.chatMessageRepository = chatMessageRepository;
        this.passwordEncoder = passwordEncoder;
        this.liveUpdates = liveUpdates;
    }

    public Person register(Registration newRegistration){

        String username = newRegistration.getUsername();
        String phone = newRegistration.getPhone();
        String displayName = newRegistration.getDisplayName();
        String password = newRegistration.getPassword();

        Account account = new Account(username,phone,displayName, passwordEncoder.encode(password));
        accountRepository.saveAndFlush(account);
        return new Person(account.getUsername(), account.getPhone(), account.getDisplayName());

    }

    public Person getPersonByUsername(String username){
        Account account = accountRepository.findById(username)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND ,"User not found"));
        return new Person(account.getUsername(), account.getPhone(), account.getDisplayName());
    }

    public Person getPersonByPhone(String phone){
        Account account = accountRepository.findByPhone(phone)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND ,"User not found"));
        return new Person(account.getUsername(), account.getPhone(), account.getDisplayName());
    }

    public List<Person> searchByUsername(String query, String currentUsername){
        String prefix = query.trim().toLowerCase(Locale.ROOT);
        List<Person> peopleList = new ArrayList<>();

        if(!prefix.matches("[a-z0-9_]{1,24}")){
            return peopleList;
        }

        for (Account account : accountRepository.
                findTop20ByUsernameStartingWithIgnoreCaseAndUsernameNotOrderByUsernameAsc(prefix,currentUsername)){
            peopleList.add(new Person(account.getUsername(), account.getPhone(), account.displayName));
        }

        return peopleList;

    }

    public List<Person> searchByPhone(String query, String currentPhone){
        String prefix = query.trim().toLowerCase(Locale.ROOT);
        List<Person> peopleList = new ArrayList<>();

        if(!prefix.matches("[a-z0-9_]{1,24}")){
            return peopleList;
        }

        for (Account account : accountRepository.
                findTop20ByPhoneStartingWithIgnoreCaseAndPhoneNotOrderByPhoneAsc(prefix,currentPhone)){
            peopleList.add(new Person(account.getUsername(), account.getPhone(), account.displayName));
        }

        return peopleList;

    }

    public List<Conversation> conversations(String currentUserName){
        List<Conversation> conversationsList = new ArrayList<>();

        for(ChatMessage message : chatMessageRepository.conversations(currentUserName)){
            String peer = message.getSender().equals(currentUserName)?message.getReceiver():message.getSender();
            conversationsList.add(new Conversation(getPersonByUsername(peer),message));
        }

        return conversationsList;
    }

    public List<ChatMessage>history(String currentUsername,String peer,long before){

        List<ChatMessage> messages = new ArrayList<>(chatMessageRepository
                .history(currentUsername,peer,before, PageRequest.of(0,50)));
        Collections.reverse(messages);
        return messages;
    }

    public ChatMessage send(OutGoing data,String CurrUsername){
        String receiver = data.getReceiver();
        String body = data.getMessage();

        if(receiver == null || receiver.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Choose a receiver");
        }

        ChatMessage message = chatMessageRepository.saveAndFlush(new ChatMessage(CurrUsername,receiver,body.trim()));
        liveUpdates.publish(message);
        return message;
    }

}
