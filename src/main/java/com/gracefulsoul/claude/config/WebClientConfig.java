package com.gracefulsoul.claude.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * WebClient configuration for Claude API HTTP requests
 */
@Configuration
public class WebClientConfig {

  @Bean
  public WebClient webClient(ClaudeApiConfig config) {
    return WebClient.builder()
      .baseUrl(config.getBaseUrl())
      .defaultHeader("anthropic-version", config.getVersion())
      .defaultHeader("x-api-key", config.getKey())
      .defaultHeader("content-type", "application/json")
      .build();
  }
}
