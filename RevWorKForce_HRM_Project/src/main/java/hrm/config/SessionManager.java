package hrm.config;

public class SessionManager {

    private static long lastActionTime;
    private static final long TIMEOUT = 2 * 60 * 1000; // 2 minutes

    public static void updateActivity() {
        lastActionTime = System.currentTimeMillis();
    }

    public static boolean isSessionExpired() {
        long now = System.currentTimeMillis();
        return (now - lastActionTime) > TIMEOUT;
    }

    public static void startSession() {
        lastActionTime = System.currentTimeMillis();
    }
}
