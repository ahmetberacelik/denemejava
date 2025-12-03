/**

@file GymmanagerApp.java
@brief This file serves as the main application file for the Gymmanager App.
@details This file contains the entry point of the application, which is the main method. It initializes the necessary components and executes the Gymmanager App.
*/
/**

@package com.bera.gymmanager
@brief The com.bera.gymmanager package contains all the classes and files related to the Gymmanager App.
*/
package com.bera.gymmanager;

import java.io.IOException;

/**
 *
 * @class GymmanagerApp
 * @brief This class represents the main application class for the Gymmanager
 *        App.
 * @details The GymmanagerApp class provides the entry point for the Gymmanager
 *          App. It initializes the necessary components, performs calculations,
 *          and handles exceptions.
 * @author ugur.coruh
 */
public class GymmanagerApp {
	public static void main(String[] args) throws IOException, InterruptedException {
		Gymmanager gymmanager = new Gymmanager(System.in, System.out);
		gymmanager.mainMenu();
	  }
	
}
