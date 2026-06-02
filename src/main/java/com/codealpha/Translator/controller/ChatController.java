package com.codealpha.Translator.controller;

import com.codealpha.Translator.service.TranslationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin("*")
public class ChatController {

    @Autowired
    private TranslationService translationService;

    @PostMapping("/chat")
    public String chat(@RequestBody Map<String, String> body) {

        String message =
                body.get("message").toLowerCase();

        String language =
                body.get("language");

        String answer;

        if(message.contains("java")){

            answer =
                    "Java is a powerful object-oriented programming language.";

        }
        else if(message.contains("spring")){

            answer =
                    "Spring Boot is used for backend development.";

        }
        else if(message.contains("jvm")){

            answer =
                    "JVM stands for Java Virtual Machine.";

        }
        else if(message.contains("jdk")){

            answer =
                    "JDK is Java Development Kit.";

        }
        else if(message.contains("oops")){

            answer =
                    "OOPS means Object Oriented Programming System.";

        }
        else if(message.contains("array")){

            answer =
                    "Array is a collection of elements stored in contiguous memory.";

        }
        else if(message.contains("hello")
                || message.contains("hi")){

            answer =
                    "Hello 👋 How can I help you?";
        }
        else if(message.contains("bye")){

            answer =
                    "Goodbye 👋 Have a great day!";
        }
        else{

            answer =
                    "Sorry, I don't know that yet.";
        }

        // Dynamic Translation
        answer =
                translationService.translate(
                        answer,
                        language
                );

        return answer;
    }
}