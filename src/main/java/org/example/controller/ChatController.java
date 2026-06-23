package org.example.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;
    private final Logger logger= LoggerFactory.getLogger(ChatController.class);

    public ChatController(@Qualifier("dateTimeChatClientConfig") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/tool-call-learn")
    public ResponseEntity<String> chatOpenAiToolCalling(@RequestParam(name = "q")String q){
        logger.info("Query : "+q );
        var res= chatClient
                .prompt()
                .user(q)
                .call()
                .content();

        return ResponseEntity.ok(res);
    }
}
