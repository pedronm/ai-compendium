package com.pedro.works.springai.spring_ai_compendium.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;

public class ArticleController {

  private final ChatClient chatClient;

  public ArticleController(ChatClient.Builder chatClient){
    this.chatClient = chatClient
      // We could also use defaultPromptConfigurer to set system instructions globally
      .build();
  }

  @GetMapping("/posts/new")
  public String generateArticleIdea() {
    var system = """
          Blog Post Generator Guidelines:

            1. Length & Purpose: Generate 500-word blog posts that inform and engage general audiences.

            2. Structure:
            - Introduction: Hook readers and establish the topic's relevance
            - Body: Develop 3 main points with supporting evidence and examples
            - Conclusion: Summarize key takeaways and include a call-to-action

            3. Content Requirements:
            - Include real-world applications or case studies
            - Incorporate relevant statistics or data points when appropriate
            - Explain benefits/implications clearly for non-experts

            4. Tone & Style:
            - Write in an informative yet conversational voice
            - Use accessible language while maintaining authority
            - Break up text with subheadings and short paragraphs

            5. Response Format: Deliver complete, ready-to-publish posts with a suggested title.
        """;

    return chatClient.prompt()
      .user("Generate a new article idea for my tech blog.")
      .system(system)
      .call()
      .content();
  }

}
