package tests;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

/**
 * numberToLetterTest
 * Test class testing the number to letter converter.
 * @author wic003, kba006
 *
 */
public class NumberToLetterTest {
	
	private Data data;
	private SQLCommunicator com;

	/**
	 * setUp. Sets up the necessary parts of the test.
	 * @throws Exception
	 */
	@Before
	public void setUp() throws Exception {
	com = new SQLCommunicator();
	data = new Data(com);	
	}

	/**
	 * test. 
	 * Calls the numberToLetterGrade method
	 * for each of the grades, A, B, C, D, E and F.
	 * The parameter value for the methods
	 * should result in a successful test.
	 */
	@Test
	public void test() {
		
		String actualResult1 = data.numberToLetterGrade(1);
		String expectedResult1 = "F";
		assertEquals(expectedResult1, actualResult1);
		
		String actualResult2 = data.numberToLetterGrade(2);
		String expectedResult2 = "E";
		assertEquals(expectedResult2, actualResult2);
		
		String actualResult3 = data.numberToLetterGrade(3);
		String expectedResult3 = "D";
		assertEquals(expectedResult3, actualResult3);
		
		String actualResult4 = data.numberToLetterGrade(4);
		String expectedResult4 = "C";
		assertEquals(expectedResult4, actualResult4);
		
		String actualResult5 = data.numberToLetterGrade(5);
		String expectedResult5 = "B";
		assertEquals(expectedResult5, actualResult5);
		
		String actualResult6 = data.numberToLetterGrade(6);
		String expectedResult6 = "A";
		assertEquals(expectedResult6, actualResult6);
		}
		
	

	/**
	 * deleter method.
	 * Resets the data and com values to null.
	 */
	@After
	public void deleter() {
		data = null;
		com = null;

	}
}
