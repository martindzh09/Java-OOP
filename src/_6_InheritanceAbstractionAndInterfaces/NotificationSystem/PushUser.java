package _6_InheritanceAbstractionAndInterfaces.NotificationSystem;

class PushUser extends User implements Notifiable {
    PushUser(String username, String email) {
        super(username, email);
    }

    void userDetails() {
        System.out.println();

        for (int i = 1; i < (getUsername().length() + getEmail().length() + 9); i++) {
            System.out.print('*');
        }
        System.out.println("\n| " + getUsername() + " -> " + getEmail() + " |");

        for (int i = 1; i < (getUsername().length() + getEmail().length() + 9); i++) {
            System.out.print('*');
        }
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("\n" + "-- Push Notification! --");

        for (int i = 1; i < (message.length() + 5); i++) {
            System.out.print('-');
        }

        System.out.println("\n| " + message + " |");

        for (int i = 1; i < (message.length() + 5); i++) {
            System.out.print('-');
        }
    }

    @Override
    public String getNotificationType() {
        return "PushUser";
    }
}