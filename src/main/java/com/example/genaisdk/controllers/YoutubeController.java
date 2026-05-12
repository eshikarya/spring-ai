package com.example.genaisdk.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/youtube")
public class YoutubeController {

    private final ChatClient chatClient;

    public YoutubeController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/popular")
    public String getPopularYoutubers(
            @RequestParam(value = "genre",defaultValue = "tech") String genre
    ){
        String message = """
                Provide a list of the top 5 most popular youtubers based on their subscriber counts in {genre} domain. If you are not sure or don't have an answer, simply respond "I don't know".
                Provide concise and to the point response.
                """;

        PromptTemplate promptTemplate = new PromptTemplate(message);
        Prompt prompt = promptTemplate.create(Map.of("genre",genre));

        return chatClient.prompt(prompt).call().content();

    }
}
