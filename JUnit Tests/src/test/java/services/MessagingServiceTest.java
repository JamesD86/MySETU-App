package services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MessagingServiceTest {

    private MessagingService messagingService;

    @BeforeEach
    public void setUp() {
        messagingService = new MessagingService();
    }

    @Test
    public void validRecipientShouldReturnTrue() {
        assertTrue(messagingService.isValidRecipient("20111478"));
    }

    @Test
    public void invalidRecipientShouldReturnFalse() {
        assertFalse(messagingService.isValidRecipient("8549374843"));
    }

    @Test
    public void sendMessageToValidRecipientShouldReturnTrue() {
        assertTrue(messagingService.sendMessage("20111491", "Hello Sarah"));
    }

    @Test
    public void sendMessageToInvalidRecipientShouldReturnFalse() {
        assertFalse(messagingService.sendMessage("00000000", "Hello"));
    }

    @Test
    public void sendNullMessageShouldReturnFalse() {
        assertFalse(messagingService.sendMessage("20111491", null));
    }

    @Test
    public void sendEmptyMessageShouldReturnFalse() {
        assertFalse(messagingService.sendMessage("20111491", ""));
    }

    @Test
    public void getRecipientNameShouldReturnCorrectName() {
        assertEquals("Sarah Delaney", messagingService.getRecipientName("20111491"));
    }

    @Test
    public void getContactCountShouldReturnFour() {
        assertEquals(4, messagingService.getContactCount());
    }
}