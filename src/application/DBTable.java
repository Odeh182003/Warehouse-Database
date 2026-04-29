package application;
//import static javafx.stage.Modality.NONE;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

import javafx.application.Application;
//import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
//import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
//import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
//import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;


public class DBTable  {
	private ArrayList<PurchaseReport> data;
    private ObservableList<PurchaseReport> dataList;
    TableColumn<PurchaseReport, Integer> idCol;
	private String dbURL;
	private String dbUsername ;
	private String dbPassword ;
	private String URL = "127.0.0.1";
	private String port = "3307";
	private String dbName = "storage_db";
	private Connection con;
    TextField avgtxt = new TextField();
    TextField totaltxt = new TextField();
    TextField highesttxt = new TextField();
    TextField lowesttxt ;
	Tab filteredtab = new Tab("Filtered Table");
    BorderPane pane = new BorderPane();
    String name, pass;
public DBTable(String name,String pass){
	this.name=name;
	this.pass=pass;
	  
      this.dbUsername = name; 
      this.dbPassword = pass;
	//if(name.equals(dbUsername) && pass.equals(dbPassword)) {
		data = new ArrayList<>();
		
		try {
			
			getData();
				
			//convert data from arraylist to observable arraylist
		    dataList = FXCollections.observableArrayList(data);

			//really bad method
		    tableView(pane);
		    calculateAndDisplayAverage();
		    calculateAndDisplayTotal();
		    printHighestPurchase();
		    printLowestPurchase();
		    displayFilteredPurchases();
	    	//pane.setBackground(Background.fill(Color.DARKBLUE));
			} catch (SQLException | ClassNotFoundException e) {
				e.printStackTrace();
			} //catch (ClassNotFoundException e) {
				//e.printStackTrace();
			//}
		
	}
	
	//}

	@SuppressWarnings("unchecked")
	private void tableView(BorderPane pane) {
		
	    TableView<PurchaseReport> myDataTable = new TableView<PurchaseReport>();
	   
	    

	    Label label = new Label("Purchase Table");
	    label.setFont(new Font("Arial", 20));
	    label.setTextFill(Color.BLUE);

	    myDataTable.setEditable(true);
	    myDataTable.setMaxHeight(200);
	    myDataTable.setMaxWidth(408);
       // TableColumn<Purchase, Maneger> topFiveManagerCol = new TableColumn<>("Manager");

        idCol  = new TableColumn<>("Purchase ID");
	    idCol.setMinWidth(100);
	    idCol.setCellValueFactory(new PropertyValueFactory<>("productid"));

	    TableColumn<PurchaseReport, Double> totalPriceCol = new TableColumn<>("Total Price");
	    totalPriceCol.setMinWidth(100);
	    totalPriceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
	    TableColumn<PurchaseReport, Integer> managerIdCol = new TableColumn<>("Manager ID");
	    managerIdCol.setMinWidth(100);
	    managerIdCol.setCellValueFactory(new PropertyValueFactory<>("managerId"));
	    TableColumn<PurchaseReport, Integer> quantityCol = new TableColumn<>("Quantity");
	    quantityCol.setMinWidth(100);
	    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

	    TableColumn<PurchaseReport, String> dateOfPurchaseCol = new TableColumn<>("Date of Purchase");
	    dateOfPurchaseCol.setMinWidth(150);
	    dateOfPurchaseCol.setCellValueFactory(new PropertyValueFactory<>("dateOfPurchase"));

	   
	    // Add these columns to your TableView
	    myDataTable.getColumns().addAll(quantityCol, dateOfPurchaseCol);

	   
             myDataTable.setItems(dataList);
            // topFiveTableView.getColumns().addAll(managerIdCol, idCol, totalPriceCol);
              myDataTable.getColumns().addAll(managerIdCol, idCol, totalPriceCol);
              myDataTable.setEditable(true);
              myDataTable.setMaxHeight(300);
              myDataTable.setMaxWidth(520);
            
              Label avglbl = new Label("Average total price:");
              avglbl.setTextFill(Color.WHITE);
              avglbl.setFont(Font.font(20));
              HBox hbox = new HBox(10);
              hbox.setAlignment(Pos.CENTER);
              hbox.getChildren().addAll(avglbl,avgtxt);
              Label totallbl = new Label("Total price of all purchase:");
              totallbl.setTextFill(Color.WHITE);
              totallbl.setFont(Font.font(20));
              HBox totalhbox = new HBox(10);
              totalhbox.setAlignment(Pos.CENTER);
              totalhbox.getChildren().addAll(totallbl,totaltxt);
              TabPane tpane = new TabPane();
      	    Tab tableTabe = new Tab("Purchase Table");
      		tableTabe.setContent(myDataTable);
      		Tab totalTab = new Tab("Total Purchases' Prices");
      		Tab avgTab = new Tab("Average Purchases' Prices");
      		totalTab.setContent(totalhbox);
      		avgTab.setContent(hbox);
        final VBox vbox = new VBox();
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(10, 0, 0, 10));
        vbox.setAlignment(Pos.CENTER);
       
