package _6_InheritanceAbstractionAndInterfaces.NotificationSystem;

import java.util.ArrayList;

class Main {
    static void notifyAllUsers(ArrayList<Notifiable> notifyAll, String message) {
        System.out.println("\n" + ">> TO ALL USERS <<");

        for (Notifiable user : notifyAll) {
            user.sendNotification(message);
        }
    }

    static void main() {
        User[] users = new User[3];

        // type 'EmailUser'
        users[0] = new EmailUser("Example of email notification", "exampleemail@java.com");
        users[0].userDetails();

        users[0].sendNotification("Hello, you have received a new email.");
        System.out.println("\n/" + users[0].getNotificationType() + "/");

        // type 'SMSUser'
        users[1] = new SMSUser("Example of SMS notification", "examplesms@java.com");
        users[1].userDetails();

        users[1].sendNotification("Hello, you have received a new SMS.");
        System.out.println("\n/" + users[1].getNotificationType() + "/");

        // type 'PushUser'
        users[2] = new PushUser("Example of push notification", "examplepush@java.com");
        users[2].userDetails();

        users[2].sendNotification("Hello, you have received a push notification, check it out!");
        System.out.println("\n/" + users[2].getNotificationType() + "/");

        // adding all users that implement 'Notifiable' interface
        ArrayList<Notifiable> allUsers = new ArrayList<>();
        allUsers.add(users[0]);
        allUsers.add(users[1]);
        allUsers.add(users[2]);

        // notifying all users
        notifyAllUsers(allUsers, "BG-ALERT: Earthquake is registered in towns around mountain of Pirin.");
        System.out.println();

        notifyAllUsers(allUsers, "National elections for members of parliament on 20th Nov 2026.");
    }
}