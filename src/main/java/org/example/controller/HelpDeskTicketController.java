package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/v1")
public class HelpDeskTicketController {
    private final ChatClient chatClient;

    public HelpDeskTicketController(@Qualifier("helpDeskChatClientConfig") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/help-desk")
    public ResponseEntity<String> chatHelpDesk(@RequestParam(value = "q")String q, @RequestHeader(value = "username")String username){
        var res=chatClient
                .prompt()
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, username))
                .user(q)
                .toolContext(Map.of("username", username))
                .call()
                .content();

        return ResponseEntity.ok(res);
    }
}