        HBox highesthbox = new HBox(10);
        Label heighestlb = new Label("Height Purchase:");
        heighestlb.setTextFill(Color.WHITE);
        heighestlb.setFont(Font.font(15));
      //  highesttxt.setPrefRowCount(5);
        highesttxt.setPrefColumnCount(30);
       // lowesttxt.setPrefRowCount(0);
      //  lowesttxt.setPrefColumnCount(30);
        highesthbox.setAlignment(Pos.CENTER);
        highesthbox.getChildren().addAll(heighestlb,highesttxt);
        Tab highestTab = new Tab("Highest Purchase");
        highestTab.setContent(highesthbox);
        HBox lowestesthbox = new HBox(10);
        lowestesthbox.setAlignment(Pos.CENTER);
        lowesttxt = new TextField();
        Label lowestlb = new Label("Lowest Purchase:");
        lowestlb.setTextFill(Color.WHITE);
        lowestlb.setFont(Font.font(15));
        lowesttxt.setPrefColumnCount(30);
        lowestesthbox.getChildren().addAll(lowestlb,lowesttxt);
        Tab lowestTab = new Tab("Lowest Purchase");
        lowestTab.setContent(lowestesthbox);
        
  		tpane.getTabs().addAll(tableTabe,totalTab,avgTab,highestTab,lowestTab,filteredtab);
       // tpane.setStyle("-fx-background-color: darkblue;");
      //  pane.getChildren().add(tpane);
        pane.setCenter(tpane);
    	//pane.setBackground(Background.fill(Color.DARKBLUE));
    	//pane.setBorder(Border.stroke(Color.DARKBLUE));
     //   lowestTab.setStyle("-fx-background-color: darkblue;");
      //  lowestTab.getGraphic().setStyle("-fx-text-fill: white;");

		

	}
	private void getData() throws SQLException, ClassNotFoundException {
	    String SQL;

	    connectDB();
	 //   System.out.println("Connection established");

	    SQL = "SELECT p.managerId, p.id AS purchaseId, p.totalPrice, " +
	            "p2p.dateOfPurchase, p2p.quantity, p2p.productId AS productid " +
	            "FROM maneger m " +
	            "JOIN purchase p ON m.id = p.managerId " +
	            "JOIN product2purchase p2p ON p.id = p2p.purchaseId " +
	            "ORDER BY m.id";
	    Statement stmt = con.createStatement();
	    ResultSet rs = stmt.executeQuery(SQL);

	    while (rs.next()) {
	    	 int managerId = rs.getInt("managerId");
	         int purchaseId = rs.getInt("purchaseId");
	         double totalPrice = rs.getDouble("totalPrice");
	         String dateOfPurchase = rs.getString("dateOfPurchase");
	         int quantity = rs.getInt("quantity");
	         int productid = rs.getInt("productid");
	         PurchaseReport purchaseReport = new PurchaseReport(purchaseId, managerId, totalPrice, dateOfPurchase, quantity, productid);

	         data.add(purchaseReport);
	         }

	    rs.close();
	    stmt.close();
	    con.close();
	    //System.out.println("Connection closed" + data.size());
	}

	private void connectDB() throws  SQLException, ClassNotFoundException {//ClassNotFoundException
		
		dbURL = "jdbc:mysql://" + URL + ":" + port + "/" + dbName + "?verifyServerCertificate=false";
		Properties p = new Properties();
		p.setProperty("user", dbUsername);
		p.setProperty("password", dbPassword);
		p.setProperty("useSSL", "false");
		p.setProperty("autoReconnect", "true");
		Class.forName("com.mysql.jdbc.Driver");
	
		con = DriverManager.getConnection (dbURL, p);

	}


	public void ExecuteStatement(String SQL) throws SQLException {

		try {
			Statement stmt = con.createStatement();
			stmt.executeUpdate(SQL);
			stmt.close();
		
			 
		}
		catch(SQLException s) {
			s.printStackTrace();
			//System.out.println("SQL statement is not executed!");
			  
		}
		
		
	}
	 private void calculateAndDisplayAverage() {
	        // Calculate average totalPrice
		 double total = 0.0;
		 for(PurchaseReport reports : data) {
			 total += reports.getTotalPrice();
		 }
		 double average = data.isEmpty() ? 0.0 : total / data.size();
	      

		 avgtxt.setText(String.valueOf(average));
	    }
	 private void calculateAndDisplayTotal() {
	        // Calculate total of totalPrice
		 double total = 0.0;
		 for(PurchaseReport reports : data) {
			 total += reports.getTotalPrice();
		 }
	      

	        // Display totalTotalPrice in the totalTextField
	        totaltxt.setText(String.valueOf(total));
	    }
	
	// Method to find the highest purchase in the database and print the information
	 private void printHighestPurchase() throws SQLException, ClassNotFoundException {
		    connectDB();
		    String query = "SELECT * FROM purchase ORDER BY totalPrice DESC ";
		    try (Statement statement = con.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {
		        if (resultSet.next()) {
		            int managerId = resultSet.getInt("managerId");
		            int purchaseId = resultSet.getInt("id");
		            double totalPrice = resultSet.getDouble("totalPrice");

		            // Display information in highesttxt
		            highesttxt.setText(String.format("Highest Purchase: ID=%d, Manager ID=%d, Total Price=%.2f",
		                    purchaseId, managerId, totalPrice));
		        }
		    } finally {
		        con.close();
		    }
		}

		// Method to find the lowest purchase in the database and display the information in lowesttxt
		private void printLowestPurchase() throws SQLException, ClassNotFoundException {
		    connectDB();
		    String query = "SELECT * FROM purchase ORDER BY totalPrice ASC ";
		    try (Statement statement = con.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {
		        if (resultSet.next()) {
		            int managerId = resultSet.getInt("managerId");
		            int purchaseId = resultSet.getInt("id");
		            double totalPrice = resultSet.getDouble("totalPrice");

		            // Display information in lowesttxt
		            lowesttxt.setText(String.format("Lowest Purchase: ID=%d, Manager ID=%d, Total Price=%.2f",
		                    purchaseId, managerId, totalPrice));
		            
		        }
		    } finally {
		        con.close();
		    }
		}
		@SuppressWarnings("unchecked")
		private void displayFilteredPurchases() {
		    // Filter data based on the condition (dateOfPurchase > "1-1-2024")
		    List<PurchaseReport> filteredData = data.stream()
		            .filter(p -> p.getDateOfPurchase().compareTo("2024-01-01") > 0)
		            .collect(Collectors.toList());

		    // Convert filtered data to observable list
		    ObservableList<PurchaseReport> filteredList = FXCollections.observableArrayList(filteredData);

		    // Create a new TableView for filtered data
		    TableView<PurchaseReport> filteredTableView = new TableView<>();
		    filteredTableView.setEditable(true);

		    // Set up the columns similar to your existing TableView
		    TableColumn<PurchaseReport, Integer> idCol = new TableColumn<>("Purchase ID");
		    idCol.setMinWidth(100);
		    idCol.setCellValueFactory(new PropertyValueFactory<>("productid"));

		    TableColumn<PurchaseReport, Double> totalPriceCol = new TableColumn<>("Total Price");
		    totalPriceCol.setMinWidth(100);
		    totalPriceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

		    TableColumn<PurchaseReport, Integer> managerIdCol = new TableColumn<>("Manager ID");
		    managerIdCol.setMinWidth(100);
		    managerIdCol.setCellValueFactory(new PropertyValueFactory<>("managerId"));

		    TableColumn<PurchaseReport, Integer> quantityCol = new TableColumn<>("Quantity");
		    quantityCol.setMinWidth(100);
		    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

		    TableColumn<PurchaseReport, String> dateOfPurchaseCol = new TableColumn<>("Date of Purchase");
		    dateOfPurchaseCol.setMinWidth(150);
		    dateOfPurchaseCol.setCellValueFactory(new PropertyValueFactory<>("dateOfPurchase"));

		    // Add columns to the new TableView
		    filteredTableView.getColumns().addAll(idCol,quantityCol, dateOfPurchaseCol,totalPriceCol);

		    // Add data to the new TableView
		    filteredTableView.setItems(filteredList);
		    filteredtab.setContent(filteredTableView);
		    
		    // Create a new scene for the filtered TableView
		   // Scene filteredScene = new Scene(new BorderPane(filteredTableView), 550, 500);
		   // stage.setTitle("Filtered Purchase Table");
		   // stage.setScene(filteredScene);
		}

}
