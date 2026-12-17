package _6_InheritanceAbstractionAndInterfaces.NotificationSystem;

abstract class User implements Notifiable {
    private final String username;
    private final String email;

    User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    String getUsername() {
        return username;
    }

    String getEmail() {
        return email;
    }

    abstract void userDetails();
}