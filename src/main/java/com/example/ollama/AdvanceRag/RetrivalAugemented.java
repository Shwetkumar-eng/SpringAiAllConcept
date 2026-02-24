package com.example.ollama.AdvanceRag;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
public class RetrivalAugemented {

	ChatClient chatClient;
    
    VectorStore vectorStore;
	public RetrivalAugemented(ChatClient.Builder builder, VectorStore vectorStore) {
		super();
		this.chatClient = builder.build();
		this.vectorStore = vectorStore;
	 }
	
	@GetMapping("/rag")
	public Flux<String > rag(@RequestParam("query") String query){
	
	var add	=	RetrievalAugmentationAdvisor.builder().queryTransformers(RewriteQueryTransformer.builder().chatClientBuilder(chatClient.mutate().clone()).build(),TranslationQueryTransformer.builder().chatClientBuilder(chatClient.mutate().clone()).targetLanguage("hindi").build())
				.documentRetriever(VectorStoreDocumentRetriever.builder().vectorStore(vectorStore).topK(3).similarityThreshold(0.4).build()).build();
			
		
		
	return	chatClient.prompt().advisors(add).user(u->u.text("{query}").param("query", query)).stream().content();
		
	}
	
	
}
