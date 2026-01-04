package com.pedro.works.springai.spring_ai_compendium.rag;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ModelsController {
  
  private ChatClient chatClient;

  public ModelsController(ChatClient.Builder builder, VectorStore vectorStore){
    this.chatClient = builder
      .defaultAdvisors( QuestionAnswerAdvisor.builder(vectorStore).build() )
      .build();
  }

  @GetMapping("/rag/models")
  public Models rag(@RequestParam String message, @RequestParam(defaultValue = "List all available AI models with their company and context window size.") String defaultMessage) {
    return chatClient.prompt()
        .user(message)
        .call()
        .entity(Models.class);
  }
  
}
