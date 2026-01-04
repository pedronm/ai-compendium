package com.pedro.works.springai.spring_ai_compendium.tools.datetime;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DateTimeController {
  
  private final ChatClient chat;
  
  public DateTimeController(ChatClient.Builder chat) {
      this.chat = chat.build();
  }

  @GetMapping("/tools")
  public String tools() {
      return chat.prompt()
        .user("What is tomorrow's date?")
        .tools(new DateTimeTools())
        .call()
        .content();
  }
  
}
