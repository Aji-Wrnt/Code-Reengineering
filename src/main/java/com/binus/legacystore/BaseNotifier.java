package com.binus.legacystore;

public class BaseNotifier {

    protected boolean scheduledDelivery = false;
    protected long deliveryDelayMs = 0;

    public void notifyRecipient(String recipient, String content) {
        System.out.println("Notification to " + recipient + ": " + content);
    }

    public boolean sendThroughChannel(String channel, String message) {
        System.out.println("Sending via " + channel + ": " + message);
        return true;
    }

    public void scheduleDelivery(long delayMs) {
        this.scheduledDelivery = true;
        this.deliveryDelayMs = delayMs;
    }

    public boolean isScheduled() {
        return scheduledDelivery;
    }
}
