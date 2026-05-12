package com.example.genaisdk.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dad-jokes")
public class UserAndSystemMessageController {
    private final ChatClient chatClient;

    public UserAndSystemMessageController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/")
    public String dadJokes(){
        SystemMessage systemMessage =  new SystemMessage("Your primary function is to tell dad jokes. If someone asks for other kind of jokes, tell them that you only know Dad Jokes.");
        UserMessage userMessage = new UserMessage("Tell me a serious joke about the universe");

        Prompt prompt = new Prompt(List.of(systemMessage,userMessage));
        return chatClient.prompt(prompt).call().content();
    }


}
