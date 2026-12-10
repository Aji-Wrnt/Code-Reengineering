package com.binus.legacystore;

public class Logger extends BaseNotifier {

    public static final int LEVEL_DEBUG = 0;
    public static final int LEVEL_INFO = 1;
    public static final int LEVEL_WARN = 2;
    public static final int LEVEL_ERROR = 3;

    private String prefix;

    public Logger() {
        this.prefix = "[LOG]";
    }

    public Logger(String prefix) {
        this.prefix = prefix;
    }

    public void log(String message) {
        System.out.println(prefix + " " + message);
    }

    public void logWithLevel(int level, String message) {
        System.out.println(prefix + "[L" + level + "] " + message);
    }

    public void debug(String message) {
        logWithLevel(LEVEL_DEBUG, message);
    }

    public void warn(String message) {
        logWithLevel(LEVEL_WARN, message);
    }

    public void error(String message) {
        logWithLevel(LEVEL_ERROR, message);
    }

    @Override
    public void notifyRecipient(String recipient, String content) {
        log("Would have notified " + recipient + " with: " + content);
    }

    @Override
    public boolean sendThroughChannel(String channel, String message) {
        log(message);
        return true;
    }
}
