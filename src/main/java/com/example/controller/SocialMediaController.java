package com.example.controller;

import com.example.entity.Account;
import com.example.service.AccountService;

import com.example.entity.Message;
import com.example.service.MessageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*; //imports Optional, List and Map


/**
 * TODO: You will need to write your own endpoints and handlers for your controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */

@RestController
@RequestMapping("/")
public class SocialMediaController {

    private final AccountService accountService;
    private final MessageService messageService;

    @Autowired
    public SocialMediaController(AccountService accountService, MessageService messageService) {
        this.accountService = accountService;
        this.messageService = messageService;
    }
    

    //POST  - REGISTER A  NEW USER
    @PostMapping("/register")
    public ResponseEntity<Account> register(@RequestBody Account account) {
        Account result = accountService.registerAccount(account);

        if (result == null) {
            return ResponseEntity.badRequest().build(); // 400
        }

        if (result.getAccountId() == null) {
            return ResponseEntity.status(409).build(); // 409 conflict
        }

        return ResponseEntity.ok(result); // 200 OK
    }


    //POST  - LOGIN 
    @PostMapping("/login")
    public ResponseEntity<Account> login(@RequestBody Account loginAttempt) {
        Optional<Account> account = accountService.login(loginAttempt);
        return account.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.status(401).build()); // 401
    }


    // POST - CREATE A MESSAGE
    @PostMapping("/messages")
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        Message result = messageService.createMessage(message);
        return result == null
            ? ResponseEntity.status(400).build()        //400 Bad Request
            : ResponseEntity.ok(result);                        //200 OK
    }


    //GET - GET ALL MESSAGES
    @GetMapping("/messages")
    public List<Message> getAllMessages(){
        return messageService.getAllMessages();
    }


    //GET - GET ONE MESSAGE BY  MESSAGE ID
    @GetMapping("/messages/{messageId}")
    public ResponseEntity<Message> getMessageById(@PathVariable int messageId){
        return messageService.getMessageById (messageId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.ok().build());
    }
    

    //DELETE -DELETE MESSAGE BY   MESSAGE ID
    @DeleteMapping("/messages/{messageId}")
    public ResponseEntity<Integer> deleteMessage(@PathVariable int messageId) {
        int rows = messageService.deleteMessage(messageId);
        return rows == 1 ? ResponseEntity.ok(1) : ResponseEntity.ok().build(); // always 200
    }


    //PATCH  -  UPDATE A MESSAGE BY   MESSAGE ID
    @PatchMapping("/messages/{messageId}")
    public ResponseEntity<Integer> updateMessage(@PathVariable int messageId, @RequestBody Map<String, String> body) {
        String newText = body.get("messageText");
        int rows = messageService.updateMessage(messageId, newText);
        return rows == 1 ? ResponseEntity.ok(1) : ResponseEntity.status(400).build(); // 200 or 400
    }


    //GET - GET ALL MESSAGES BY  USER ID
    @GetMapping("/accounts/{accountId}/messages")
    public List<Message> getMessagesByUser(@PathVariable int accountId) {
        return messageService.getMessagesByAccountId(accountId);
    }
}
