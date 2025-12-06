package net.achraf.bdccai.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiAgentController {
    private ChatClient chatClient;

    public AiAgentController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    @GetMapping("/chat")
    public String askLLM(String query) {
        return chatClient.prompt()
                .user(query).call()
                .content();
    }
}
