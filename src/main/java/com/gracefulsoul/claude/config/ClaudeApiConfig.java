package com.gracefulsoul.claude.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration properties for Claude API
 */
@Configuration
@ConfigurationProperties(prefix = "claude.api")
@Getter
@Setter
public class ClaudeApiConfig {

  private String key;
  private String baseUrl = "https://api.anthropic.com";
  private String version = "2024-06-01";
  private String model = "claude-3-5-sonnet-20241022";
  private int maxTokens = 1024;
  private double temperature = 0.7;
}
