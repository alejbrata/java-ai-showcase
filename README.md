# Java AI Showcase: Spring AI + RAG Demo

## 🚀 Sobre este proyecto
Este repositorio es una prueba de concepto (PoC) que demuestra cómo integrar **Inteligencia Artificial Generativa** en una arquitectura empresarial **Java/Spring Boot 3**.

Implementa el patrón **RAG (Retrieval-Augmented Generation)** para permitir que un LLM (OpenAI GPT-4) responda preguntas sobre documentación corporativa privada sin alucinaciones.

## 🛠️ Stack Tecnológico
*   **Java 21** (LTS)
*   **Spring Boot 3.2.3**
*   **Spring AI 0.8.1** (Milestone)
*   **Maven**

## 🧩 Arquitectura RAG Implementada
1.  **Ingesta:** Carga de documentos JSON (`JsonReader`) simulando una base de conocimiento.
2.  **Prompt Engineering:** Uso de `SystemPromptTemplate` para inyección de contexto.
3.  **Inferencia:** Llamada a OpenAI API vía `ChatClient`.

## ⚡ Cómo ejecutar
1.  Clonar el repositorio.
2.  Configurar tu API Key en `src/main/resources/application.properties`:
    ```properties
    spring.ai.openai.api-key=${OPENAI_API_KEY}
    ```
3.  Ejecutar:
    ```bash
    mvn spring-boot:run
    ```
4.  Probar el endpoint:
    ```bash
    curl -X POST http://localhost:8080/api/v1/ai/ask \
         -H "Content-Type: application/json" \
         -d '{"question": "¿Puedo ir en vaqueros el viernes?"}'
    ```

## 👤 Autor
**Alejandro** - Senior Java Engineer & AI Solutions Architect.
*Demostrando que el futuro del Enterprise es Java + AI.*
