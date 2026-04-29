package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import java.util.Properties;

import javafx.application.Application;
//import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

//import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
//import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
//import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Purchase2ProductDB {
	private ArrayList<Purchase2Product> data;
    private ObservableList<Purchase2Product> dataList;
    TableColumn<Purchase2Product, Integer> idCol;
	private String dbURL;
	private String dbUsername = "root";
	private String dbPassword = "leen1802";
	private String URL = "127.0.0.1";
	private String port = "3307";
	private String dbName = "storage_db";
	private Connection con;
    TextField avgtxt = new TextField();
    TextField totaltxt = new TextField();
    TableView<Purchase2Product> topFiveTableView = new TableView<>();
    BorderPane pane = new BorderPane();
    String name,pass;
    public Purchase2ProductDB(String name,String pass){
    	this.name=name;
    	this.pass=pass;
    	this.dbUsername = name; 
        this.dbPassword = pass;
data = new ArrayList<>();
		
		try {
			
			getData();
				
			//convert data from arraylist to observable arraylist
		    dataList = FXCollections.observableArrayList(data);

			//really bad method
		    tableView(pane);
		   // calculateAndDisplayAverage();
		    //calculateAndDisplayTotal();
		    
           // fetchAndDisplayTopFive(topFiveTableView);
			
			} catch (SQLException | ClassNotFoundException e) {
				e.printStackTrace();
			} //catch (ClassNotFoundException e) {
				//e.printStackTrace();
			//}
		
	}
	@SuppressWarnings("unchecked")
	private void tableView( BorderPane pane) {

	    TableView<Purchase2Product> myDataTable = new TableView<>();
	   
	    

	    Label label = new Label("Product2Purchase Table");
	    label.setFont(new Font("Arial", 20));
	    label.setTextFill(Color.WHITE);

	    myDataTable.setEditable(true);
	    myDataTable.setMaxHeight(200);
	    myDataTable.setMaxWidth(408);

	    TableColumn<Purchase2Product, Integer> quantityCol = new TableColumn<>("Quantity");
	    quantityCol.setMinWidth(100);
	    quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

	    TableColumn<Purchase2Product, String> dateOfPurchaseCol = new TableColumn<>("Date of Purchase");
	    dateOfPurchaseCol.setMinWidth(150);
	    dateOfPurchaseCol.setCellValueFactory(new PropertyValueFactory<>("dateOfPurchase"));

	    TableColumn<Purchase2Product, Integer> productIdCol = new TableColumn<>("Product ID");
	    productIdCol.setMinWidth(100);
	    productIdCol.setCellValueFactory(new PropertyValueFactory<>("productId"));

	    TableColumn<Purchase2Product, Integer> purchaseIdCol = new TableColumn<>("Purchase ID");
	    purchaseIdCol.setMinWidth(100);
	    purchaseIdCol.setCellValueFactory(new PropertyValueFactory<>("purchaseId"));

	    myDataTable.setItems(dataList);
	    myDataTable.getColumns().addAll(quantityCol, dateOfPurchaseCol, productIdCol, purchaseIdCol);

	    
	    pane.setTop(label);
	    pane.setCenter(myDataTable);
		//pane.setBackground(Background.fill(Color.DARKBLUE));

	}

	private void getData() throws SQLException, ClassNotFoundException {
	    String SQL;

	    connectDB();
	   // System.out.println("Connection established");

	    SQL = "SELECT p2p.quantity, p2p.dateOfPurchase, p2p.productId, p2p.purchaseId " +
	          "FROM product2purchase p2p ORDER BY p2p.productId";

	    Statement stmt = con.createStatement();
	    ResultSet rs = stmt.executeQuery(SQL);

	    while (rs.next()) {
	        int quantity = rs.getInt("quantity");
	        String dateOfPurchase = rs.getString("dateOfPurchase");
	        int productId = rs.getInt("productId");
	        int purchaseId = rs.getInt("purchaseId");

	        Purchase2Product product2Purchase = new Purchase2Product(quantity, dateOfPurchase, productId, purchaseId);
	        data.add(product2Purchase);
	    }

	    rs.close();
	    stmt.close();
	    con.close();
	   // System.out.println("Connection closed. Records retrieved: " + data.size());
	}

//private void connectDB() throws  SQLException, ClassNotFoundException {//ClassNotFoundException
//		
//		dbURL = "jdbc:mysql://" + URL + ":" + port + "/" + dbName + "?verifyServerCertificate=false";
//		Properties p = new Properties();
//		p.setProperty("user", dbUsername);
//		p.setProperty("password", dbPassword);
//		p.setProperty("useSSL", "false");
//		p.setProperty("autoReconnect", "true");
//		Class.forName("com.mysql.jdbc.Driver");
//	
//		con = DriverManager.getConnection (dbURL, p);
//
//	}
	private void connectDB() throws SQLException {
	    String dbURL = "jdbc:mysql://localhost:3307/storage_db?useSSL=false&serverTimezone=UTC";
	    Properties p = new Properties();
	    p.setProperty("user", "root");
	    p.setProperty("password", ""); // or "leen1802" if you set it
	    p.setProperty("autoReconnect", "true");

	    con = DriverManager.getConnection(dbURL, p);
	}

}
