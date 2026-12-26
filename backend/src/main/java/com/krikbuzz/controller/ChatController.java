package com.krikbuzz.controller;

import com.krikbuzz.entity.ChatMessage;
import com.krikbuzz.repository.ChatMessageRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatMessageRepository chatRepository;

    public ChatController(ChatMessageRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    @GetMapping
    public List<ChatMessage> getMessages() {
        return chatRepository.findAll();
    }

    @PostMapping
    public ChatMessage sendMessage(@RequestBody ChatMessage message) {
        return chatRepository.save(message);
    }
}