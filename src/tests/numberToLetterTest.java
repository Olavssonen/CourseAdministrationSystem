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
public class numberToLetterTest {
	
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
	 * with 5 as a parameter value. This should turn 
	 * out to be the grade "B". 
	 */
	@Test
	public void test() {
		
		String actualResult = data.numberToLetterGrade(5);
		String expectedResult = "B";
		assertEquals(expectedResult, actualResult);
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
