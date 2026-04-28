package services;

import java.util.HashMap;
import java.util.Map;

public class DirectoryService {

    private Map<String,String> staffDirectory;

    public DirectoryService() {
        staffDirectory = new HashMap<>();

        staffDirectory.put("L103", "trish.oneill@setu.ie");
        staffDirectory.put("L104", "richard.lacey@setu.ie");
        staffDirectory.put("L105", "bernard.butler@setu.ie");
        staffDirectory.put("L106", "brendan.lyng@setu.ie");
    }

    public boolean contactIsValid(String contactId) {
        return staffDirectory.containsKey(contactId);
    }

    public String getContactEmail(String contactId) {
        return staffDirectory.get(contactId);
    }

    public int getContactCount() {
        return staffDirectory.size();
    }

    public boolean addContact(String contactId, String email) {
        if (contactId == null || contactId.isEmpty()) {
            return false;
        }

        if (email == null || email.isEmpty()) {
            return false;
        }

        if (contactIsValid(contactId)) {
            return false;
        }

        staffDirectory.put(contactId, email);
        return true;
    }
}
