package org.example;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.chat.ChatModel;

/**
 * Project: Default (Template) Project
 * Package: org.example
 * File: ${NAME}.java
 *
 * Author: Tony Schoenbachler
 * Created: 3/17/2026 7:30 PM
 * Description: ${DESCRIPTION}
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
public class Main {
    public static void main(String[] args) {
        try {

            String apiKey = System.getenv("ANTHROPIC_API_KEY");
            System.out.println("API Key: " + (apiKey != null ? "FOUND [" + apiKey + "]" : "NULL - NOT SET!"));

            ChatModel model = AnthropicChatModel.builder()
                    .apiKey(apiKey)
                    .modelName("claude-haiku-4-5")
                    .build();

//            String response = model.chat("Why should I learn Java?");
//            System.out.println(response);

            UserMessage usrmsg = UserMessage.from("Why should I learn Java?");
            var answer = model.chat(usrmsg);
            System.out.println(answer.aiMessage().text());

        } catch (Exception e) {
            e.printStackTrace();  // This will show the REAL error
        }
    }
}