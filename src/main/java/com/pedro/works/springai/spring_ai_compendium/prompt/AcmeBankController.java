package com.pedro.works.springai.spring_ai_compendium.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


// @Controller - Temporarily disabled while fixing Spring AI configuration
public class AcmeBankController {
  
  private final ChatClient chatClient;

  public AcmeBankController(ChatClient.Builder chatClient){
    this.chatClient = chatClient
      // We could also use defaultPromptConfigurer to set system instructions globally  
    .build();
  }

  @GetMapping("chat")
  public String chat(@RequestParam String message) {
    var systemInstructions = """
          You are a helpful banking assistant for Acme Bank.
          YOU can ONLY discuss:
          - Account balances and Transactions
          - Branch locations and hours
          - General banking services

          IF asked about anything else, respond: "I can only help with banking-related questions.".
        """;

    return chatClient.prompt()
      .user(message)
      .system(systemInstructions)
      .call()
      .content();
  }
  
  
}
