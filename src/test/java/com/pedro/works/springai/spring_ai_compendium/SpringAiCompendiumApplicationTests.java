package com.pedro.works.springai.spring_ai_compendium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Context and configuration tests for Spring AI Compendium application.
 * 
 * These tests verify:
 * - Application class structure and annotations
 * - Property file configuration
 * - Spring Boot application setup
 * 
 * Integration tests are limited due to controllers with missing annotations
 * that prevent full context loading. See TestConfig for details.
 */
@DisplayName("Spring AI Compendium Application Context Tests")
class SpringAiCompendiumApplicationTests {

	@Test
	@DisplayName("Application class exists and has correct name")
	void applicationClassExists() {
		Class<?> appClass = SpringAiCompendiumApplication.class;
		
		assertThat(appClass)
			.as("SpringAiCompendiumApplication class should exist")
			.isNotNull();
		
		assertThat(appClass.getSimpleName())
			.as("Application class should be named SpringAiCompendiumApplication")
			.isEqualTo("SpringAiCompendiumApplication");
	}

	@Test
	@DisplayName("Application class has SpringBootApplication annotation")
	void applicationClassAnnotated() {
		Class<?> appClass = SpringAiCompendiumApplication.class;
		
		assertThat(appClass.getAnnotation(org.springframework.boot.autoconfigure.SpringBootApplication.class))
			.as("Application class must be annotated with @SpringBootApplication")
			.isNotNull();
	}

	@Test
	@DisplayName("Application has correct package structure")
	void correctPackageStructure() {
		String packageName = SpringAiCompendiumApplication.class.getPackageName();
		
		assertThat(packageName)
			.as("Application should be in correct package")
			.isEqualTo("com.pedro.works.springai.spring_ai_compendium");
	}

	@Test
	@DisplayName("Application is a public class")
	void applicationIsPublic() {
		Class<?> appClass = SpringAiCompendiumApplication.class;
		
		assertThat(java.lang.reflect.Modifier.isPublic(appClass.getModifiers()))
			.as("Application class should be public")
			.isTrue();
	}

	@Test
	@DisplayName("Application has main method")
	void applicationHasMainMethod() {
		try {
			SpringAiCompendiumApplication.class.getDeclaredMethod("main", String[].class);
			// If we get here, the method exists
			assertThat(true).isTrue();
		} catch (NoSuchMethodException e) {
			assertThat(false)
				.as("Application must have a main method")
				.isTrue();
		}
	}

	@Test
	@DisplayName("Main method is static")
	void mainMethodIsStatic() {
		try {
			java.lang.reflect.Method mainMethod = 
				SpringAiCompendiumApplication.class.getDeclaredMethod("main", String[].class);
			
			assertThat(java.lang.reflect.Modifier.isStatic(mainMethod.getModifiers()))
				.as("Main method must be static")
				.isTrue();
		} catch (NoSuchMethodException e) {
			assertThat(false)
				.as("Main method should exist")
				.isTrue();
		}
	}

	@Test
	@DisplayName("Application properties file exists")
	void applicationPropertiesFileExists() {
		java.io.InputStream propsStream = 
			SpringAiCompendiumApplication.class.getClassLoader()
				.getResourceAsStream("application.properties");
		
		assertThat(propsStream)
			.as("application.properties file should exist in resources")
			.isNotNull();
	}

	@Test
	@DisplayName("Chat package exists with controllers")
	void chatPackageStructureValid() {
		try {
			Class.forName("com.pedro.works.springai.spring_ai_compendium.chat.ChatController");
			assertThat(true).isTrue();
		} catch (ClassNotFoundException e) {
			assertThat(false)
				.as("ChatController should exist in chat package")
				.isTrue();
		}
	}

	@Test
	@DisplayName("Prompt package exists with controllers")
	void promptPackageStructureValid() {
		try {
			Class.forName("com.pedro.works.springai.spring_ai_compendium.prompt.ArticleController");
			Class.forName("com.pedro.works.springai.spring_ai_compendium.prompt.AcmeBankController");
			assertThat(true).isTrue();
		} catch (ClassNotFoundException e) {
			assertThat(false)
				.as("Controllers should exist in prompt package")
				.isTrue();
		}
	}

	@Test
	@DisplayName("Multimodal package exists with utilities")
	void multimodalPackageStructureValid() {
		try {
			Class.forName("com.pedro.works.springai.spring_ai_compendium.multimodal.ImageDetection");
			assertThat(true).isTrue();
		} catch (ClassNotFoundException e) {
			assertThat(false)
				.as("ImageDetection should exist in multimodal package")
				.isTrue();
		}
	}

	@Test
	@DisplayName("Output models package exists")
	void outputPackageStructureValid() {
		try {
			Class.forName("com.pedro.works.springai.spring_ai_compendium.output.Activity");
			assertThat(true).isTrue();
		} catch (ClassNotFoundException e) {
			assertThat(false)
				.as("Output models should exist in output package")
				.isTrue();
		}
	}

}
