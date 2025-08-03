import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🤖 AI Chatbot: Hello! I'm ChatBot. Type 'exit' to end the chat.");
        
        while (true) {
            System.out.print("👤 You: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.equals("exit")) {
                System.out.println("🤖 ChatBot: Goodbye! Have a great day!");
                break;
            }

            // Rule-based NLP-like responses
            if (input.contains("hello") || input.contains("hi")) {
                System.out.println("🤖 ChatBot: Hello! How can I help you today?");
            } else if (input.contains("how are you")) {
                System.out.println("🤖 ChatBot: I'm just a bunch of code, but I'm doing great! 😊");
            } else if (input.contains("your name")) {
                System.out.println("🤖 ChatBot: I'm a simple Java ChatBot created by Mounika!");
            } else if (input.contains("help") || input.contains("support")) {
                System.out.println("🤖 ChatBot: Sure! I can help you with basic queries.");
            } else if (input.contains("thank you")) {
                System.out.println("🤖 ChatBot: You're welcome! 😊");
            } else if (input.contains("bye")) {
                System.out.println("🤖 ChatBot: Bye! See you again soon.");
            } else {
                System.out.println("🤖 ChatBot: Sorry, I didn't understand that. Can you try again?");
            }
        }

        scanner.close();
    }
}