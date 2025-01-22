package my.uum.groupproject_thread_masters.model;

import lombok.Data;
import lombok.Builder;
import java.time.LocalDateTime;

@Data
@Builder
public class ApiStatus {
    private String apiName;
    private String status; // UP, DOWN, DEGRADED
    private LocalDateTime lastChecked;
    private String message;
    private Long responseTime; // in milliseconds
    private DatabaseStatus databaseStatus;

    @Data
    @Builder
    public static class DatabaseStatus {
        private String name;
        private boolean isConnected;
        private String message;
        private Long lastSuccessfulQuery;
    }
}