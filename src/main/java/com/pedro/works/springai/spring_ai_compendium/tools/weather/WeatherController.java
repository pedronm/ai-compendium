package com.pedro.works.springai.spring_ai_compendium.tools.weather;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class WeatherController {

  private final WeatherTools weatherTools;
  private final ChatClient chatClient;

  public WeatherController(ChatClient.Builder builder, WeatherTools weatherTools) {
    this.chatClient = builder.build();
    this.weatherTools = weatherTools;
  }

  @GetMapping("/weaher/alerts")
  public String getAlerts(@RequestParam String message) {
    return chatClient.prompt()
      .tools(weatherTools)
      .user(message)
      .call()
      .content();
  }
  
}
