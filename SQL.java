import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 
 * All database connectivity should be handled from within here.
 *
 */
public class SQL {
	
	private static PreparedStatement ps;
	
    /**
     * Queries the database and prints the results.
     * 
     * @param conn a connection object
     * @param sql a SQL statement that returns rows:
     * 		this query is written with the Statement class, typically 
     * 		used for static SQL SELECT statements.
     */
    public static void sqlQuery(Connection conn, String sql){
        try {
        	Statement stmt = conn.createStatement();
        	ResultSet rs = stmt.executeQuery(sql);
        	ResultSetMetaData rsmd = rs.getMetaData();
        	int columnCount = rsmd.getColumnCount();
        	for (int i = 1; i <= columnCount; i++) {
        		String value = rsmd.getColumnName(i);
        		System.out.print(value);
        		if (i < columnCount) System.out.print(",  ");
        	}
			System.out.print("\n");
        	while (rs.next()) {
        		for (int i = 1; i <= columnCount; i++) {
        			String columnValue = rs.getString(i);
            		System.out.print(columnValue);
            		if (i < columnCount) System.out.print(",  ");
        		}
    			System.out.print("\n");
        	}
        	rs.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    
    /**
     * Queries the database and prints the results.
     * 
     * @param conn a connection object
     * @param sql a SQL statement that returns rows:
     * 		this query is written with the PrepareStatement class, typically 
     * 		used for dynamic SQL SELECT statements.
     */
    public static void sqlQuery(Connection conn, PreparedStatement sql){
        try {
        	ResultSet rs = sql.executeQuery();
        	ResultSetMetaData rsmd = rs.getMetaData();
        	int columnCount = rsmd.getColumnCount();
        	for (int i = 1; i <= columnCount; i++) {
        		String value = rsmd.getColumnName(i);
        		System.out.print(value);
        		if (i < columnCount) System.out.print(",  ");
        	}
			System.out.print("\n");
        	while (rs.next()) {
        		for (int i = 1; i <= columnCount; i++) {
        			String columnValue = rs.getString(i);
            		System.out.print(columnValue);
            		if (i < columnCount) System.out.print(",  ");
        		}
    			System.out.print("\n");
        	}
        	rs.close();
        	ps.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    public static void ps_AddWarehouse1(String sql, String warehouseID, String address, String storageCapacity, String droneCapacity) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.setString(1, warehouseID);
			ps.setString(2, address);
			ps.setString(3, storageCapacity);
			ps.setString(4, droneCapacity);
			ps.executeUpdate();
			
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		}
    
    public static void ps_AddWarehouse2(String sql, String address, String city, String phone, String managerName) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.setString(1, address);
			ps.setString(2, city);
			ps.setString(3, phone);
			ps.setString(4, managerName);
			ps.executeUpdate();
			
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
    }
		
	public static void ps_ReportRentingCheckouts(String sql, String userID) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.setString(1, userID);
			ps.executeUpdate();
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
		sqlQuery(FinalApp.conn, ps);
		
	}
	
	public static void ps_ReportPopularItem(String sql) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.executeUpdate();
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
		sqlQuery(FinalApp.conn, ps);
		
	}
	
	public static void ps_ReportPopularManu(String sql) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.executeUpdate();
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
		sqlQuery(FinalApp.conn, ps);
		
	}
	
	public static void ps_ReportItemsCheckedOut(String sql) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.executeUpdate();
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
		sqlQuery(FinalApp.conn, ps);
		
	}
	
	public static void ps_ReportEquipmentByType(String sql, String year) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.setString(1, year);
			ps.executeUpdate();
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
		sqlQuery(FinalApp.conn, ps);
		
	}
	
	public static void ps_SearchWarehouse(String sql, String warehouseID) {
		try {
			ps = FinalApp.conn.prepareStatement(sql);
			ps.setString(1, warehouseID);
			ps.executeUpdate();
		}
		catch (SQLException e){
			System.out.println(e.getMessage());
		}
		
		sqlQuery(FinalApp.conn, ps);
		
	}

	public static void ps_EditWarehouse(String sql, String rowToChange, String newValue, String warehouseID) {
    try {
        ps = FinalApp.conn.prepareStatement(sql);
        ps.setString(1, newValue); 
        ps.setString(2, warehouseID); 
        ps.executeUpdate();
        System.out.println("Record updated successfully.");
    } catch (SQLException e) {
        System.out.println("Error updating record: " + e.getMessage());
    }
}
	
	public static void ps_DeleteWarehouse(String sql, String warehouseID) {
    try {
        ps = FinalApp.conn.prepareStatement(sql);
        ps.setString(1, warehouseID);
        ps.executeUpdate();
        System.out.println("Record deleted successfully.");
    } catch (SQLException e) {
        System.out.println("Error deleting record: " + e.getMessage());
    }
}
	public static void ps_ReturnEquipment(String sql, String endDate, String rentalID) {
		try {
	        PreparedStatement pstmt = FinalApp.conn.prepareStatement(sql);
	        pstmt.setString(1, endDate);
	        pstmt.setString(2, rentalID); 
	        int rowsUpdated = pstmt.executeUpdate(); 
	        
	        if (rowsUpdated > 0) {
	            System.out.println("Thank you. Your return was processed successfully.");
	        } else {
	            System.out.println("Error: Rental ID not found. Please try again.");
	        }
	    } catch (SQLException e) {
	        System.out.println("An error occurred while processing the return: " + e.getMessage());
	    }
	}
	
	public static void ps_RentEquipment1(String sql, String Rental_ID, String User_ID, String Equipment_SN, String Start_date, String End_date) {
		try {
		ps = FinalApp.conn.prepareStatement(sql); 
		ps.setString(1, Rental_ID);
		ps.setString(2, User_ID);
		ps.setString(3, Equipment_SN);
		ps.setString(4, Start_date);
		ps.setString(5, End_date);
		ps.executeUpdate(); 
	} catch (SQLException e) {
        System.out.println("Error with rental: try renting another product! " + e.getMessage());
	}
	}

