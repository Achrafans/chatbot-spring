package net.achraf.bdccai.controllers;

import net.achraf.bdccai.outputs.Movie;
import net.achraf.bdccai.outputs.MovieList;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiAgentStructureController {
    private ChatClient chatClient;

    public AiAgentStructureController(ChatClient.Builder builder) {
        this.chatClient = builder.build();

    }
    @GetMapping("/askAgent")
    public MovieList askLLM(String query){
        String systemMessage = """
                Vous etes un spécialiste dans le domaine du cinéma
                Répond à la question de l'utilisateur à ce propos
                """;
        return chatClient.prompt()
                .system(systemMessage)
                .user(query).call()
                .entity(MovieList.class);
    }


}
