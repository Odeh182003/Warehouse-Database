package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javafx.application.Application;
//import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

//import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
//import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class SalesDB {
	private ArrayList<Sales> data;
    private ObservableList<Sales> dataList;
    TableColumn<Sales, Integer> idCol;
    String name,pass;
	private String dbURL;
	private String dbUsername ;
	private String dbPassword ;
	private String URL = "127.0.0.1";
	private String port = "3307";
	private String dbName = "storage_db";
	private Connection con;
   // TextField avgtxt = new TextField();
   // TextField totaltxt = new TextField();
    TableView<Sales> topFiveTableView = new TableView<>();
    BorderPane pane = new BorderPane();
    TextField managerIdInput;
    TextField salesIdInput;
    TextField totalRevenueInput;
    public SalesDB(String name,String pass) {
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
		 //   calculateAndDisplayTotal();
		  //  calculateAndDisplayAverage();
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

	    TableView<Sales> myDataTable = new TableView<>();
	   
	    

	    Label label = new Label("Sales Table");
	    label.setFont(new Font("Arial", 20));
	    label.setTextFill(Color.BLUE);

	    myDataTable.setEditable(true);
	    myDataTable.setMaxHeight(200);
	    myDataTable.setMaxWidth(408);

	    TableColumn<Sales, Integer> managerIdCol = new TableColumn<>("Manager ID");
	    managerIdCol.setMinWidth(100);
	    managerIdCol.setCellValueFactory(new PropertyValueFactory<>("manegerId"));

	    TableColumn<Sales, Integer> idCol = new TableColumn<>("Sales ID");
	    idCol.setMinWidth(100);
	    idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

	    TableColumn<Sales, Double> totalRevenueCol = new TableColumn<>("Total Revenue");
	    totalRevenueCol.setMinWidth(100);
	    totalRevenueCol.setCellValueFactory(new PropertyValueFactory<>("totalRevenue"));
	    TableColumn<Sales,Integer> quantitycol = new TableColumn<>("Quantity");
	    quantitycol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
	    myDataTable.setItems(dataList);
	    myDataTable.getColumns().addAll(quantitycol,managerIdCol, idCol, totalRevenueCol);

	 /*   Label avglbl = new Label("Average total revenue:");
	    avglbl.setTextFill(Color.WHITE);
	    HBox hbox = new HBox(10);
	    hbox.getChildren().addAll(avglbl, avgtxt);

	    Label totallbl = new Label("Total revenue of all sales:");
	    totallbl.setTextFill(Color.WHITE);
	    HBox totalhbox = new HBox(10);
	    totalhbox.getChildren().addAll(totallbl, totaltxt);*/
	    VBox vbox = new VBox(10);
	    HBox inputHBox = new HBox(10);
         managerIdInput = new TextField();
        Label managerIdlb = new Label("managerId: ");
        managerIdlb.setTextFill(Color.WHITE);
         salesIdInput = new TextField();
        Label salesIdlb = new Label("salesId: ");
        salesIdlb.setTextFill(Color.WHITE);
         totalRevenueInput = new TextField();
        Label totalRevenuelb = new Label("totalRevenue: ");
        totalRevenuelb.setTextFill(Color.WHITE);
        Button addButton = new Button("Add");
        addButton.setTextFill(Color.DARKBLUE);
        TextField quantitytxt = new TextField();
        Label quantitylb = new Label("Quantity: ");
        HBox quantityhbox = new HBox(10);
        quantitylb.setTextFill(Color.WHITE);
        quantityhbox.getChildren().addAll(quantitylb,quantitytxt);
        addButton.setOnAction(e->{
        	int managerIdInt = Integer.parseInt(managerIdInput.getText());
            int salesIdInt = Integer.parseInt( salesIdInput.getText());
            double totalRevenueDouble = Double.parseDouble(totalRevenueInput.getText());
            int quantity = Integer.parseInt(quantitytxt.getText());
            Sales newSale = new Sales(quantity,managerIdInt, new Maneger(), salesIdInt, totalRevenueDouble);
            dataList.add(newSale);
            addData(newSale);
            managerIdInput.clear();
            salesIdInput.clear();
            totalRevenueInput.clear();
            quantitytxt.clear();
             
        });
        
        List<Sales> deleted = new ArrayList<>();
        myDataTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
       Button deletebtn = new Button("Delete");
       deletebtn.setOnAction(e->{
    	  /* int managerIdInt = Integer.parseInt(managerIdInput.getText());
           int salesIdInt = Integer.parseInt( salesIdInput.getText());
           double totalRevenueDouble = Double.parseDouble(totalRevenueInput.getText());
           Sales newSale = new Sales(managerIdInt, new Maneger(), salesIdInt, totalRevenueDouble);
           dataList.remove(newSale);
           deleteData(newSale);*/
    	   ObservableList<Sales> saleslist = myDataTable.getSelectionModel().getSelectedItems();
    	   deleted.addAll(saleslist);
    	   dataList.removeAll(saleslist);
       });
       deletebtn.setTextFill(Color.DARKBLUE);
        inputHBox.getChildren().addAll(managerIdlb,managerIdInput);
        HBox salesinputhbox = new HBox(salesIdlb,salesIdInput);
        HBox totalRevenuehbox = new HBox( 20);
        totalRevenuehbox.getChildren().addAll(totalRevenuelb,totalRevenueInput,addButton,deletebtn);
	    vbox.getChildren().addAll(quantityhbox,inputHBox,salesinputhbox,totalRevenuehbox);//totalhbox,hbox,
	    pane.setCenter(myDataTable);
	    pane.setBottom(vbox);
	    
	}

	private void getData() throws SQLException, ClassNotFoundException {
	    String SQL;

	    connectDB();
	   // System.out.println("Connection established");

	    SQL = "SELECT s.managerId, s.id AS salesId, s.totalRevenue, p2s.quantity " +
	            "FROM sales s " +
	            "JOIN product2sales p2s ON s.id = p2s.saleId " +
	            "ORDER BY s.managerId";

	    Statement stmt = con.createStatement();
	    ResultSet rs = stmt.executeQuery(SQL);

	    while (rs.next()) {
	        int managerId = rs.getInt("managerId");
	        int salesId = rs.getInt("salesId");
	        double totalRevenue = rs.getDouble("totalRevenue");
	        int quantity = rs.getInt("quantity");  // Retrieving quantity from product2sales table

	        Maneger manager = new Maneger();
	        manager.setId(managerId);

	        Sales sales = new Sales(quantity, managerId, manager, salesId, totalRevenue);
	        data.add(sales);
	    }

	    rs.close();
	    stmt.close();
	    con.close();
	   // System.out.println("Connection closed" + data.size());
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
private void addData(Sales sale) {
    try {
        connectDB();
       // double totalRevenue = sale.getTotalPrice() * sale.getQuantity();
       // double totalRevenue = sale.get * sale.getQuantity();
        /*,id,*/
        String insertSQL = "INSERT INTO sales (managerId, totalRevenue) VALUES ("
                + sale.getManegerId() + ","
                //+ sale.getId() + ","
                + sale.getTotalRevenue() + ");";
        ExecuteStatement(insertSQL);
        con.close();
       // System.out.println("Connection closed" + data.size());
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
private void deleteData(Sales sale) throws ClassNotFoundException {
    try {
        connectDB();
        String deleteSQL = "DELETE FROM sales WHERE managerId = " + sale.getManegerId()
                + " AND id = " + sale.getId()
                + " AND totalRevenue = " + sale.getTotalRevenue() + ";";
        ExecuteStatement(deleteSQL);
        con.close();
        System.out.println("Connection closed" + data.size());
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void ExecuteStatement(String SQL) throws SQLException {
    try {
        Statement stmt = con.createStatement();
        stmt.executeUpdate(SQL);
        stmt.close();
    } catch (SQLException s) {
        s.printStackTrace();
        System.out.println("SQL statement is not executed!");
    }
}


/*private void calculateAndDisplayTotal() {
    double total = 0.0;

    for (Sales sale : data) {
        total += sale.getTotalRevenue();
    }

    totaltxt.setText(String.valueOf(total));
}
private void calculateAndDisplayAverage() {
    double total = 0.0;

    for (Sales sale : data) {
        total += sale.getTotalRevenue();
    }

    double average = data.isEmpty() ? 0.0 : total / data.size();

    avgtxt.setText(String.valueOf(average));
}*/

}
