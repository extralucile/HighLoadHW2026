package com.highload.restservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class GreetingController {

  @GetMapping("/api/v1/hello")
  public String greeting() {
    log.info("Hello controller executed");
    log.info("Adding more code");
    log.info("More logs");
    return "Hello, user!";
  }
}
