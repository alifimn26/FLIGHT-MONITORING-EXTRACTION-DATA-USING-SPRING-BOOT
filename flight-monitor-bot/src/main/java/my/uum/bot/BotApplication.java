package my.uum.bot;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class BotApplication {
    public static void main(String[] args) {
        try {
            // Create and register the bot
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            APIMonitorBot bot = new APIMonitorBot();
            botsApi.registerBot(bot);

            System.out.println("Bot started successfully!");
            System.out.println("Bot username: threadmastersbot");
            System.out.println("Use these commands in Telegram:");
            System.out.println("/start - Subscribe to notifications");
            System.out.println("/status - Check all API statuses");
            System.out.println("/mainapi - Check Main API status");
            System.out.println("/db2api - Check DB2 API status");
            System.out.println("/db3api - Check DB3 API status");
            System.out.println("/unsubscribe - Stop notifications");
        } catch (Exception e) {
            System.err.println("Error starting bot: " + e.getMessage());
            e.printStackTrace();
        }
    }
}