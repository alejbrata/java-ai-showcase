package com.alexbrta.ai.controller;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.JsonReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/ai")
public class AiController {

    private final ChatClient chatClient;

    // Simulamos una base de conocimiento cargando un recurso estático
    @Value("classpath:knowledge/company_policy.json")
    Resource policyResource;

    @Autowired
    public AiController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/ask")
    public Map<String, String> askWithContext(@RequestBody Map<String, String> payload) {
        String question = payload.get("question");

        // 1. Retrieval (Simulado): Leemos el JSON de políticas
        // En producción, esto sería una búsqueda vectorial en Pinecone/Milvus
        JsonReader jsonReader = new JsonReader(policyResource, "content");
        List<Document> documents = jsonReader.get();
        String context = documents.stream().map(Document::getContent).collect(Collectors.joining("\n"));

        // 2. Augmentation: Inyectamos el contexto en el prompt
        String systemText = """
                Actúa como un asistente corporativo experto.
                Usa SOLO la siguiente información de contexto para responder.
                Si no está en el contexto, di "No tengo información sobre eso".
                
                CONTEXTO:
                {context}
                """;
        
        SystemPromptTemplate systemPrompt = new SystemPromptTemplate(systemText);
        Prompt prompt = systemPrompt.create(Map.of("context", context));
        
        // Añadimos la pregunta del usuario
        prompt.getInstructions().add(new UserMessage(question));

        // 3. Generation: Llamada al LLM
        String response = chatClient.call(prompt).getResult().getOutput().getContent();

        return Map.of("answer", response);
    }
}
