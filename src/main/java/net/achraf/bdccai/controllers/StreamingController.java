package net.achraf.bdccai.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class StreamingController {
    private ChatClient chatClient;

    public StreamingController(ChatClient.Builder builder) {
        this.chatClient = builder.build();

    }
    @GetMapping("/stream")
    public Flux<String> stream(String query) {
        return chatClient.prompt()
                .system("")
                .user(query)
                .stream()
                .content();
    }

    @GetMapping("/nostream")
    public String nostream(String query) {
        return chatClient.prompt()
                .system("")
                .user(query)
                .call()
                .content();
    }

}
