package com.example.ollama.Rag;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoreData {

	
	VectorStore store;
	List<String> documents = List.of(
		    "Java is a popular programming language used for backend development.",
		    "Spring Boot helps create production-ready applications quickly.",
		    "RAG combines retrieval of documents with AI generation.",
		    "Ollama allows running large language models locally.",
		    "MySQL is a relational database used to store application data.",
		    "Elasticsearch is used for fast search and analytics.",
		    "REST APIs enable communication between frontend and backend services.",
		    "Microservices architecture breaks applications into small services.",
		    "AWS EC2 is used to deploy and host backend applications.",
		    "Vector databases store embeddings for semantic search in RAG systems."
		);

	
	
	
	


	public StoreData(VectorStore store) {
		super();
		this.store = store;
	}








	@GetMapping("/store")
	public String save() {
		
		List<Document> data=documents.stream().map(Document::new).collect(Collectors.toList());
		store.add(data);
		return "save the data";
	}
	
	
	
}
