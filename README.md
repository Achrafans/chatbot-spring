## 📌 Description

chatbot-spring est une application **Spring Boot** qui démontre l’intégration de **Spring AI** avec des modèles de langage (LLM) tels que **OpenAI** (et potentiellement **Ollama**) pour réaliser différentes fonctionnalités d’intelligence artificielle :

* Chat conversationnel
* Agent spécialisé avec réponse structurée
* Génération d’images
* Traitement multimodal (texte + image)
* Streaming des réponses IA

Le projet est conçu comme un **projet pédagogique / démonstrateur**, mettant en avant les capacités modernes de Spring AI.

---

## 🧰 Technologies utilisées

* **Java 21**
* **Spring Boot 3.5.8**
* **Spring AI 1.1.1**
* **OpenAI API** (GPT & DALL·E)
* **H2 Database**
* **Spring Web / REST**
* **SpringDoc OpenAPI (Swagger UI)**
* **Maven**

---

## 🏗️ Architecture du projet

Le projet est structuré autour de plusieurs **controllers REST**, chacun illustrant un cas d’usage spécifique de Spring AI.

```
src/main/java/net/achraf/bdccai
│
├── controllers
│   ├── AiAgentController.java
│   ├── AiAgentStructureController.java
│   ├── ImageGenerationController.java
│   ├── MultiModalController.java
│   └── StreamingController.java
│
├── outputs
│   ├── Movie.java
│   ├── MovieList.java
│   └── CinModel.java
```

---

## 🤖 Controllers & Fonctionnalités

### 1️⃣ AiAgentController – Chat conversationnel avec mémoire

**Endpoint :** `GET /chat`

* Interaction simple avec un LLM
* Utilisation de **ChatMemory** pour conserver le contexte
* Ajout d’exemples (few-shot prompting)
* Réponse forcée en **MAJUSCULES** via message système

📌 Exemple :

```
/chat?query=bonjour
```

---

### 2️⃣ AiAgentStructureController – Réponse structurée

**Endpoint :** `GET /askAgent`

* Agent spécialisé dans le domaine du **cinéma**
* Conversion automatique de la réponse IA vers un **objet Java (MovieList)**
* Illustration du **Structured Output** avec Spring AI

📌 Exemple :

```
/askAgent?query=Donne-moi 3 films de science-fiction
```

---

### 3️⃣ ImageGenerationController – Génération d’images

**Endpoint :** `GET /generateImage`

* Génération d’images à partir d’un prompt texte
* Utilisation de **DALL·E 3** via OpenAI
* Retourne l’URL de l’image générée

📌 Exemple :

```
/generateImage?prompt=Un robot futuriste dans une ville cyberpunk
```

---

### 4️⃣ MultiModalController – IA multimodale (texte + image)

#### 🔹 Description d’une image locale

**Endpoint :** `GET /describe`

* Analyse d’une image fournie depuis les resources
* Retour d’une description structurée (`CinModel`)

#### 🔹 Question sur une image uploadée

**Endpoint :** `POST /askImage`

* Upload d’une image manuscrite
* Question en langage naturel
* Réponse basée sur le contenu visuel

📌 Exemple :

```
POST /askImage
form-data:
- file: image.png
- question: Que contient cette image ?
```

---

### 5️⃣ StreamingController – Streaming des réponses IA

#### 🔹 Mode streaming

**Endpoint :** `GET /stream`

* Réponse retournée **progressivement** (Flux)
* Idéal pour interfaces temps réel

#### 🔹 Mode classique

**Endpoint :** `GET /nostream`

* Réponse complète en une seule fois

---

## 🔑 Configuration

### Clé OpenAI

Ajouter la clé API dans `application.properties` ou via une variable d’environnement :

```properties
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
```

📌 Pour utiliser **Ollama**, il suffit de :

* Décommenter la dépendance `spring-ai-starter-model-ollama`
* Configurer le modèle local

---

## 📖 Documentation API

L’interface Swagger est disponible à l’adresse :

```
http://localhost:8899/swagger-ui.html
```

---

## 🚀 Lancement du projet

```bash
mvn clean install
mvn spring-boot:run
```

---

## 🎯 Objectifs pédagogiques

* Comprendre **Spring AI**
* Manipuler des **LLM** en Java
* Implémenter des agents IA
* Gérer des réponses structurées
* Explorer le **multimodal** et le **streaming**

---

## 👨‍💻 Auteur

**Achraf Ansari**

Projet réalisé dans un cadre académique / expérimental autour de l’IA avec Spring Boot.
