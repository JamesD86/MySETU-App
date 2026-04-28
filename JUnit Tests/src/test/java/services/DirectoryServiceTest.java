package services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DirectoryServiceTest {

    private DirectoryService directoryService;

    @BeforeEach
    public void setUp() {
        directoryService = new DirectoryService();
    }

    @Test
    public void validContactShouldReturnTrue() {
        assertTrue(directoryService.contactIsValid("L103"));
    }

    @Test
    public void invalidContactShouldReturnFalse() {
        assertFalse(directoryService.contactIsValid("X999"));
    }

    @Test
    public void getContactEmailShouldReturnCorrectEmail() {
        assertEquals("trish.oneill@setu.ie", directoryService.getContactEmail("L103"));
    }

    @Test
    public void getContactEmailForUnknownContactShouldReturnNull() {
        assertNull(directoryService.getContactEmail("X999"));
    }

    @Test
    public void contactCountShouldBeFourInitially() {
        assertEquals(4, directoryService.getContactCount());
    }

    @Test
    public void addValidContactShouldReturnTrue() {
        assertTrue(directoryService.addContact("L107", "new.staff@setu.ie"));
    }

    @Test
    public void addDuplicateContactShouldReturnFalse() {
        assertFalse(directoryService.addContact("L103", "duplicate@setu.ie"));
    }

    @Test
    public void addEmptyContactIdShouldReturnFalse() {
        assertFalse(directoryService.addContact("", "test@setu.ie"));
    }

    @Test
    public void addEmptyEmailShouldReturnFalse() {
        assertFalse(directoryService.addContact("L108", ""));
    }
}