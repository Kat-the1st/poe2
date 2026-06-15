import java.util.*;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

public class MessageApp {

    // ─────────────────────────────────────────
    // Arrays
    // ─────────────────────────────────────────
    static List<String[]> sentMessages      = new ArrayList<>(); // {recipient/developer, message, messageID, hash}
    static List<String[]> disregardedMessages = new ArrayList<>();
    static List<String[]> storedMessages    = new ArrayList<>();
    static List<String>   messageHashes     = new ArrayList<>();
    static List<String>   messageIDs        = new ArrayList<>();

    static int messageCounter = 1;
    static Scanner sc = new Scanner(System.in);

    // ─────────────────────────────────────────
    // Main
    // ─────────────────────────────────────────
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Welcome to the Messaging Application ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Send / Add Message");
            System.out.println("2. Show Sent Messages");
            System.out.println("3. Show Disregarded Messages");
            System.out.println("4. Stored Messages");
            System.out.println("5. Populate Test Data");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addMessage();          break;
                case "2": showSentMessages();    break;
                case "3": showDisregarded();     break;
                case "4": storedMenu();          break;
                case "5": populateTestData();    break;
                case "0": running = false;
                          System.out.println("Goodbye!"); break;
                default:  System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Add a message
    // ─────────────────────────────────────────
    static void addMessage() {
        System.out.println("\n--- Add New Message ---");
        System.out.print("Enter recipient number (or developer cell for Sent): ");
        String recipient = sc.nextLine().trim();

        System.out.print("Enter message: ");
        String message = sc.nextLine().trim();

        System.out.print("Flag (Sent / Stored / Disregard): ");
        String flag = sc.nextLine().trim();

        String msgID   = generateMessageID();
        String msgHash = generateHash(message);

        messageIDs.add(msgID);
        messageHashes.add(msgHash);

        String[] entry = {recipient, message, msgID, msgHash};

        switch (flag.toLowerCase()) {
            case "sent":
                sentMessages.add(entry);
                System.out.println("Message sent! ID: " + msgID + " | Hash: " + msgHash);
                break;
            case "stored":
                storedMessages.add(entry);
                System.out.println("Message stored! ID: " + msgID + " | Hash: " + msgHash);
                break;
            case "disregard":
                disregardedMessages.add(entry);
                System.out.println("Message disregarded. ID: " + msgID + " | Hash: " + msgHash);
                break;
            default:
                System.out.println("Unknown flag. Message not saved.");
        }
        messageCounter++;
    }

    // ─────────────────────────────────────────
    // Populate test data (from assignment)
    // ─────────────────────────────────────────
    static void populateTestData() {
        messageCounter = 1;
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        messageIDs.clear();

        // Message 1 – Sent
        addEntry("+27834557896", "Did you get the cake?", "sent");
        // Message 2 – Stored
        addEntry("+27838884567", "Where are you? You are late! I have asked you to be on time.", "stored");
        // Message 3 – Disregard
        addEntry("+27834484567", "Yohoooo, I am at your gate.", "disregard");
        // Message 4 – Sent (developer cell)
        addEntry("0838884567", "It is dinner time!", "sent");
        // Message 5 – Stored
        addEntry("+27838884567", "Ok, I am leaving without you.", "stored");

        System.out.println("Test data loaded successfully! (5 messages added)");
    }

    static void addEntry(String recipient, String message, String flag) {
        String msgID   = generateMessageID();
        String msgHash = generateHash(message);
        messageIDs.add(msgID);
        messageHashes.add(msgHash);
        String[] entry = {recipient, message, msgID, msgHash};
        switch (flag) {
            case "sent":      sentMessages.add(entry);       break;
            case "stored":    storedMessages.add(entry);     break;
            case "disregard": disregardedMessages.add(entry); break;
        }
        messageCounter++;
    }

    // ─────────────────────────────────────────
    // Show sent messages
    // ─────────────────────────────────────────
    static void showSentMessages() {
        System.out.println("\n--- Sent Messages ---");
        if (sentMessages.isEmpty()) {
            System.out.println("No sent messages.");
            return;
        }
        for (String[] m : sentMessages) {
            System.out.println("Recipient/Developer: " + m[0]);
            System.out.println("Message  : " + m[1]);
            System.out.println("ID       : " + m[2]);
            System.out.println("Hash     : " + m[3]);
            System.out.println("-----------------------------");
        }
    }

    // ─────────────────────────────────────────
    // Show disregarded messages
    // ─────────────────────────────────────────
    static void showDisregarded() {
        System.out.println("\n--- Disregarded Messages ---");
        if (disregardedMessages.isEmpty()) {
            System.out.println("No disregarded messages.");
            return;
        }
        for (String[] m : disregardedMessages) {
            System.out.println("Recipient: " + m[0] + " | Message: " + m[1]);
        }
    }

    // ─────────────────────────────────────────
    // Stored Messages Sub-Menu
    // ─────────────────────────────────────────
    static void storedMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===== STORED MESSAGES MENU =====");
            System.out.println("a. Display sender and recipient of all stored messages");
            System.out.println("b. Display the longest stored message");
            System.out.println("c. Search for a message ID");
            System.out.println("d. Search messages for a particular recipient");
            System.out.println("e. Delete a message using message hash");
            System.out.println("f. Display full report");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose: ");

