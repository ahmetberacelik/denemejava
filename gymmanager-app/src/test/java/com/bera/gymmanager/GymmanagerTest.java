/**

@file GymmanagerTest.java
@brief This file contains the test cases for the Gymmanager class.
@details This file includes test methods to validate the functionality of the Gymmanager class. It uses JUnit for unit testing.
*/
package com.bera.gymmanager;

import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import com.bera.gymmanager.Gymmanager;

/**

@class GymmanagerTest
@brief This class represents the test class for the Gymmanager class.
@details The GymmanagerTest class provides test methods to verify the behavior of the Gymmanager class. It includes test methods for addition, subtraction, multiplication, and division operations.
@author ugur.coruh
*/
public class GymmanagerTest {
	private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
	private final PrintStream originalOut = System.out;
	private final InputStream originalIn = System.in;
	private Gymmanager gymmanager;

  @Before
  public void setUp() throws Exception {
    System.setOut(new PrintStream(outContent));
  }

  @After
  public void restoreStreams() {
    System.setOut(originalOut);
    System.setIn(originalIn);
  }

  @Test
  public void MainMenuTest() throws IOException, InterruptedException, ClassNotFoundException {
    ByteArrayInputStream inContent = new ByteArrayInputStream("1\n\n5\n".getBytes());
    System.setIn(inContent);

    gymmanager = new Gymmanager(System.in, System.out);
    boolean result = gymmanager.mainMenu();

    Assert.assertFalse(result);

  }

}
