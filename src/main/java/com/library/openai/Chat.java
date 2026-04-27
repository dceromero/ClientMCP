package com.library.openai;

import java.util.Scanner;

import com.library.openai.services.ChatClient;
import com.library.openai.services.container.ChatContainer;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
class Chat {

	public static void run() {
		ChatClient chatClient = new ChatContainer().service(options -> {
			options.setBaseUrl("");
			options.setEndpoint("");
			options.setModel("");
			options.setAuthenticationHeaderValue("");
		});
		chatClient.addSystem("eres un asistente amigable y servicial");
		System.out.println("Como puedo ayudarte");
		try (Scanner scanner = new Scanner(System.in)) {

			while (true) {
				System.out.print(">>> ");
				String userPromp = scanner.nextLine();
				if (userPromp.isEmpty() || userPromp.isBlank()) {
					System.out.println("Ingresa un mensaje.");
				} else {
					if (userPromp.equalsIgnoreCase("exit")) {
						System.out.println("Saliendo del chat. ¡Hasta luego!");
						break;
					} else {
						String response = chatClient.chat(userPromp);
						System.out.println("<<< " + response);
						System.out.println("-----------------------------");
						System.out.println("Si desea puede seguir preguntando o para salir digite exit");
					}
				}

			}
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}

	}
}
