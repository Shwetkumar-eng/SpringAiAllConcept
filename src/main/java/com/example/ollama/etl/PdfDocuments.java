package com.example.ollama.etl;

import java.util.List;

import org.apache.pdfbox.multipdf.Splitter;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PdfDocuments {

	@Value("classpath:ShwetNewResume.pdf")
	Resource resource;
	
	@Autowired
	VectorStore vectorStore;
	
	@GetMapping("/pdf")
	public List<Document> pdf(){
		
		var pdfReader=new PagePdfDocumentReader(resource, PdfDocumentReaderConfig.builder()
                .withPageTopMargin(0)
                .withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
                    .withNumberOfTopTextLinesToDelete(0)
                    .build()).build());
	TokenTextSplitter spl=new TokenTextSplitter();
		var trans=spl.transform(pdfReader.read());
		vectorStore.add(trans);
		return trans;
		//return pdfReader.read();
	}
	
	
	
}
