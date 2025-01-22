package my.uum.groupproject_thread_masters.bot;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class APIMonitorBot extends TelegramLongPollingBot {

    private String botToken = "7812210996:AAFCS47zGz84NM-zDfkA8Jr1aR0N4kNs47k";
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Map to store API URLs and their corresponding names
    private final Map<String, String> apiNameMap = new HashMap<>() {
        {
            put("http://localhost:8080/api/flights/health", "Main Flight API");
            put("http://localhost:8081/api/db2/flights/health", "Flight DB2 API");
            put("http://localhost:8082/api/db3/flights/health", "Flight DB3 API");
        }
    };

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
                    sendMessage(chatId, "Welcome to Flight APIs Monitor Bot!\n\nAvailable commands:\n" +
                            "/start - Subscribe to notifications\n" +
                            "/unsubscribe - Stop notifications\n" +
                            "/status - Check all API statuses\n" +
                            "/mainapi - Check Main API status\n" +
                            "/db2api - Check DB2 API status\n" +
                            "/db3api - Check DB3 API status");
                    break;
                case "/unsubscribe":
                    unsubscribe(chatId);
                    break;
                case "/status":
                    sendMessage(chatId, "Checking all API statuses...");
                    checkAllAPIStatuses(chatId);
                    break;
                case "/mainapi":
                    sendMessage(chatId, "Checking Main API status...");
                    checkAPIStatus("http://localhost:8080/api/flights/health", "Main Flight API", chatId);
                    break;
                case "/db2api":
                    sendMessage(chatId, "Checking DB2 API status...");
                    checkAPIStatus("http://localhost:8081/api/db2/flights/health", "Flight DB2 API", chatId);
                    break;
                case "/db3api":
                    sendMessage(chatId, "Checking DB3 API status...");
                    checkAPIStatus("http://localhost:8082/api/db3/flights/health", "Flight DB3 API", chatId);
                    break;
                default:
                    sendMessage(chatId, "Available commands:\n" +
                            "/start - Subscribe to notifications\n" +
                            "/unsubscribe - Stop notifications\n" +
                            "/status - Check all API statuses\n" +
                            "/mainapi - Check Main API status\n" +
                            "/db2api - Check DB2 API status\n" +
                            "/db3api - Check DB3 API status");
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

    private void subscribe(long chatId) {
        if (subscribers.add(chatId)) {
            sendMessage(chatId, "You have subscribed to API status notifications.");
        } else {
            sendMessage(chatId, "You are already subscribed to notifications.");
        }
    }

    private void unsubscribe(long chatId) {
        if (subscribers.remove(chatId)) {
            sendMessage(chatId, "You have unsubscribed from API status notifications.");
        } else {
            sendMessage(chatId, "You are not subscribed to notifications.");
        }
    }

    private void checkAllAPIStatuses(long chatId) {
        for (Map.Entry<String, String> entry : apiNameMap.entrySet()) {
            String apiUrl = entry.getKey();
            String apiName = entry.getValue();
            checkAPIStatus(apiUrl, apiName, chatId);
        }
    }

    private void checkAPIStatus(String apiUrl, String apiName, long chatId) {
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");

            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                // Read the response
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // Parse JSON response
                Map<String, Object> apiStatus = objectMapper.readValue(response.toString(), Map.class);
                Map<String, Object> dbStatus = (Map<String, Object>) apiStatus.get("databaseStatus");

                // Format detailed status message
                String statusMessage = String.format(
                        "%s Status:\n" +
                                "Status: %s\n" +
                                "Response Time: %d ms\n" +
                                "Database: %s\n" +
                                "DB Connection: %s\n" +
                                "Message: %s",
                        apiName,
                        apiStatus.get("status"),
                        apiStatus.get("responseTime"),
                        dbStatus.get("name"),
                        Boolean.TRUE.equals(dbStatus.get("isConnected")) ? "Connected" : "Disconnected",
                        apiStatus.get("message"));

                sendMessage(chatId, statusMessage);
            } else {
                sendMessage(chatId, apiName + " is down. Response Code: " + responseCode);
            }
        } catch (Exception e) {
            sendMessage(chatId, apiName + " is unreachable. Error: " + e.getMessage());
        }
    }

    private void sendMessage(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    public void notifySubscribers() {
        for (Long chatId : subscribers) {
            checkAllAPIStatuses(chatId);
        }
    }
}
