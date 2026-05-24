/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package chatappabo;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author abosi
 */
public class loginIT { 
     public loginIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    } 
     @Test
    public void testValidateMessageLength_success() {
        String msg = "Short message";
        assertEquals("Message ready to send.", Message.validateMessageLength(msg));
    }

 @Test
    public void testValidateMessageLength_failure() {
        // create a message of length 260 to exceed 250 by 10
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<260;i++) sb.append("a");
        String longMsg = sb.toString();
        assertEquals("Message exceeds 250 characters by 10, please reduce size.", Message.validateMessageLength(longMsg));
    }

    
  @Test
    public void testRecipientNumberIncorrectFormat() {
        Message m = new Message("0012345678", 0, "08575975889", "Hi Keegan, did you receive the payment?");
        assertFalse(m.checkRecipientCell());
    }

@Test
    public void testMessageHash() {
        Message m = new Message("0012345678", 0, "‪+27718693002‬", "Hi Mike, can you join us for dinner tonight?");
        String expected = "00:0:HITONIGHT";
        assertEquals(expected, m.getMessageHash());
    }

    @Test
    public void testMessageIdGenerated() {
        String id = Message.generateMessageId();
        assertNotNull(id);
        assertEquals(10, id.length());
        assertTrue(id.matches("\\d{10}"));
    }

 @Test
    public void testPerformActionVariants() {
        Message m1 = new Message("0012345678", 0, "‪+27718693002‬", "Msg");
        assertEquals("Message successfully sent", m1.performAction(0));
        assertEquals(Message.Status.SENT, m1.getStatus());

        Message m2 = new Message("0012345679", 1, "‪+27718693002‬", "Msg2");
        assertEquals("Press 0 to delete message.", m2.performAction(1));
        assertEquals(Message.Status.DISREGARDED, m2.getStatus());

        Message m3 = new Message("0012345680", 2, "‪+27718693002‬", "Msg3");
        assertEquals("Message successfully stored.", m3.performAction(2));
        assertEquals(Message.Status.STORED, m3.getStatus());
    }
    
}
    