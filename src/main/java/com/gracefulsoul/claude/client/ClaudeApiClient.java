package com.gracefulsoul.claude.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.gracefulsoul.claude.config.ClaudeApiConfig;
import com.gracefulsoul.claude.model.ChatRequest;
import com.gracefulsoul.claude.model.ChatResponse;

import reactor.core.publisher.Mono;
import java.util.Arrays;

/**
 * Claude API Client for communicating with Anthropic's Claude API
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ClaudeApiClient {

  private final WebClient webClient;
  private final ClaudeApiConfig config;

  /**
   * Send a message to Claude API and get a response
   * 
   * @param userMessage The user's message
   * @return ChatResponse containing Claude's response
   */
  public Mono<ChatResponse> sendMessage(String userMessage) {
    return sendMessage(userMessage, null);
  }

  /**
   * Send a message to Claude API with system prompt
   * 
   * @param userMessage The user's message
   * @param systemContext Optional system context/instructions
   * @return ChatResponse containing Claude's response
   */
  public Mono<ChatResponse> sendMessage(String userMessage, String systemContext) {
    log.debug("Sending message to Claude API: {}", userMessage);

    ChatRequest request = ChatRequest.builder()
      .model(config.getModel())
      .maxTokens(config.getMaxTokens())
      .temperature(config.getTemperature())
      .messages(Arrays.asList(
        ChatRequest.Message.builder()
          .role("user")
          .content(userMessage)
          .build()
      ))
      .build();

    return webClient.post()
      .uri("/v1/messages")
      .bodyValue(request)
      .retrieve()
      .bodyToMono(ChatResponse.class)
      .doOnSuccess(_ -> log.debug("Received response from Claude API"))
      .doOnError(error -> log.error("Error communicating with Claude API", error));
  }

  /**
   * Send a multi-turn conversation to Claude API
   * 
   * @param conversationHistory List of messages in the conversation
   * @return ChatResponse containing Claude's response
   */
  public Mono<ChatResponse> sendConversation(java.util.List<ChatRequest.Message> conversationHistory) {
    log.debug("Sending conversation with {} messages to Claude API", conversationHistory.size());

    ChatRequest request = ChatRequest.builder()
      .model(config.getModel())
      .maxTokens(config.getMaxTokens())
      .temperature(config.getTemperature())
      .messages(conversationHistory)
      .build();

    return webClient.post()
      .uri("/v1/messages")
      .bodyValue(request)
      .retrieve()
      .bodyToMono(ChatResponse.class)
      .doOnError(error -> log.error("Error in conversation", error));
  }

  /**
   * Send a message with specific parameters
   * 
   * @param userMessage The user's message
   * @param temperature Temperature for response randomness (0.0-1.0)
   * @param maxTokens Maximum tokens in response
   * @return ChatResponse containing Claude's response
   */
  public Mono<ChatResponse> sendMessage(String userMessage, double temperature, int maxTokens) {
    log.debug("Sending message with custom parameters: temp={}, maxTokens={}", temperature, maxTokens);

    ChatRequest request = ChatRequest.builder()
      .model(config.getModel())
      .maxTokens(maxTokens)
      .temperature(temperature)
      .messages(Arrays.asList(
        ChatRequest.Message.builder()
          .role("user")
          .content(userMessage)
          .build()
      ))
      .build();

    return webClient.post()
      .uri("/v1/messages")
      .bodyValue(request)
      .retrieve()
      .bodyToMono(ChatResponse.class);
  }
}
