package org.example;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.chat.ChatModel;

import java.util.Scanner;

/**
 * Project: GenerativeAISamples
 * Package: org.example
 * File: SimpleChatBot.java
 *
 * Author: Tony Schoenbachler
 * Created: 3/18/2026 1:06 PM
 * Description: A chatbot application (or just “chatbot”) needs to have an ongoing conversation with the user. One
 * requirement (among several) is that the chatbot must repeatedly obtain strings from a user. The chatbot takes the
 * user's input, sends it to the LLM, displays the response from the LLM, and repeats this process until the user is
 * satisfied with the responses.
 *
 * Here are the basic steps:
 *      Create an instance of ChatLanguageModel that will connect to the LLM service.
 *      Display a prompt string Get the user input.
 *      Make sure the user entered a non-empty string.
 *      Send the user input to the LLM.
 *      Get the response from the LLM.
 *      Display the response.
 *      Return to the first step...
 *
 * Copyright 2026 Codemadrai
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
public class SimpleChatBot {


    static void main() {

        Scanner userInput;
        String cmdLine;

        // Get the API_KEY
        String apiKey = System.getenv("ANTHROPIC_API_KEY");
        System.out.println("API Key: " + (apiKey != null ? "FOUND [" + apiKey + "]" : "NULL - APIKEY NOT SET"));

        // create the model using the builder pattern
        ChatModel model = AnthropicChatModel.builder()
                .apiKey(apiKey)
                .modelName("claude-haiku-4-5")
                .build();

        // Sit in a loop until ??? - CTRL-C
        // NOTE: There is no context in this example so the
        //  second question you ask is independent of the first
        //  question posed to the LLM...
        // Question 1: Name the top 10 features of Java
        // Question 2: Why is it useful? -> yeilds this -> don't have
        //      context about what "it" refers to, since this is the start
        //      of our conversation. Could you let me know what you're
        //      asking about?
        while (true) {

            // Prompt the user for a question
            System.out.print("ChatBot>");
            userInput = new Scanner(System.in);
            cmdLine = userInput.nextLine();

            // If no data continue prompting...
            if (cmdLine.isBlank()) {
                continue;
            }

            // Create a UserMessage
            UserMessage usrmsg = UserMessage.from(cmdLine);
            var answer = model.chat(usrmsg);
            System.out.println(answer.aiMessage().text());

        } /* while true */

    }

} /* SimpleChatBot */
