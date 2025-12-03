/**

@file Gymmanager.java
@brief This file serves as a demonstration file for the Gymmanager class.
@details This file contains the implementation of the Gymmanager class, which provides various mathematical operations.
*/

/**

@package com.bera.gymmanager
@brief The com.bera.gymmanager package contains all the classes and files related to the Gymmanager App.
*/
package com.bera.gymmanager;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**

@class Gymmanager
@brief This class represents a Gymmanager that performs mathematical operations.
@details The Gymmanager class provides methods to perform mathematical operations such as addition, subtraction, multiplication, and division. It also supports logging functionality using the logger object.
@author ugur.coruh
*/
public class Gymmanager {
	private Scanner scanner;
	private PrintStream out;
	
	public Gymmanager(InputStream in, PrintStream out) {
	    this.scanner = new Scanner(in);
	    this.out = out;
	  }
	
	private void take_enter_input() throws IOException {
	    System.in.read();
	  }
	
	public void clearScreen() throws InterruptedException, IOException {
	    String operatingSystem = System.getProperty("os.name");
	    if (operatingSystem.contains("Windows")) {
	      new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();} else out.print("\033[H\033[2J"); out.flush();
	  }
	
	
	public boolean mainMenu() throws IOException, InterruptedException {
        boolean isRunning = true;
        while (isRunning) {
            clearScreen();
            out.print("1. Catalog Search\n");
            out.print("2. Reservation And Renewal\n");
            out.print("3. Event And Workshop Schedule\n");
            out.print("4. Library Information\n");
            out.print("5. Exit\n");
            out.print("Enter your choice (1-5):");
            if (!scanner.hasNextInt()) {
                out.print("Invalid choice. Please enter a number.\n");
                take_enter_input();
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    out.print("Catalog Search");
                    take_enter_input();
                    break;
                case 2:
                	out.print("Reservation And Renewal");
                    take_enter_input();
                    break;
                case 3:
                	out.print("Event And Workshop Schedule");
                    take_enter_input();
                    break;
                case 4:
                	out.print("Library Information");
                    take_enter_input();
                    break;
                case 5:
                    return false;
                default:
                    out.print("Invalid choice. Please try again.\n");
                    take_enter_input();
                    break;
            }
        }
        return true;
    }
}
