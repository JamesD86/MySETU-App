package services;
import java.util.HashMap;
import java.util.Map;

public class MessagingService {

    private Map<String,String> contacts;

    public MessagingService() {
        contacts = new HashMap<>();

        contacts.put("20111478", "Emily Walsh");
        contacts.put("20111491", "Sarah Delaney");
        contacts.put("20111380", "Tony Wayne");
        contacts.put("20111427", "Anit Melon");
    }

    public boolean isValidRecipient(String studentId) {
        return contacts.containsKey(studentId);
    }

    public boolean sendMessage(String studentId, String message) {
        if (!isValidRecipient(studentId)) {
            return false;
        }

        if (message == null || message.isEmpty()) {
            return false;
        }

        return true;
    }

    public String getRecipientName(String studentId) {
        return contacts.get(studentId);
    }

    public int getContactCount() {
        return contacts.size();
    }

}
