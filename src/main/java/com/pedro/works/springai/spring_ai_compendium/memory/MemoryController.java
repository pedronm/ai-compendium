package com.pedro.works.springai.spring_ai_compendium.memory;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class MemoryController {
  
  private ChatClient chatClient;
  
  public MemoryController(ChatClient.Builder builder, ChatMemory chatMemory ) {
    this.chatClient = builder
      .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
      .build();
  } 

  @GetMapping("/memory")
  public String memory(@RequestParam String msg) {
      return this.chatClient.prompt()
        .user(msg)
        .call()
        .content();
  }
  
}
