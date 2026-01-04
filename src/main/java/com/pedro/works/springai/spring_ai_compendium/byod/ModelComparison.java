package com.pedro.works.springai.spring_ai_compendium.byod;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class ModelComparison {

  private final ChatClient chatClient;

  public ModelComparison(ChatClient.Builder builder) {
    this.chatClient = builder.build();
  }

  @GetMapping("/models/stuf-the-prompt")
  public String stuffPrompt(@RequestParam String text) {
    var system = """
        If you're asked about up to date language models and there context window here is some information to help you with your response:

        { "company": "OpenAI",
        { "company": "OpenAI",

        { "company": "Anthropic",
        { "company": "Anthropic",

        { "company": "Google",
        { "company": "Google",
        { "company": "Google",

        { "company": "Meta AI",

        { "company": "xAI",

        { "company": "Mistral AI",

        { "company": "Alibaba Cloud", "model": "Qwen 2.5 72B",

        { "company": "DeepSeek",

        "model": "GPT-40",
        "model": "o1-preview",

        "model": "Claude Opus 4",
        "model": "Claude Sonnet 4",

        "model": "Gemini 2.5 Pro",
        "model": "Gemini 2.0 Pro (Exp.)",
        "model": "Gemini 2.0 Flash",

        "model": "Llama 3.1 405B",

        "model": "Grok 3",

        "model": "Mistral Large 2",

        "model": "DeepSeek R1",

        "context_window_size": 128000 },
        "context_window_size": 128000 },

        "context_window_size": 200000 },
        "context_window_size": 200000 },

        "context_window_size": 1000000 },
        "context_window_size": 2000000 },
        "context_window_size": 1000000 },

        "context_window_size": 128000 },

        "context_window_size": 1000000 }.

        "context_window_size": 128000 },

        "context_window_size": 128000 },

        "context_window_size": 128000 }
      """;
    return this.chatClient.prompt()
      .system(system)
      .user(text)
      .call()
      .content();
  }
  

  @GetMapping("/models")
  public String models() {
      return chatClient.prompt()
        .user("Can you give me an up to date list popular large models and their current context windows?")
        .call()
        .content();
  }
} 
