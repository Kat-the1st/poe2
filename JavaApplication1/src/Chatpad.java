import java.util.*;

 public class Chatpad {

    static Scanner input = new Scanner(System.in);
    static int totalMessages = 0;
    static ArrayList<Message> sentMessages = new ArrayList<>();

    public static void main(String[] args) {

        boolean loggedIn = login();

        if (!loggedIn) {
            System.out.println("Login failed.");
            return;
        }

        System.out.println("\nWelcome to Chatpad");

        System.out.print("Enter number of messages allowed: ");
        int maxMessages = input.nextInt();
        input.nextLine();

        while (true) {

            System.out.println("\nMENU");
            System.out.println("1. Send Message");
            System.out.println("2. Show last sent messages");
            System.out.println("3. Quit");

            System.out.print("Choose option: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    if (totalMessages >= maxMessages) {
                        System.out.println("Maximum messages reached.");
                        break;
                    }

                    Message msg = createMessage();

                    if (msg != null) {

                        System.out.println("\n1 Send");
                        System.out.println("2 Store");
                        System.out.println("3 resend message");
                        System.out.println("4 Disregard");

                        int action = input.nextInt();
                        input.nextLine();

                        if (action == 1) {

                            sentMessages.add(msg);
                            totalMessages++;

                            System.out.println("Message successfully sent");

                            msg.printDetails();

                        } else if (action == 2) {

                            System.out.println(
                              "Message successfully stored"
                            );

                        } else {

                            System.out.println(
                              "Press 0 to delete the message"
                            );

                        }

                    }

                    break;

                case 2:
                    System.out.println("disclosing Soon");
                    break;

                case 3:

                    System.out.println(
                      "Total messages sent: "
                      + totalMessages
                    );

                    System.out.println(" Enjoy your day & Goodbye");
                    return;

                default:
                    System.out.println("Invalid option");

            }

        }

    }

    static boolean login() {

        System.out.println("LOGIN");

        System.out.print("Username: ");
        String user = input.nextLine();

        System.out.print("Password: ");
        String pass = input.nextLine();

        return !user.isEmpty() &&
               !pass.isEmpty();

    }

    static Message createMessage() {

        System.out.print(" ID/phoneNumber: ");
        String phoneNumber = input.nextLine();

        if (!checkphoneNumberCell(phoneNumber)) {

            System.out.println(
             "ID/phoneNumber invalid" );

            return null;

        }

        System.out.print("Enter Message: ");
        String text = input.nextLine();

        if (text.length() > 220) {

            System.out.println(
             "Please enter a message less than 220 characters."
            );

            return null;

        }

        String messageID = generateMessageID();

        return new Message(
                messageID,
                phoneNumber,
                text,
                totalMessages + 1
           );

    }

    static boolean checkphoneNumberCell(
            String number
    ) {

        return number.length() <= 10
               &&
               number.matches("\\d+");

    }

    static String generateMessageID() {

        Random random = new Random();

        StringBuilder id =
                new StringBuilder();

        for (int i = 0; i < 10; i++) {

            id.append(
              random.nextInt(10)
            );

        }

        return id.toString();

    }

}

class Message {

    String messageID;
    String phoneNumber;
    String text;
    int numberSent;
    String hash;

    Message(
      String messageID,
      String phoneNumber,
      String text,
      int numberSent
    ) {

        this.messageID = messageID;
        this.phoneNumber = phoneNumber;
        this.text = text;
        this.numberSent = numberSent;

        hash = createHash();

    }

    String createHash() {

        String[] words =
           text.split(" ");

        String first =
           words[0];

        String last =
           words[
           words.length - 1
           ];

        return messageID.substring(0,2)
                + ":"
                + numberSent
                + ":"
                + first
                + last;

    }

    void printDetails() {

        System.out.println(
          "\nMessage ID: "
          + messageID
        );

        System.out.println(
          "Message Hash: "
          + hash.toUpperCase()
        );

        System.out.println(
          "PhoneNumber: "
          + phoneNumber
        );

        System.out.println(
          "Message: "
          + text
        );
   }
}
