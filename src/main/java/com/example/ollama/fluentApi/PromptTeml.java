package com.example.ollama.fluentApi;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PromptTeml {

	ChatClient chatClient;

	public PromptTeml(ChatClient.Builder builder) {
		
		this.chatClient = builder.build();
	}
	
	@GetMapping("/prompt")
	public String prompt() {
		
	var system=SystemPromptTemplate.builder().template("you are as a java expert assistant").build();
	   var systemMessage= system.createMessage();	
	
	
		var teml=PromptTemplate.builder().template("what is {q1}? explain the {coll}").build();
		var userMessage=teml.createMessage(Map.of("q1","java",
				                    "coll","collection"));
		
		Prompt prompt1=new Prompt(systemMessage,userMessage);
		
		return chatClient.prompt(prompt1).call().content();
	}
	
}
