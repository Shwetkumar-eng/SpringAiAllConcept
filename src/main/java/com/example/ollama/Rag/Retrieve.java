package com.example.ollama.Rag;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
public class Retrieve {

	private ChatClient chatClient;
	private VectorStore store;
	public Retrieve(ChatClient.Builder builder, VectorStore store) {
		super();
		this.chatClient = builder.build();
		this.store = store;
	}
	
	@GetMapping("/ret")
	public Flux<String> getAll(@RequestParam("query") String query) {
	    SearchRequest searchRequest = SearchRequest.builder()
	            .topK(3)
	            .similarityThreshold(0.0)
	            .query(query)
	            .build();

	    List<Document> doc = store.similaritySearch(searchRequest);
	    List<String> context = doc.stream().map(Document::getText).toList();

	    if (context.isEmpty()) {
	        return Flux.just("I don't know");
	    }

	    String conquery = String.join("\n---\n", context);

	    return chatClient.prompt()
	        .system(a -> a.text("""
	           answer only this {document}Use ONLY the information below to answer:

            {document}

            If the answer is not in the text, reply:
            I don't know
	        """).param("document", conquery)).user(u->u.text("{query}").param("query", query))
	        .stream()
	        .content();
	}

	@GetMapping("/ret-debug")
	public List<String> debug(@RequestParam("query") String query) {
	    SearchRequest req = SearchRequest.builder()
	            .topK(3)
	            .similarityThreshold(0.0)  // 🔥 keep consistent
	            .query(query)
	            .build();

	    return store.similaritySearch(req)
	            .stream()
	            .map(Document::getText)
	            .toList();
	}

}
