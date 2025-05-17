package com.example.service;

import com.example.entity.Message;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.*;


@Service
public class MessageService {


    private final MessageRepository messageRepository;
    private final AccountRepository accountRepository;
    
    @Autowired
    public MessageService(MessageRepository messageRepository, AccountRepository accountRepository) {
        this.messageRepository = messageRepository;
        this.accountRepository = accountRepository;
    }
    

    //CREATE MESSAGE
    public Message createMessage(Message message) {
        if (message.getMessageText() == null || message.getMessageText().trim().isEmpty()) return null;
        if (message.getMessageText().length() >= 255) return null;
        if (!accountRepository.existsById(message.getPostedBy())) return null;
    
        return messageRepository.save(message);
    }
    

    //GET ALL MESSAGES
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }


    //GET ONE MESSAGE BY MESSAGEID
    public Optional<Message> getMessageById(int messageId) {
        return messageRepository.findById(messageId);
    }


    //DELETE MESSAGE BY MESSAGEID
    public int deleteMessage(int messageId) {
        if (messageRepository.existsById(messageId)) {
            messageRepository.deleteById(messageId);
            return 1;
        }
        return 0;
    }


    //UPDATE MESSAGE BY MESSAGEID
    public int updateMessage(int messageId, String newText) {
        Optional<Message> existing = messageRepository.findById(messageId);
        if (existing.isPresent() && newText != null && !newText.trim().isEmpty() && newText.length() < 255) {
            Message message = existing.get();
            message.setMessageText(newText);
            messageRepository.save(message);
            return 1;
        }
        return 0;
    }


    //GET ALL MESSAGES BY ACCOUNTID
    public List<Message> getMessagesByAccountId(int accountId) {
        return messageRepository.findByPostedBy(accountId);
    }

}
