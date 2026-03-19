package com.atguigu.study.saa01helloworl;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {
    private final ChatClient chatClient;
    public ChatController(ChatClient chatClient) { this.chatClient = chatClient; }
    @GetMapping("/ai") public String get(@RequestParam("question") String question) { return chatClient.prompt(question).call().content(); }
    @PostMapping("/ai") public String post(@RequestBody Map<String, String> body) { return chatClient.prompt(body.get("question")).call().content(); }
}