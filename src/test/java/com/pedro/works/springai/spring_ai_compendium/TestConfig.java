package com.pedro.works.springai.spring_ai_compendium;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

/**
 * Test configuration to exclude problematic controllers that are missing annotations
 * and require ChatClient.Builder which may not be available in test environment.
 * 
 * Excluded components:
 * - ArticleController: Missing @RestController annotation
 * - AcmeBankController: Missing @RestController annotation (currently commented out)
 * - ChatController: Currently disabled (@RestController commented)
 */
@TestConfiguration
@ComponentScan(
	basePackages = "com.pedro.works.springai.spring_ai_compendium",
	excludeFilters = {
		@ComponentScan.Filter(
			type = FilterType.ASSIGNABLE_TYPE,
			classes = {
				com.pedro.works.springai.spring_ai_compendium.chat.ChatController.class,
				com.pedro.works.springai.spring_ai_compendium.prompt.ArticleController.class,
				com.pedro.works.springai.spring_ai_compendium.prompt.AcmeBankController.class
			}
		)
	}
)
public class TestConfig {
	// Configuration for test environment
}
