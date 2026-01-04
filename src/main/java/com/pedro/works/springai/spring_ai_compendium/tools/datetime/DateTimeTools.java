package com.pedro.works.springai.spring_ai_compendium.tools.datetime;

import java.time.LocalDateTime;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;

public class DateTimeTools {
  
  @Tool(description = "Get the current date and time in users timezone.")
  public String getCurrentDateTime(){
    return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
  }
}
