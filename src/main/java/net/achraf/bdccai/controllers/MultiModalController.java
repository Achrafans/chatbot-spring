package net.achraf.bdccai.controllers;

import net.achraf.bdccai.outputs.CinModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultiModalController {
    private ChatClient chatClient;
    @Value("classpath:/images/cin.png")
    private Resource image;

    public MultiModalController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    @GetMapping("/describe")
    public CinModel describeImage(){
        return chatClient.prompt()
                .system("donne une description de l'image fournie")
                .user(u->
                        u.text("Décrire cette image")
                                .media(MediaType.IMAGE_PNG, image)
                        )
                .call()
                .entity(CinModel.class);

    }

}
