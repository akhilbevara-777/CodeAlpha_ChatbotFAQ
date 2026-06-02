package com.codealpha.Translator.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class FAQService {

    public Map<String, String> getFAQs() {

        Map<String, String> faqs = new HashMap<>();

        faqs.put("What is Java?",
                "Java is a programming language.");

        faqs.put("What is JVM?",
                "JVM stands for Java Virtual Machine.");

        faqs.put("What is JDK?",
                "JDK is Java Development Kit.");

        faqs.put("What is JRE?",
                "JRE provides environment to run Java programs.");

        faqs.put("What is OOP?",
                "OOP means Object Oriented Programming.");

        faqs.put("What is inheritance?",
                "Inheritance allows one class to acquire properties of another class.");

        faqs.put("What is polymorphism?",
                "Polymorphism allows methods to perform different tasks.");

        faqs.put("What is encapsulation?",
                "Encapsulation means binding data and methods together.");

        faqs.put("What is abstraction?",
                "Abstraction hides implementation details.");

        faqs.put("What is Spring Boot?",
                "Spring Boot is framework for building Java applications.");

        return faqs;
    }
}