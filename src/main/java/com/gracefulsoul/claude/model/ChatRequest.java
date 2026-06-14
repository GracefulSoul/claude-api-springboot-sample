package com.gracefulsoul.claude.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Chat message request for Claude API
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {

  private String model;

  @JsonProperty("max_tokens")
  private int maxTokens;

  private List<Message> messages;

  private Double temperature;

  private List<String> stop_sequences;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Message {
    private String role; // "user" or "assistant"
    private String content;
  }
}
