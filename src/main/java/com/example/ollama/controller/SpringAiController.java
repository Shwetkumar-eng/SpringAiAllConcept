package com.example.ollama.controller;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ollama.entity.Tut;

@RestController
public class SpringAiController {

	
	private ChatClient ollama;
	//private ChatClient chatClient;
	
	
//this is use for multi chat model and like some ai for reserach and some for ppt and etc 
  	public SpringAiController(OllamaChatModel chatModel) {
 
		this.ollama=ChatClient.builder(chatModel).defaultOptions(OllamaChatOptions.builder()
				.model("gemma3:1b").temperature(0.1).numPredict(200).build()).build();
	}
	
	
	/*
	public SpringAiController(ChatClient.Builder builder) {
		this.chatClient=builder.build();
	}
	@GetMapping("/chat")
	public ResponseEntity<String> chat(@RequestParam("quest") String ques){
		
		var response=chatClient.prompt(ques).call().content();
		return ResponseEntity.ok(response);
	}
	*/
  	String prompt = """
  	        explain top five programing language
  	        """;
	@GetMapping("/chat2")
	public ResponseEntity<String> chat2(@RequestParam("ques") String ques){
		Prompt prompt1=new Prompt(ques);
		var response=ollama.prompt(prompt1).call().content();
		return ResponseEntity.ok(response);
	}
	
	
	
}
