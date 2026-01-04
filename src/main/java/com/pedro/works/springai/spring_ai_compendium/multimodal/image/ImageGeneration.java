package com.pedro.works.springai.spring_ai_compendium.multimodal.image;

import java.util.Map;

import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ImageGeneration {
  private final OpenAiImageModel imageModel;

  public ImageGeneration(OpenAiImageModel imgModel) {
    this.imageModel = imgModel;
  } 

  @GetMapping("/generate-image")
  public ResponseEntity<Map<String,String>> generateImage(@RequestParam(defaultValue= "A beuatiful motorcycle at the top of a mountain in the sunset") String prompt ){
    ImageOptions options = OpenAiImageOptions.builder()
      .model("dall-e-3")
      .width(1024)
      .height(1024)
      .quality("hd")
      .style("vivid")
      .build();

    ImagePrompt imagePrompt = new ImagePrompt(prompt, options);
    ImageResponse response = imageModel.call(imagePrompt);
    
    String url = response.getResult().getOutput().getUrl();
    return ResponseEntity.ok(Map.of("prompt", prompt, "url", url));
  }
  
}
