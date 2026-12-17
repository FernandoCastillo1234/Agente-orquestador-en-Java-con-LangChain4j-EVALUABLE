# Agente orquestador en Java con LangChain4j

Proyecto Maven (Java 27) con Hibernate 7 y LangChain4j.

## Requisitos
- MySQL en `localhost:3307`, base de datos `ad` (se crea si no existe). Variables de entorno `USER` y `PASSWORD`.
- Ollama en `localhost:11434` con el modelo `llama3.2`, o Groq con la variable de entorno `APIKEY`.

## Ejecución
- Ejercicio 1: `org.example.Main` muestra todos los alumnos con sus notas y una búsqueda por nombre.
- Ejercicios 2 y 3: `org.example.ChatApp` abre el chat por consola; termina al escribir `salir`.

Para cambiar de Ollama a Groq basta con cambiar en `ChatApp` la línea
`new ModelProviderOllama().getChatModel()` por `new ModelProviderGroq().getChatModel()`.

## Ejemplos
- "dame los datos de Ana" → busca a Ana
- "muéstrame todos" → lista todos los alumnos
- "¿quién ganó el mundial?" → aviso de que solo se atienden consultas sobre alumnos
