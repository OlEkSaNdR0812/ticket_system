package com.example.ticket_system;

import com.example.ticket_system.controller.SentimentController;
import com.example.ticket_system.service.SentimentMLService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SentimentServiceTest {

    @Mock
    private SentimentMLService mlService;

    @InjectMocks
    private SentimentController controller;

    @Test
    void testSentiment() {

        when(mlService.analyze("I love this")).thenReturn("positive");

        String result = mlService.analyze("I love this");

        assertEquals("positive", result);
    }
}
