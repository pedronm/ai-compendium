package com.pedro.works.springai.spring_ai_compendium.output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class VacationPlan {
  
  private final ChatClient chatClient;

  public VacationPlan(ChatClient.Builder builder) {
    this.chatClient = builder.build();
  }

  @GetMapping("/vacation-plan/unstructured")
  public String getVacaionPlan(){
    return chatClient.prompt()
      .system("""
          You are a travel assistant that helps users plan their vacations.
          Provide a detailed vacation plan including destination, activities, accommodation, and dining options.
          The plan should be unstructured text.
        """)
      .user("I want to plan a vacation to Italy for 10 days in September.")
      .call()
      .content();
  }

  @GetMapping("/vacation/structured")
  public Itinerary structured() {
      return chatClient.prompt()
          .user("I want to plan a trip to Hawaii. Give me a list of things to do.")
          .call()
          .entity(Itinerary.class);
  }
  
}
