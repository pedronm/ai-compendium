package com.pedro.works.springai.spring_ai_compendium.chat;

import javax.validation.Valid;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController 
public class ChatController{

  private final ChatClient chatClient;

  public ChatController(ChatClient.Builder chatClient){
    this.chatClient = chatClient.build();
  }

  
  //blocking call
  @GetMapping("/chat")
  public String chat(@RequestParam(required = false) @Valid String msg){
    return chatClient.prompt()
      .user(msg)
      .call()
      .content();
  }

  @GetMapping("/stream")
  public Flux<String> stream(){
    return chatClient.prompt()
      .user("Tell me an interesting fact about miami gambling state ")
      .stream()
      .content();
  }
  
} 