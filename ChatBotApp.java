import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
public class ChatBotApp extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private HashMap<String, String> faq;
    public ChatBotApp() {
        setTitle("Java NLP Chatbot");
        setSize(450, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        trainBot();
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        inputField = new JTextField();
        sendButton = new JButton("Send");
        setLayout(new BorderLayout());
        add(new JScrollPane(chatArea), BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
        sendButton.addActionListener(e -> respond());
        inputField.addActionListener(e -> respond());
        chatArea.append("Bot: Hello! I am a Java NLP Chatbot 🤖\n");
    }
    private void trainBot() {
        faq = new HashMap<>();
        faq.put("hello", "Hello! How can I help you?");
        faq.put("hi", "Hi there! 😊");
        faq.put("your name", "I am a Java-based chatbot.");
        faq.put("java", "Java is an object-oriented programming language.");
        faq.put("nlp", "NLP means Natural Language Processing.");
        faq.put("machine learning", "Machine Learning helps systems learn from data.");
        faq.put("exam", "Focus on concepts, practice programs, and revise daily.");
        faq.put("project", "Choose a simple idea and implement it cleanly.");
        faq.put("bye", "Goodbye! Have a great day 👋");
    }
    private String getResponse(String userInput) {
        userInput = userInput.toLowerCase();
        for (String key : faq.keySet()) {
            if (userInput.contains(key)) {
                return faq.get(key);
            }
        }
        return "Sorry, I didn't understand that. Please try again.";
    }
    private void respond() {
        String userText = inputField.getText().trim();
        if (userText.isEmpty()) return;

        chatArea.append("You: " + userText + "\n");
        String response = getResponse(userText);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ChatBotApp().setVisible(true);
        });
    }
}