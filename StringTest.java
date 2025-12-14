/*
* Class: CMSC201
* Instructor: Ashique Taneveer
* Description: Tests the length, charAt, substring, and indexOf methods of the java.lang.String class.
* Due: XX/XX/25
* I pledge that I have completed the programming assignment independently.
I have not copied the code from a student or any source.
I have not given my code to any student.
Print your Name here: Fernando Benitez-Diaz
*/
package Project_6;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class StringTest {
	String message;
	String message2;
	@Before
	  public void setUp() throws Exception {
	    message = "HELLO";
	    message2 = "HOW ARE YOU DOING";
	  }
	
	@Test
	public void testLength() {
		assertEquals(5, message.length());
		assertEquals(17, message2.length());
	}
	@Test
	public void testCharAt() {
		assertEquals('L', message.charAt(2));
		assertEquals(' ', message2.charAt(3));
	}
	@Test
	public void testSubstring() {
		assertEquals("LLO", message.substring(2));
		assertEquals(" ARE YOU DOING", message2.substring(3));
	}
	@Test
	public void testIndexOf() {
		assertEquals(2, message.indexOf("LLO"));
		assertEquals(3, message2.indexOf(" ARE YOU DOING"));
	}

}
