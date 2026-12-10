import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        MessagingService ms = new MessagingService();
        System.out.println(ms.getMessages());  // []

        Message m1 = new Message("Alice", "Hello there");
        ms.add(m1);
        System.out.println(ms.getMessages());  // [Message{sender=Alice, content=Hello there}]

        // 281 chars — should be rejected
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 281; i++) sb.append("a");
        Message m2 = new Message("Bob", sb.toString());
        ms.add(m2);
        System.out.println(ms.getMessages().size());  // still 1
    }
}