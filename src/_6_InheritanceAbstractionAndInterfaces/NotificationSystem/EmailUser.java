package _6_InheritanceAbstractionAndInterfaces.NotificationSystem;

class EmailUser extends User implements Notifiable {
    EmailUser(String username, String email) {
        super(username, email);
    }

    void userDetails() {
        System.out.println();

        for (int i = 1; i < (getUsername().length() + getEmail().length() + 9); i++) {
            System.out.print('`');
        }
        System.out.println("\n| " + getUsername() + " -> " + getEmail() + " |");

        for (int i = 1; i < (getUsername().length() + getEmail().length() + 9); i++) {
            System.out.print('`');
        }
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("\n" + "-- Email --");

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
        return "EmailUser";
    }
}