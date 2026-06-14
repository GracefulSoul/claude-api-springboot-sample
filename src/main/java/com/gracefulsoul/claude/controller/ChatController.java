package com.gracefulsoul.claude.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.gracefulsoul.claude.model.ChatRequest.Message;
import com.gracefulsoul.claude.service.MessageService;

import reactor.core.publisher.Mono;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for chat operations with Claude API
 */
@Slf4j
@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

  private final MessageService messageService;

  /**
   * Simple message endpoint
   * 
   * POST /api/chat/message
   * Body: { "message": "your message" }
   */
  @PostMapping("/message")
  public Mono<ResponseEntity<Map<String, String>>> sendMessage(
    @RequestParam String message) {
    
    log.info("Received message: {}", message);
    
    return messageService.processMessage(message)
      .map(response -> {
        Map<String, String> result = new HashMap<>();
        result.put("message", message);
        result.put("response", response);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to process message")
      ));
  }

  /**
   * Start a conversation session
   * 
   * POST /api/chat/conversation/start?sessionId=xxx
   */
  @PostMapping("/conversation/start")
  public Mono<ResponseEntity<Map<String, String>>> startConversation(
    @RequestParam String sessionId) {
    
    log.info("Starting conversation: {}", sessionId);
    
    return messageService.startConversation(sessionId)
      .map(msg -> {
        Map<String, String> result = new HashMap<>();
        result.put("message", msg);
        result.put("sessionId", sessionId);
        return ResponseEntity.ok(result);
      });
  }

  /**
   * Send message in conversation
   * 
   * POST /api/chat/conversation/send?sessionId=xxx&message=yyy
   */
  @PostMapping("/conversation/send")
  public Mono<ResponseEntity<Map<String, Object>>> sendConversationMessage(
    @RequestParam String sessionId,
    @RequestParam String message) {
    
    log.info("Conversation [{}]: {}", sessionId, message);
    
    return messageService.sendConversationMessage(sessionId, message)
      .map(response -> {
        Map<String, Object> result = new HashMap<>();
        result.put("sessionId", sessionId);
        result.put("userMessage", message);
        result.put("assistantResponse", response);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to process conversation message")
      ));
  }

  /**
   * Get conversation history
   * 
   * GET /api/chat/conversation/history?sessionId=xxx
   */
  @GetMapping("/conversation/history")
  public Mono<ResponseEntity<List<Message>>> getConversationHistory(
    @RequestParam String sessionId) {
    
    return messageService.getConversationHistory(sessionId)
      .map(ResponseEntity::ok)
      .onErrorReturn(ResponseEntity.status(500).build());
  }

  /**
   * Clear conversation
   * 
   * DELETE /api/chat/conversation?sessionId=xxx
   */
  @DeleteMapping("/conversation")
  public Mono<ResponseEntity<Map<String, String>>> clearConversation(
    @RequestParam String sessionId) {
    
    return messageService.clearConversation(sessionId)
      .map(msg -> ResponseEntity.ok(Map.of("message", msg)));
  }

  /**
   * Health check endpoint
   */
  @GetMapping("/health")
  public ResponseEntity<Map<String, String>> health() {
    return ResponseEntity.ok(Map.of("status", "Claude API integration is running"));
  }
}
