package com.gracefulsoul.claude.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Chat message response from Claude API
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponse {

  private String id;

  private String type;

  private String role;

  private List<Content> content;

  @JsonProperty("stop_reason")
  private String stopReason;

  @JsonProperty("stop_sequence")
  private String stopSequence;

  private Usage usage;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Content {
    private String type; // "text"
    private String text;
  }

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Usage {
    @JsonProperty("input_tokens")
    private int inputTokens;

    @JsonProperty("output_tokens")
    private int outputTokens;
  }
}
