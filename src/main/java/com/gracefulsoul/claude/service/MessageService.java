package com.gracefulsoul.claude.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.gracefulsoul.claude.client.ClaudeApiClient;
import com.gracefulsoul.claude.model.ChatRequest;
import com.gracefulsoul.claude.model.ChatResponse;

import reactor.core.publisher.Mono;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Service for handling message operations with Claude API
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageService {

	private final ClaudeApiClient claudeApiClient;
	private final ConcurrentHashMap<String, List<ChatRequest.Message>> conversationHistory = new ConcurrentHashMap<>();

	/**
	 * Send a simple message and get response
	 * 
	 * @param message The user's message
	 * @return Claude's response text
	 */
	public Mono<String> processMessage(String message) {
		return claudeApiClient.sendMessage(message).map(response -> extractResponseText(response))
				.doOnError(error -> log.error("Error processing message", error));
	}

	/**
	 * Start a new conversation session
	 * 
	 * @param sessionId Unique conversation session ID
	 * @return Success message
	 */
	public Mono<String> startConversation(String sessionId) {
		log.info("Starting new conversation session: {}", sessionId);
		conversationHistory.putIfAbsent(sessionId, new ArrayList<>());
		return Mono.just("Conversation session started: " + sessionId);
	}

	/**
	 * Send a message in an existing conversation
	 * 
	 * @param sessionId   Conversation session ID
	 * @param userMessage The user's message
	 * @return Claude's response text
	 */
	public Mono<String> sendConversationMessage(String sessionId, String userMessage) {
		List<ChatRequest.Message> history = conversationHistory.computeIfAbsent(sessionId, _ -> new ArrayList<>());

		// Add user message to history
		history.add(ChatRequest.Message.builder().role("user").content(userMessage).build());

		return claudeApiClient.sendConversation(history).map(response -> {
			String assistantResponse = extractResponseText(response);

			// Add assistant response to history
			history.add(ChatRequest.Message.builder().role("assistant").content(assistantResponse).build());

			return assistantResponse;
		}).doOnError(error -> log.error("Error in conversation message", error));
	}

	/**
	 * Get conversation history
	 * 
	 * @param sessionId Conversation session ID
	 * @return List of messages in the conversation
	 */
	public Mono<List<ChatRequest.Message>> getConversationHistory(String sessionId) {
		return Mono.just(conversationHistory.getOrDefault(sessionId, new ArrayList<>()));
	}

	/**
	 * Clear conversation history
	 * 
	 * @param sessionId Conversation session ID
	 * @return Success message
	 */
	public Mono<String> clearConversation(String sessionId) {
		log.info("Clearing conversation session: {}", sessionId);
		conversationHistory.remove(sessionId);
		return Mono.just("Conversation cleared: " + sessionId);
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
