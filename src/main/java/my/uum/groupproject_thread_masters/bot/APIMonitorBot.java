package my.uum.groupproject_thread_masters.bot;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class APIMonitorBot extends TelegramLongPollingBot {

    private String botToken = "7812210996:AAFCS47zGz84NM-zDfkA8Jr1aR0N4kNs47k";  

    // Map to store API URLs and their corresponding names
    private final Map<String, String> apiNameMap = new HashMap<>() {{
        put("http://localhost:8080/api/extraction-metrics/status", "Extraction Metrics API");
        put("http://localhost:8080/api/flight/status", "Flight API");
        put("http://localhost:8080/api/web/status", "Web API");
    }};

    // Set to store subscribed chat IDs
    private final Set<Long> subscribers = new HashSet<>();

    @Override
    public void onUpdateReceived(Update update) {
        Message message = update.getMessage();
        if (message != null && message.hasText()) {
            String userMessage = message.getText();
            long chatId = message.getChatId();  

            switch (userMessage.toLowerCase()) {
                case "/start":
                    subscribe(chatId);
                    break;
                case "/unsubscribe":
                    unsubscribe(chatId);
                    break;
                case "/status":
                    sendMessage(chatId, "Checking API status...");
                    checkAllAPIStatuses(chatId);
                    break;
                default:
                    sendMessage(chatId, "Available commands:\n/start - Subscribe to notifications\n/unsubscribe - Stop notifications\n/status - Check API statuses");
                    break;
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "threadmastersbot";  
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    // Subscribe a user for notifications
    private void subscribe(long chatId) {
        if (subscribers.add(chatId)) {
            sendMessage(chatId, "You have subscribed to API notifications.");
        } else {
            sendMessage(chatId, "You are already subscribed to notifications.");
        }
    }

    // Unsubscribe a user from notifications
    private void unsubscribe(long chatId) {
        if (subscribers.remove(chatId)) {
            sendMessage(chatId, "You have unsubscribed from API notifications.");
        } else {
            sendMessage(chatId, "You are not subscribed to notifications.");
        }
    }

    // Method to check all API statuses
    private void checkAllAPIStatuses(long chatId) {
        for (Map.Entry<String, String> entry : apiNameMap.entrySet()) {
            String apiUrl = entry.getKey();
            String apiName = entry.getValue();
            checkAPIStatus(apiUrl, apiName, chatId);
        }
    }

    // Method to check a specific API status
    private void checkAPIStatus(String apiUrl, String apiName, long chatId) {
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection();
            connection.setRequestMethod("GET");
            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                sendMessage(chatId, apiName + " is up and running!");
            } else {
                sendMessage(chatId, apiName + " is down. Response Code: " + responseCode);
            }
        } catch (Exception e) {
            sendMessage(chatId, apiName + " is unreachable. Error: " + e.getMessage());
        }
    }

    // Method to send a message to the user
    private void sendMessage(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);

        try {
            execute(message);  // Send the message
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    // Periodic task to notify subscribers (can be invoked periodically in your application)
    public void notifySubscribers() {
        for (Long chatId : subscribers) {
            checkAllAPIStatuses(chatId);
        }
    }
}
