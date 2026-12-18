package com.training.spring.advanced;

import java.util.concurrent.CompletableFuture;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@EnableAsync
public class SpringBootAdvancedApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootAdvancedApplication.class, args);
    }

    @Bean
    AsyncDemoService asyncDemoService() {
        return new AsyncDemoService();
    }
}

class AsyncDemoService {
    @Async
    public CompletableFuture<String> runBackgroundTask() {
        return CompletableFuture.completedFuture("Async task completed");
    }
}

@RestController
class AdvancedController {
    private final AsyncDemoService asyncDemoService;

    AdvancedController(AsyncDemoService asyncDemoService) {
        this.asyncDemoService = asyncDemoService;
    }

    @GetMapping("/actuator-demo")
    public String actuatorDemo() {
        return "Actuator starter is included in this module";
    }

    @GetMapping("/async-demo")
    public CompletableFuture<String> asyncDemo() {
        return asyncDemoService.runBackgroundTask();
    }
}
