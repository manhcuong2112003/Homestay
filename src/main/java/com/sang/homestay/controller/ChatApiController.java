package com.sang.homestay.controller;

import com.sang.homestay.dto.ChatDTO;
import com.sang.homestay.dto.ChatResponseDTO;
import com.sang.homestay.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatApiController {

    private final AiService aiService;

    @PostMapping
    public ResponseEntity<ChatResponseDTO> handleChat(@RequestBody ChatDTO chatDTO, Authentication authentication) {
        String username = (authentication != null) ? authentication.getName() : "anonymousUser";
        ChatResponseDTO responseDTO = aiService.processChat(chatDTO.getPrompt(), username, chatDTO.getSessionId());
        return ResponseEntity.ok(responseDTO);
    }
}
