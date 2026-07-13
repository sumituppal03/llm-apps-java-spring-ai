package com.thomasvitale.ai.spring;

import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import java.util.List;

@RestController
class SemanticSearchController {

    private final VectorStore vectorStore;

    SemanticSearchController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostMapping("/semantic-search")
    List<InstrumentNote> semanticSearch(@Valid @RequestBody SearchQuery request) {
        return vectorStore.similaritySearch(
                        SearchRequest.builder()
                                .query(request.query())
                                .topK(3)
                                .build())
                .stream()
                .map(document -> new InstrumentNote(document.getText()))
                .toList();
    }

}
