/*
* Class: CMSC201
* Instructor: Ashique Taneveer
* Description: Tests the isPrime method of the PrimeNumberMethod class.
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

public class PrimeNumberMethodTest {
	
	@Test
	public void testIsPrime() {
		assertEquals(true, PrimeNumberMethod.isPrime(7));
		assertEquals(false, PrimeNumberMethod.isPrime(21));
		assertEquals(true, PrimeNumberMethod.isPrime(5));
		assertEquals(false, PrimeNumberMethod.isPrime(9));
	}

}