public static void ps_RentEquipment2(String sql, String Equipment_SN) {
	try {
	ps = FinalApp.conn.prepareStatement(sql); 
	ps.setString(1, Equipment_SN);
	ps.setString(2, Equipment_SN);
	ps.executeUpdate(); 
} catch (SQLException e) {
    System.out.println("Error with rental: try renting another product! " + e.getMessage());
}
}

public static void ps_RentEquipment3(String sql, String Equipment_SN, String Start_date, String End_date) {
	try {
	ps = FinalApp.conn.prepareStatement(sql); 
	ps.setString(1, Equipment_SN);
	ps.setString(2, Start_date);
	ps.setString(3, End_date);
	ps.executeUpdate(); 
	System.out.println("Rental processed! Enjoy your new product!");
} catch (SQLException e) {
    System.out.println("Error with rental: try renting another product! " + e.getMessage());
}
}

public static void ps_DeliverEquipment01(String sql, String rentalID) {
	try {
        PreparedStatement pstmt = FinalApp.conn.prepareStatement(sql);
        pstmt.setString(1, rentalID); 
        int rowsUpdated = pstmt.executeUpdate(); 
        
        if (rowsUpdated > 0) {
            System.out.println("Equipment Status Updated.");
        } else {
            System.out.println("Error: Rental ID not found. Please try again.");
        }
    } catch (SQLException e) {
        System.out.println("An error occurred while processing the delivery: " + e.getMessage());
    }
}

public static void ps_DeliverEquipment02(String sql, String rentalID) {
	try {
        PreparedStatement pstmt = FinalApp.conn.prepareStatement(sql);
        pstmt.setString(1, rentalID); 
        int rowsUpdated = pstmt.executeUpdate(); 
        
        if (rowsUpdated > 0) {
        	System.out.println("Drone Status Updated.");
        	System.out.println("Thank you. Your delivery was processed successfully.");
        	System.out.println();
        } else {
            System.out.println("Error: Rental ID not found. Please try again.");
        }
    } catch (SQLException e) {
        System.out.println("An error occurred while processing the delivery: " + e.getMessage());
    }
}

public static void ps_PickupEquipment01(String sql, String rentalID) {
	try {
        PreparedStatement pstmt = FinalApp.conn.prepareStatement(sql);
        pstmt.setString(1, rentalID); 
        int rowsUpdated = pstmt.executeUpdate(); 
        
        if (rowsUpdated > 0) {
            System.out.println("Equipment Status Updated.");
        } else {
            System.out.println("Error: Rental ID not found. Please try again.");
        }
    } catch (SQLException e) {
        System.out.println("An error occurred while processing the delivery: " + e.getMessage());
    }
}

public static void ps_PickupEquipment02(String sql, String rentalID) {
	try {
        PreparedStatement pstmt = FinalApp.conn.prepareStatement(sql);
        pstmt.setString(1, rentalID); 
        int rowsUpdated = pstmt.executeUpdate(); 
        
        if (rowsUpdated > 0) {
        	System.out.println("Drone Status Updated.");
        	System.out.println("Thank you. Your pickup was processed successfully.");
        	System.out.println();
        } else {
            System.out.println("Error: Rental ID not found. Please try again.");
        }
    } catch (SQLException e) {
        System.out.println("An error occurred while processing the delivery: " + e.getMessage());
    }
}

}

	

