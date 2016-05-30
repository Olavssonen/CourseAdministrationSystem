package tests;


import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

/**
 * Tests the connection to the database
 * @author wic003, kba006
 *
 */
public class ConnectionTest {
	
	private SQLCommunicator com;

	/**
	 * Setup the necessary parts of the test
	 * @throws Exception
	 */
	@Before
	public void setUp() throws Exception {
		com = new SQLCommunicator();
	}

	/**
	 * Tests the connection to the database.
	 * Upon initializing the SQLCommunicator,
	 * the application should return "Oppkobling OK."
	 * to signalize that the program is connected
	 * to the database. 
	 */
	@Test
	public void test() {
		ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        com = new SQLCommunicator();
        
        String expectedOutput = "Oppkobling OK.";
        
        equals(outContent.toString().contains(expectedOutput));
		
	}
	/**
	 * deleter.
	 * Resets the com value to null
	 */
    @After
    public void deleter() {
    	com = null;
    }
	}

