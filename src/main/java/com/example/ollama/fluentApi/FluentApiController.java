package com.example.ollama.fluentApi;

import java.lang.module.ModuleDescriptor.Builder;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
public class FluentApiController {
private ChatClient chatClient;

public FluentApiController(ChatClient.Builder builder) {
	this.chatClient = builder.build();
}
 
@GetMapping("/fluent")

//Flux<String >it use with stream
public Flux<String> fluent() {
	
return	chatClient.prompt().system("you are as a java expert")
		.user(a->a.text("what is {cons}").param("cons", "Lambda Expression")).stream().content();
	//we can use the stream place of call for the data chunks no wait on the screen
	
}


	
}
