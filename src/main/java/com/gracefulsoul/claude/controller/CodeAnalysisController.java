package com.gracefulsoul.claude.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.gracefulsoul.claude.service.CodeAnalysisService;

import reactor.core.publisher.Mono;
import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for code analysis operations
 */
@Slf4j
@RestController
@RequestMapping("/api/code")
@RequiredArgsConstructor
public class CodeAnalysisController {

  private final CodeAnalysisService codeAnalysisService;

  /**
   * Analyze code
   * 
   * POST /api/code/analyze
   * Body: { "code": "source code" }
   */
  @PostMapping("/analyze")
  public Mono<ResponseEntity<Map<String, String>>> analyzeCode(
    @RequestBody Map<String, String> request) {
    
    String code = request.get("code");
    log.info("Analyzing code of length: {}", code.length());
    
    return codeAnalysisService.analyzeCode(code)
      .map(analysis -> {
        Map<String, String> result = new HashMap<>();
        result.put("analysis", analysis);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to analyze code")
      ));
  }

  /**
   * Generate documentation
   * 
   * POST /api/code/generate-docs
   */
  @PostMapping("/generate-docs")
  public Mono<ResponseEntity<Map<String, String>>> generateDocumentation(
    @RequestBody Map<String, String> request) {
    
    String code = request.get("code");
    log.info("Generating documentation for code");
    
    return codeAnalysisService.generateDocumentation(code)
      .map(docs -> {
        Map<String, String> result = new HashMap<>();
        result.put("documentation", docs);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to generate documentation")
      ));
  }

  /**
   * Generate tests
   * 
   * POST /api/code/generate-tests
   */
  @PostMapping("/generate-tests")
  public Mono<ResponseEntity<Map<String, String>>> generateTests(
    @RequestBody Map<String, String> request) {
    
    String code = request.get("code");
    String language = request.getOrDefault("language", "java");
    log.info("Generating tests for code in {}", language);
    
    return codeAnalysisService.generateTests(code, language)
      .map(tests -> {
        Map<String, String> result = new HashMap<>();
        result.put("tests", tests);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to generate tests")
      ));
  }

  /**
   * Refactor code
   * 
   * POST /api/code/refactor
   */
  @PostMapping("/refactor")
  public Mono<ResponseEntity<Map<String, String>>> refactorCode(
    @RequestBody Map<String, String> request) {
    
    String code = request.get("code");
    log.info("Refactoring code");
    
    return codeAnalysisService.refactorCode(code)
      .map(refactored -> {
        Map<String, String> result = new HashMap<>();
        result.put("refactoredCode", refactored);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to refactor code")
      ));
  }

  /**
   * Explain code
   * 
   * POST /api/code/explain
   */
  @PostMapping("/explain")
  public Mono<ResponseEntity<Map<String, String>>> explainCode(
    @RequestBody Map<String, String> request) {
    
    String code = request.get("code");
    log.info("Explaining code");
    
    return codeAnalysisService.explainCode(code)
      .map(explanation -> {
        Map<String, String> result = new HashMap<>();
        result.put("explanation", explanation);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to explain code")
      ));
  }

  /**
   * Generate code from description
   * 
   * POST /api/code/generate
   */
  @PostMapping("/generate")
  public Mono<ResponseEntity<Map<String, String>>> generateCode(
    @RequestBody Map<String, String> request) {
    
    String description = request.get("description");
    String language = request.getOrDefault("language", "java");
    log.info("Generating code in {}", language);
    
    return codeAnalysisService.generateCode(description, language)
      .map(code -> {
        Map<String, String> result = new HashMap<>();
        result.put("code", code);
        return ResponseEntity.ok(result);
      })
      .onErrorReturn(ResponseEntity.status(500).body(
        Map.of("error", "Failed to generate code")
      ));
  }
}
