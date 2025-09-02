package com.example.learnenglish.Controller;

import com.example.learnenglish.Service.ChatGPTService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatGPTService chatGPTService;

    public ChatController(ChatGPTService chatGPTService) {
        this.chatGPTService = chatGPTService;
    }

    @GetMapping
    public String chat(@RequestParam String question) {
        return chatGPTService.askQuestion(question);
    }
}
