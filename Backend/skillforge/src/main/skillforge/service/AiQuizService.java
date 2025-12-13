package com.example.skillforge.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiQuizService {

    private final ChatClient chatClient;

    public String generateQuiz(String topic) {
        return chatClient.prompt()
                .user("Generate 10 MCQs on " + topic)
                .call()
                .content();
    }
}