            String opt = sc.nextLine().trim().toLowerCase();
            switch (opt) {
                case "a": displayStoredSenderRecipient(); break;
                case "b": displayLongestStored();         break;
                case "c": searchByMessageID();            break;
                case "d": searchByRecipient();            break;
                case "e": deleteByHash();                 break;
                case "f": displayReport();                break;
                case "0": back = true;                    break;
                default:  System.out.println("Invalid option.");
            }
        }
    }

    // a. Display sender/recipient of stored messages
    static void displayStoredSenderRecipient() {
        System.out.println("\n--- Stored Messages: Sender & Recipient ---");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        for (String[] m : storedMessages) {
            System.out.println("Recipient : " + m[0]);
            System.out.println("Message   : " + m[1]);
            System.out.println("-----------------------------");
        }
    }

    // b. Display longest stored message
    static void displayLongestStored() {
        System.out.println("\n--- Longest Stored Message ---");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        String[] longest = storedMessages.get(0);
        for (String[] m : storedMessages) {
            if (m[1].length() > longest[1].length()) {
                longest = m;
            }
        }
        System.out.println("Recipient : " + longest[0]);
        System.out.println("Message   : " + longest[1]);
        System.out.println("ID        : " + longest[2]);
    }

    // c. Search by message ID (searches ALL arrays)
    static void searchByMessageID() {
        System.out.print("Enter Message ID to search: ");
        String searchID = sc.nextLine().trim();

        boolean found = false;
        List<List<String[]>> allLists = Arrays.asList(sentMessages, storedMessages, disregardedMessages);
        for (List<String[]> list : allLists) {
            for (String[] m : list) {
                if (m[2].equalsIgnoreCase(searchID)) {
                    System.out.println("Recipient : " + m[0]);
                    System.out.println("Message   : " + m[1]);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No message found with ID: " + searchID);
    }

    // d. Search all messages (sent + stored) for a particular recipient
    static void searchByRecipient() {
        System.out.print("Enter recipient number to search: ");
        String searchRecipient = sc.nextLine().trim();

        boolean found = false;
        List<List<String[]>> allLists = Arrays.asList(sentMessages, storedMessages);
        for (List<String[]> list : allLists) {
            for (String[] m : list) {
                if (m[0].equalsIgnoreCase(searchRecipient)) {
                    System.out.println("Message: " + m[1]);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No messages found for recipient: " + searchRecipient);
    }

    // e. Delete a stored message using message hash
    static void deleteByHash() {
        System.out.print("Enter message hash to delete: ");
        String hashInput = sc.nextLine().trim();

        boolean found = false;
        // Search across all arrays
        List<List<String[]>> allLists = Arrays.asList(sentMessages, storedMessages, disregardedMessages);
        for (List<String[]> list : allLists) {
            Iterator<String[]> iter = list.iterator();
            while (iter.hasNext()) {
                String[] m = iter.next();
                if (m[3].equalsIgnoreCase(hashInput)) {
                    System.out.println("Message: \"" + m[1] + "\" successfully deleted.");
                    iter.remove();
                    messageHashes.remove(hashInput);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No message found with hash: " + hashInput);
    }

    // f. Display full report of ALL messages
    static void displayReport() {
        System.out.println("\n========== FULL REPORT ==========");
        System.out.printf("%-15s %-20s %-12s %s%n", "Flag", "Recipient", "MessageID", "Message");
        System.out.println("---------------------------------------------------------------");

        for (String[] m : sentMessages) {
            System.out.printf("%-15s %-20s %-12s %s%n", "Sent", m[0], m[2], m[1]);
        }
        for (String[] m : storedMessages) {
            System.out.printf("%-15s %-20s %-12s %s%n", "Stored", m[0], m[2], m[1]);
        }
        for (String[] m : disregardedMessages) {
            System.out.printf("%-15s %-20s %-12s %s%n", "Disregarded", m[0], m[2], m[1]);
        }
        System.out.println("=================================");
        System.out.println("Total Sent       : " + sentMessages.size());
        System.out.println("Total Stored     : " + storedMessages.size());
        System.out.println("Total Disregarded: " + disregardedMessages.size());
    }

    // ─────────────────────────────────────────
    // Utility: Generate Message ID
    // Format: first 2 digits of counter + random 8-digit number
    // ─────────────────────────────────────────
    static String generateMessageID() {
        Random rand = new Random();
        int randPart = 10000000 + rand.nextInt(90000000);
        return String.format("%02d", messageCounter) + randPart;
    }

    // ─────────────────────────────────────────
    // Utility: Generate SHA-256 Hash (truncated to 10 chars)
    // ─────────────────────────────────────────
    static String generateHash(String message) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(message.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            // Return first 10 chars as a readable hash
            return sb.toString().substring(0, 10).toUpperCase();
        } catch (Exception e) {
            // Fallback simple hash
            return String.valueOf(Math.abs(message.hashCode())).substring(0, Math.min(10, String.valueOf(Math.abs(message.hashCode())).length()));
        }
    }
}
