package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
// Note: log4j-core is present on classpath (vulnerable version) for demo only.

@RestController
public class HelloController {

  @GetMapping("/")
  public String hello() {
    return "{"ok": true, "service": "java-demo"}";
  }

  // Demo endpoint to show user input flowing to logs (do NOT deploy to prod)
  @GetMapping("/vuln")
  public String vuln(@RequestParam(defaultValue = "demo") String input) {
    org.apache.logging.log4j.LogManager.getLogger(HelloController.class).info("User said: {}", input);
    return "{"ok": true, "note": "vuln endpoint for demo only"}";
  }
}
