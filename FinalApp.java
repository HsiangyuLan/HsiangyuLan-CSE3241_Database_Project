
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.*;

/**
 * Java prototype application for CSE 3241 Checkpoint 04
 *
 * @author Hsiangyu Lan, Ja'lyn Jones, Kishan Patel
 *
 */
public class FinalApp {
	
    private FinalApp() {
    }
    
    private static String DATABASE = "FinalProjectDatabase.db";
	
	public static Connection conn = null;
	
    /**
     * Connects to the database if it exists, creates it if it does not, and returns the connection object.
     * 
     * @param databaseFileName the database file name
     * @return a connection object to the designated database
     */
    public static Connection initializeDB(String databaseFileName) {
    	/**
    	 * The "Connection String" or "Connection URL".
    	 * 
    	 * "jdbc:sqlite:" is the "subprotocol".
    	 * (If this were a SQL Server database it would be "jdbc:sqlserver:".)
    	 */
        String url = "jdbc:sqlite:" + databaseFileName;
        Connection conn = null; // If you create this variable inside the Try block it will be out of scope
        try {
            conn = DriverManager.getConnection(url);
            if (conn != null) {
            	// Provides some positive assurance the connection and/or creation was successful.
                DatabaseMetaData meta = conn.getMetaData();
                System.out.println("The driver name is " + meta.getDriverName());
                System.out.println("The connection to the database was successful.");
            } else {
            	// Provides some feedback in case the connection failed but did not throw an exception.
            	System.out.println("Null Connection");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("There was a problem connecting to the database.");
        }
        return conn;
    }
    
    /**
     * Prints Main Menu text/UI
     */
    
    public static void printMainMenu () {
    	
    	System.out.println("MAIN MENU");
		System.out.println("A - Add");
		System.out.println("E - Edit");
		System.out.println("D - Delete");
		System.out.println("S - Search");
		System.out.println();
		System.out.println("R - Rent");
		System.out.println("T - Return");
		System.out.println("L - Delivery");
		System.out.println("U - Pickup");
		System.out.println();
		System.out.println("P - Reports");
		System.out.println();
		System.out.println("X - Exit program");
		System.out.println();
		System.out.print("Enter option: ");
    	
    }
    
    /**
     * Print out list of options for user to pick from when select sub-menu item 
     * (add, delete, search) and prompt user for input to complete action
     */
    public static String printSubMenu(Scanner in) {
    	//Print available tables to edit
    	System.out.println("W - WAREHOUSE_1 & WAREHOUSE_2");
    	
    	//Print option to return to main menu
    	System.out.println("M - Return to Main Menu");
    	
    	//Prompt user for option
    	System.out.println();
		System.out.print("Enter option: ");
		String input = in.nextLine();
		return input;
    }
    
    /**
     * Print out list of options for user to pick from when select sub-menu item 
     * (edit) and prompt user for input to complete action
     */
    public static String printSubMenuAlt(Scanner in) {
    	//Print available tables to edit
    	System.out.println("W - WAREHOUSE_1");
    	
    	//Print option to return to main menu
    	System.out.println("M - Return to Main Menu");
    	
    	//Prompt user for option
    	System.out.println();
		System.out.print("Enter option: ");
		String input = in.nextLine();
		return input;
    }
    
    /**
     * Prompts the user for which relation to add to and the attributes to add
     * and inserts the inputed information into the specified relation 
     * and provides a confirmation message.
     */
    public static void add(Scanner in) {
    	
    	//Print table names for user to pick from
    	System.out.println();
    	System.out.println("ADD RECORD");
    	String input = printSubMenu(in);
    	
		//If user did not select to return to main menu
		while (!input.equals("M")) {
			
			//Prompt user for data to add
	    	System.out.println("Input Warehouse ID: " );
	    	String warehouseID = in.nextLine();
	    	System.out.println("Input address: " );
	    	String address = in.nextLine();
	    	System.out.println("Input city: " );
	    	String city = in.nextLine();
	    	System.out.println("Input phone number: " );
	    	String phone = in.nextLine();
	    	System.out.println("Input manager's name: " );
	    	String managerName = in.nextLine();
	    	System.out.println("Input storage capacity: " );
	    	String storageCapacity = in.nextLine();
	    	System.out.println("Input drone capacity: " );
	    	String droneCapacity = in.nextLine();
	    	
	    	//adding data to respective warehouse tables 
	    	String sql1 = "INSERT INTO WAREHOUSE_1 (WarehouseID, Address, Equipment_capacity, Drone_capacity) VALUES (?, ?, ?, ?)"; 
	    	String sql2 = "INSERT INTO WAREHOUSE_2 (Address, City, Phone, Manager_name) VALUES (?, ?, ?, ?)"; 
	    	SQL.ps_AddWarehouse1(sql1, warehouseID, address, storageCapacity, droneCapacity);
	    	SQL.ps_AddWarehouse2(sql2, address, city, phone, managerName);
	    	System.out.println("Data inserted for warehouse " + warehouseID + "\n");
	    	
	    	//Print table names for user to pick from
	    	System.out.println();
	    	System.out.println("ADD RECORD");
	    	input = printSubMenu(in);
	    	}
	    	
		}
    
    /**
     * Prompts the user for which relation and tuple to edit, which attributes to edit,
     * inserts the inputed information into the specified relation 
     * and provides a confirmation message.
     */
    public static void edit (Scanner in) {
    	
    	//Print relation names for user to pick from
    	System.out.println();
    	System.out.println("EDIT RECORD");
    	//Print remaining options and get user input
    	String input = printSubMenuAlt(in);
		
		//If user did not select to return to main menu
		while (!input.equals("M")) {
			System.out.println("Enter Warehouse ID to edit for or 'M' to Main Menu: ");
			String warehouseID = in.nextLine();
			System.out.println("Enter the row you want to edit (Address, Equipment_capacity, Drone_capacity): ");
			String rowToChange = in.nextLine();
			System.out.println("Enter the new value: ");
			String newVal = in.nextLine();
			
			String sql1 = "UPDATE WAREHOUSE_1 set " + rowToChange + "= ? where WarehouseID = ?";
			SQL.ps_EditWarehouse(sql1, rowToChange, newVal, warehouseID);
			
			//Print relation names for user to pick from
	    	System.out.println();
	    	System.out.println("EDIT RECORD");
	    	//Print remaining options and get user input
	    	input = printSubMenu(in);
			}
		}
    
    /**
     * Prompts the user for which relation to delete a tuple from, primary key for tuple,
     * confirms the tuple to be deleted, deletes it, and provides a confirmation message.
     */
    public static void delete (Scanner in) {

    	//Print relation names for user to pick from
    	System.out.println();
    	System.out.println("DELETE RECORD");
    	//Print remaining options and get user input
    	String input = printSubMenu(in);

		//If user did not select to return to main menu
		while (!input.equals("M")) {
			
			System.out.println("Enter Warehouse ID to delete record of or 'M' to Main Menu: ");
			String warehouseID = in.nextLine();
			
			String sql1 = "DELETE FROM Warehouse_1 WHERE WarehouseID = ?";
			SQL.ps_DeleteWarehouse(sql1, warehouseID);
			
			//Print relation names for user to pick from
	    	System.out.println();
	    	System.out.println("DELETE RECORD");
	    	//Print remaining options and get user input
	    	input = printSubMenu(in);
		}
    }
    
    /**
     * Prompts the user for value to search for and looks in each relation 
     * and stops when found or nothing left to search. 
     * Tells the user in which relation the value was found.
     */
    public static void search (Scanner in) {
    	
    	//Print relation names for user to pick from
    	System.out.println();
    	
    	//Request Warehouse ID to search for
    	System.out.println("Enter Warehouse ID to search for or 'M' to Main Menu: ");
		String warehouseID = in.nextLine();
		
		//If user did not select to return to main menu
		while (!warehouseID.equals("M")) {

	    	String sql1 = "SELECT W.WarehouseID, W.Address, W.Equipment_capacity, W.Drone_capacity, H.City, H.Phone, H.Manager_name FROM WAREHOUSE_1 AS W JOIN WAREHOUSE_2 AS H ON W.Address = H.Address WHERE WarehouseID = ?";
	    	SQL.ps_SearchWarehouse(sql1, warehouseID);
	    	System.out.println();
	    	System.out.println("Enter Warehouse ID to search for or 'M' to Main Menu:  ");
			warehouseID = in.nextLine();

			}
		}
    
    /**
     * Handles the functionality for the rent, return, delivery, and pickup options
     */
    public static void service(Scanner in, String option) {
    	
    	//Go to matching case/complete option based on user input
		switch(option) {
		case "R":
			System.out.println("Please provide the following information for your rental: ");
			System.out.print("Rental ID: ");
			String Rental_ID = in.nextLine();
			System.out.print("User ID: ");
			String User_ID = in.nextLine();
			System.out.print("Equipment SN: ");
			String Equipment_SN = in.nextLine();
			System.out.print("Start Date: ");
			String Start_date = in.nextLine();
			System.out.print("End Date: ");
			String End_date = in.nextLine();

			
			String SQL1 = "INSERT INTO RENTALS_1(Rental_ID, User_ID, Equipment_SN, Drone_SN, Start_date, End_date) " +
                    "VALUES (?, ?, ?, (SELECT Dserial_number FROM DRONES_1 WHERE STATUS = 1 ORDER BY RANDOM() LIMIT 1), ?, ?)";
			String SQL2 = "INSERT INTO RENTALS_2(Equipment_SN, Item_fee) " +
				    "SELECT ?, ABS(RANDOM()) % (20 - 5) + 5 " +
				    "WHERE NOT EXISTS (SELECT 1 FROM RENTALS_2 WHERE Equipment_SN = ?)";
			String SQL3 =  "INSERT INTO RENTALS_3(Equipment_SN, Start_date, End_date, Per_day_cost) " +
                    "VALUES (?, ?, ?, ROUND(0.5 - RANDOM() / CAST(-9223372036854775808 AS REAL) / 2, 2))";
			
			try {
				conn.setAutoCommit(false);
				SQL.ps_RentEquipment1(SQL1, Rental_ID, User_ID, Equipment_SN, Start_date, End_date);
				SQL.ps_RentEquipment2(SQL2, Equipment_SN);
				SQL.ps_RentEquipment3(SQL3, Equipment_SN, Start_date, End_date);
				conn.commit();
			}
			catch (SQLException e) {
				try {
					conn.rollback();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		
			break;
			
		case "T":
			System.out.println("Please provide the following information for your return: ");
			System.out.print("Rental ID: ");
			String rentalID = in.nextLine();
			System.out.print("End Date (YYYY-MM-DD): ");
			String endDate = in.nextLine();
			String sql = "UPDATE RENTALS_1 SET End_date = ? WHERE Rental_ID = ?";
			SQL.ps_ReturnEquipment(sql, endDate, rentalID);
		    break;
			
		case "L":
			System.out.println("Please provide the following information for your delivery: ");
			System.out.print("Rental ID: " );
			String rentalIDDeliver = in.nextLine();
			
			String deliverSQL01 = "UPDATE EQUIPMENT_1 SET Status = FALSE WHERE Eserial_number IN (SELECT Equipment_SN FROM RENTALS_1 WHERE Rental_ID = ?);";
			SQL.ps_DeliverEquipment01(deliverSQL01, rentalIDDeliver);
			
			String deliverSQL02 = "UPDATE DRONES_1 SET Status = FALSE WHERE Dserial_number IN (SELECT Drone_SN FROM RENTALS_1 WHERE Rental_ID = ?);";
			SQL.ps_DeliverEquipment02(deliverSQL02, rentalIDDeliver);
			
			break;
			
		case "U":
			System.out.println("Please provide the following information for your pickup: ");
			System.out.print("Rental ID: ");
			String rentalIDPickup = in.nextLine();
			
			String pickupSQL01 = "UPDATE EQUIPMENT_1 SET Status = TRUE WHERE Eserial_number IN (SELECT Equipment_SN FROM RENTALS_1 WHERE Rental_ID = ?);";
			SQL.ps_DeliverEquipment01(pickupSQL01, rentalIDPickup);
			
			String pickupSQL02 = "UPDATE DRONES_1 SET Status = TRUE WHERE Dserial_number IN (SELECT Drone_SN FROM RENTALS_1 WHERE Rental_ID = ?);";
			SQL.ps_DeliverEquipment02(pickupSQL02, rentalIDPickup);
			
			break;
		}
    	
    }
    
    /**
     * Prints available report options, prompts user for input needed for specified
     * report, prints results of report.
     * 
     */
    public static void reports(Scanner in) {
    	
    	//Print sub-menu for reports
    	System.out.println("REPORTS");
		System.out.println("R - Renting Checkouts");
		System.out.println("I - Popular Item");
		System.out.println("U - Popular Manufacturer");
		System.out.println();
		System.out.println("D - Popular Drone");
		System.out.println("C - Items Checked Out"); 
		System.out.println("E - Equipment by Type");
		System.out.println();
		System.out.println("M - Return to Main Menu");
		System.out.println();
		System.out.print("Enter option: ");
		
		//Get user selection of option
		String input = in.nextLine();
				
		//While user has not selected option to quit program...
		while (!input.equals("M")) {
        		
			//...Go to matching case/complete option based on user input
    		switch(input) {
    		case "R":
    			//Prepare query
    			String reportR = "SELECT E.Description AS Equipment_Description, R.Start_date AS Checkout_Date "
    					+ "FROM RENTALS_1 R JOIN EQUIPMENT_1 E ON R.Equipment_SN = E.Eserial_number "
    					+ "WHERE R.User_ID = ?";
    			
    			//Prompt for input
    			System.out.print("Enter User ID: ");
    			String userID = in.nextLine();
    			
    			//Run query
    			SQL.ps_ReportRentingCheckouts(reportR, userID);
    			
    			break;
    			
    		case "I":
    			//Prepare query
    			String reportI = "SELECT E.Eserial_number, E.Description , "
    					+ "SUM(julianday(R.End_date) - julianday(R.Start_date)) AS Days_Rented, "
    					+ "COUNT(R.Rental_ID) AS Times_Rented "
    					+ "FROM RENTALS_1 AS R JOIN EQUIPMENT_1 AS E ON R.Equipment_SN = E.Eserial_number "
    					+ "GROUP BY E.Eserial_number "
    					+ "ORDER BY SUM(julianday(R.End_date) - julianday(R.Start_date)) DESC "
    					+ "LIMIT 1;";
    			
    			//Run query
    			SQL.ps_ReportPopularItem(reportI);
    			break;
    			
    		case "U":
    			//Prepare query
    			String reportU = "SELECT M.Name, COUNT(R.Rental_ID) AS Rented_Item_Count, "
    					+ "SUM(julianday(R.End_date) - julianday(R.Start_date)) AS Days_Rented "
    					+ "FROM RENTALS_1 AS R JOIN EQUIPMENT_1 AS E ON R.Equipment_SN = E.Eserial_number "
    					+ "JOIN MANUFACTURER AS M ON E.Manufacturer = M.Name "
    					+ "GROUP BY M.Name "
    					+ "ORDER BY Rented_Item_Count DESC "
    					+ "LIMIT 1;";
    			
    			//Run query
    			SQL.ps_ReportPopularManu(reportU);
    			break;
    			
    		case "D":
    			//Prepare query
    			String reportD = "SELECT D.Dserial_number, SUM(D.Miles_Flown) AS Total_Miles_Flown "
    					+ "FROM DRONES_1 AS D JOIN RENTALS_1 AS R ON D.Dserial_number = R.Drone_SN "
    					+ "GROUP BY D.Dserial_number "
    					+ "ORDER BY COUNT(R.Rental_ID) DESC "
    					+ "LIMIT 1;";
    			
    			//Run query
    			SQL.ps_ReportPopularManu(reportD);
    			break;
    			
    		case "C":
    			//Prepare query
    			String reportC = "SELECT CM.User_ID, COUNT(R.Equipment_SN) AS TotalItems "
    					+ "FROM RENTALS_1 AS R JOIN COMMUNITY_MEMBER1 AS CM ON R.User_ID = CM.User_ID "
    					+ "GROUP BY CM.User_ID "
    					+ "ORDER BY TotalItems DESC "
    					+ "LIMIT 1;";
    			
    			//Run query
    			SQL.ps_ReportItemsCheckedOut(reportC);
    			break;
    			
    		case "E":
    			//Prepare query
    			String reportE = "SELECT EQUIPMENT_1.Description, EQUIPMENT_1.Type "
    					+ "FROM EQUIPMENT_1 JOIN EQUIPMENT_2 ON EQUIPMENT_1.Model = EQUIPMENT_2.Model "
    					+ "WHERE EQUIPMENT_2.Year > ?;";
    			
    			//Prompt for input
    			System.out.print("Enter Year: ");
    			String year = in.nextLine();
    			
    			//Run query
    			SQL.ps_ReportEquipmentByType(reportE, year);
    			break;
    		}
    		
    		//Print sub-menu for reports
        	System.out.println("REPORTS");
    		System.out.println("R - Renting Checkouts");
    		System.out.println("I - Popular Item");
    		System.out.println("U - Popular Manufacturer");
    		System.out.println();
    		System.out.println("D - Popular Drone");
    		System.out.println("C - Items Checked Out");
    		System.out.println("E - Equipment by Type");
    		System.out.println();
    		System.out.println("M - Return to Main Menu");
    		System.out.println();
    		System.out.print("Enter option: ");
    		
    		//Get user selection of option
    		input = in.nextLine();
		}
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
    	//Open stream for input from console
    	conn = initializeDB(DATABASE);
    	Scanner in = new Scanner(System.in);
    	
    	//Initialize user input variable
    	String input = "";
    	
    	//Print main menu
    	printMainMenu();
		
		//Get user selection of option
		input = in.nextLine();
		
		//While user has not selected option to quit program...
		while (!input.equals("X")) {
        		
			//...Go to matching case/complete option based on user input
    		switch(input) {
    		case "A":
    			add(in);
    			break;
    			
    		case "E":
    			edit(in);
    			break;
    			
    		case "D":
    			delete(in);
    			break;
    			
    		case "S":
    			search(in);
    			break;
    			
    		case "R":
    			service(in, input);
    			break;
    			
    		case "T":
    			service(in, input);
    			break;
    			
    		case "L":
    			service(in, input);
    			break;
    			
    		case "U":
    			service(in, input);
    			break;
    		
    		case "P":
    			reports(in);
    			break;
    		}
    		
    		//Once option has been completed, return to main menu
    		printMainMenu();
    		
    		//Prompt for user input
    		input = in.nextLine();
    		
    	}
   
        //Close input stream
        in.close();
        try {
			conn.close();
		} catch (SQLException e) {
			System.err.println(e.getMessage());
		}
    }
}
