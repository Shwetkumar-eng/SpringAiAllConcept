package com.example.ollama.ChatMemory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatMemoryController {
ChatClient chatClient;

public ChatMemoryController(ChatClient.Builder builder,ChatMemory chatMemory) {
	MessageChatMemoryAdvisor advisor=MessageChatMemoryAdvisor.builder(chatMemory).build();
	this.chatClient = builder.defaultAdvisors(advisor).build();
}

@GetMapping("/memory")
public String chatmemory(@RequestParam("q") String q, @RequestHeader("userId") String userId) {
	
return	chatClient.prompt().advisors(name->name.param(ChatMemory.CONVERSATION_ID, userId)).user(q).call().content();
}

 	
	
	
}
