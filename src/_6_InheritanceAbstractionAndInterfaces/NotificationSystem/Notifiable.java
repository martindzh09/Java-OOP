package _6_InheritanceAbstractionAndInterfaces.NotificationSystem;

interface Notifiable {
    void sendNotification(String message);
    String getNotificationType();
}