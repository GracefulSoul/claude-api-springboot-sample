package com.gracefulsoul.claude.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.gracefulsoul.claude.client.ClaudeApiClient;
import com.gracefulsoul.claude.model.ChatResponse;

import reactor.core.publisher.Mono;

/**
 * Service for code analysis using Claude API
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CodeAnalysisService {

	private final ClaudeApiClient claudeApiClient;

	/**
	 * Analyze code for potential issues
	 * 
	 * @param code Source code to analyze
	 * @return Analysis result
	 */
	public Mono<String> analyzeCode(String code) {
		String prompt = String.format("""
			Please analyze the following code and provide:
			1. Potential bugs or issues
			2. Performance concerns
			3. Best practices recommendations
			4. Security vulnerabilities if any

			Code:
			```
			%s
			```
			""", code);

		return claudeApiClient.sendMessage(prompt).map(this::extractResponseText);
	}

	/**
	 * Generate code documentation
	 * 
	 * @param code Source code to document
	 * @return Generated documentation
	 */
	public Mono<String> generateDocumentation(String code) {
		String prompt = String.format("""
			Generate comprehensive JavaDoc documentation for the following code:

			```java
			%s
			```

			Include descriptions for all classes and methods.
			""", code);

		return claudeApiClient.sendMessage(prompt).map(this::extractResponseText);
	}

	/**
	 * Generate unit tests for code
	 * 
	 * @param code     Source code to test
	 * @param language Programming language (default: java)
	 * @return Generated test code
	 */
	public Mono<String> generateTests(String code, String language) {
		String lang = language == null || language.isEmpty() ? "java" : language;
		String prompt = String.format("""
			Generate comprehensive unit tests for the following %s code using JUnit 5:

			```%s
			%s
			```

			Create tests that cover:
			1. Happy path scenarios
			2. Edge cases
			3. Error conditions
			4. Boundary conditions
			""", lang, lang, code);

		return claudeApiClient.sendMessage(prompt).map(this::extractResponseText);
	}

	/**
	 * Refactor code for better quality
	 * 
	 * @param code Source code to refactor
	 * @return Refactored code
	 */
	public Mono<String> refactorCode(String code) {
		String prompt = String.format("""
			Please refactor the following code to improve:
			1. Readability
			2. Maintainability
			3. Performance
			4. Following Java best practices and design patterns

			Provide the refactored code with explanations.

			```java
			%s
			```
			""", code);

		return claudeApiClient.sendMessage(prompt, 0.5, 2048).map(this::extractResponseText);
	}

	/**
	 * Explain code functionality
	 * 
	 * @param code Source code to explain
	 * @return Explanation of code
	 */
	public Mono<String> explainCode(String code) {
		String prompt = String.format("""
			Please provide a clear and detailed explanation of what the following code does:

			```java
			%s
			```

			Explain the logic, purpose, and any complex parts.
			""", code);

		return claudeApiClient.sendMessage(prompt).map(this::extractResponseText);
	}

	/**
	 * Generate code from description
	 * 
	 * @param description Description of what the code should do
	 * @param language    Programming language (default: java)
	 * @return Generated code
	 */
	public Mono<String> generateCode(String description, String language) {
		String lang = language == null || language.isEmpty() ? "java" : language;
		String prompt = String.format("""
			Generate production-ready %s code for the following requirement:

			%s

			Follow best practices, include error handling, and add comments.
			""", lang, description);

		return claudeApiClient.sendMessage(prompt, 0.3, 2048).map(this::extractResponseText);
	}

	/**
	 * Extract text response from Claude API response
	 * 
	 * @param response Claude API response
	 * @return Response text
	 */
	private String extractResponseText(ChatResponse response) {
		if (response.getContent() != null && !response.getContent().isEmpty()) {
			return response.getContent().get(0).getText();
		}
		return "No response content";
	}

}
