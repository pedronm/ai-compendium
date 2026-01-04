package com.pedro.works.springai.spring_ai_compendium.tools.actions;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskManagementController {
  
  private final ChatClient chatClient;
  private final TaskManagementTools taskManagementTools;

  public TaskManagementController(ChatClient.Builder chatClientBuilder, TaskManagementTools taskManagementTools) {
    this.chatClient = chatClientBuilder.build();
    this.taskManagementTools = taskManagementTools;
  }

  @GetMapping("/tasks")
  public String createTask(@RequestParam String message) {
    return chatClient.prompt() 
      .tools(taskManagementTools)
      .user(message)
      .call()
      .content();
  }

}
