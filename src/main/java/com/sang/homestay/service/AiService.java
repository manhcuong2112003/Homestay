package com.sang.homestay.service;

import com.sang.homestay.dto.ChatResponseDTO;

public interface AiService {
    ChatResponseDTO processChat(String prompt, String username, String sessionId);
}
