import java.util.ArrayList;
import java.util.List;

/**
 * Entry point for demonstrating a notification system that uses
 * composition instead of inheritance to change behavior at runtime.
 *
 * This file contains all classes and interfaces needed to compile
 * and run from the CLI.
 *
 * @author Will Shahbazian
 * @version 1.0
 */
public class NotificationApp {

    /**
     * Main method used for CLI execution.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        AlertSystem alertSystem = new AlertSystem();

        // Swap in Email notification
        alertSystem.setMedium(new EmailService());
        alertSystem.notifyUser("Your order has shipped.");

        // Swap in SMS notification
        alertSystem.setMedium(new SMSService());
        alertSystem.notifyUser("Your package will arrive today.");

        // Display message log
        System.out.println("\n--- Notification Log ---");
        for (String logEntry : alertSystem.getMessageLog()) {
            System.out.println(logEntry);
        }
    }
}

/**
 * Defines a contract for all notification delivery mechanisms.
 *
 * Implementations of this interface can deliver messages using
 * different technologies (Email, SMS, Push, etc.).
 */
interface NotificationMedium {

    /**
     * Sends a notification message.
     *
     * @param message the message to be delivered
     */
    void send(String message);
}

/**
 * Concrete implementation of NotificationMedium that simulates
 * sending messages via Email.
 */
class EmailService implements NotificationMedium {

    /**
     * Sends a message using Email.
     *
     * @param message the message to be sent
     */
    @Override
    public void send(String message) {
        System.out.println("EMAIL SENT: " + message);
    }
}

/**
 * Concrete implementation of NotificationMedium that simulates
 * sending messages via SMS.
 */
class SMSService implements NotificationMedium {

    /**
     * Sends a message using SMS.
     *
     * @param message the message to be sent
     */
    @Override
    public void send(String message) {
        System.out.println("SMS SENT: " + message);
    }
}

/**
 * Acts as the container class that uses composition to delegate
 * notification behavior to a NotificationMedium.
 *
 * The medium can be swapped at runtime without modifying this class.
 */
class AlertSystem {

    private NotificationMedium medium;
    private final List<String> messageLog;

    /**
     * Constructs an AlertSystem with an empty message log.
     */
    public AlertSystem() {
        this.messageLog = new ArrayList<>();
    }

    /**
     * Sets or replaces the current notification medium.
     *
     * @param medium the notification medium to use
     */
    public void setMedium(NotificationMedium medium) {
        this.medium = medium;
    }

    /**
     * Sends a notification using the currently active medium
     * and records the message in the session log.
     *
     * @param message the message to notify the user with
     */
    public void notifyUser(String message) {
        if (medium == null) {
            System.out.println("No notification medium set.");
            return;
        }

        medium.send(message);
        messageLog.add(message);
    }

    /**
     * Returns the log of all messages sent during this session.
     *
     * @return a list of message strings
     */
    public List<String> getMessageLog() {
        return messageLog;
    }
}
