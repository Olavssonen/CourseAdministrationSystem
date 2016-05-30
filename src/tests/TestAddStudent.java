package tests;




import java.util.Arrays;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

/**
 * test class for testing if
 * student was added to the array
 * @author wic003, kba006
 *
 */
public class TestAddStudent {
	private String fName;
	private String lName;
	private Data data;
	private SQLCommunicator com;

	/**
	 * Set up the necessary parts of the test
	 * @throws Exception
	 */
	@Before
	public void setUp() throws Exception {
		fName = "Ola";
		lName = "Nordmann";
		com = new SQLCommunicator();
		data = new Data(com);
		
		
	}

	/**
	 * Adds "Ola Nordmann" to the array.
	 * Checks if he is there.
	 */
	@Test
	public void test() {
		data.addStudent(fName, lName);
		equals(Arrays.asList("fname"+"lname")); 
		
	
	}
	
	/**
	 * Resets the data and com values to null
	 */
	@After
	public void deleter() {
		data = null;
		com = null;

}
}

