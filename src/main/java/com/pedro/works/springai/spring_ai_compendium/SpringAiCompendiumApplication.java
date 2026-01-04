package com.pedro.works.springai.spring_ai_compendium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringAiCompendiumApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiCompendiumApplication.class, args);
	}

	/**
	 * not for now, but there are examples of custom ChatClient beans
	 * @Bean
	 * public ChatClient customChatClient(OpenAiChatModel chatModel){
	 *   return ChatClient.create(chatModel);
	 * }
	 * 
	 * So we can redirect it to OpenAI, Anthropic, or others
	 * 
	 */

}
