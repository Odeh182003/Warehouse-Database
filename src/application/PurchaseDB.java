package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class PurchaseDB {
	private ArrayList<Purchase> data;
    private ObservableList<Purchase> dataList;
    TableColumn<Purchase, Integer> idCol;
	private String dbURL;
	private String dbUsername ;
	private String dbPassword ;
	private String URL = "127.0.0.1";
	private String port = "3307";
	private String dbName = "storage_db";
	private Connection con;
    TextField avgtxt = new TextField();
    TextField totaltxt = new TextField();
   // TableView<Purchase> topFiveTableView = new TableView<>();
    BorderPane pane = new BorderPane();
    String name,pass;
    public PurchaseDB(String name,String pass) {
    	this.name = name;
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
			} 
    }
    @SuppressWarnings("unchecked")
	private void tableView(BorderPane pane ) {
	    TableView<Purchase> myDataTable = new TableView<Purchase>();
	    Label label = new Label("Purchase Table");
	    label.setFont(new Font("Arial", 20));
	    label.setTextFill(Color.BLUE);

	    myDataTable.setEditable(true);
	    myDataTable.setMaxHeight(200);
	    myDataTable.setMaxWidth(408);
	    idCol  = new TableColumn<>("Purchase ID");
	    idCol.setMinWidth(100);
	    idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

	    TableColumn<Purchase, Double> totalPriceCol = new TableColumn<>("Total Price");
	    totalPriceCol.setMinWidth(100);
	    totalPriceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
	    TableColumn<Purchase, Integer> managerIdCol = new TableColumn<>("Manager ID");
	    managerIdCol.setMinWidth(100);
	    managerIdCol.setCellValueFactory(new PropertyValueFactory<>("managerId"));
	    TableColumn<Purchase,Integer> quantitycol = new TableColumn<>("Quantity");
	    quantitycol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
	    myDataTable.setItems(dataList);
         myDataTable.getColumns().addAll(quantitycol,managerIdCol, idCol, totalPriceCol);
         myDataTable.setEditable(true);
         myDataTable.setMaxHeight(200);
         myDataTable.setMaxWidth(408);
         VBox vbox = new VBox(10);
 	    HBox inputHBox = new HBox(10);
         TextField managerIdInput = new TextField();
         Label managerIdlb = new Label("managerId: ");
         managerIdlb.setTextFill(Color.WHITE);
          TextField purchaseIdInput = new TextField();
         Label purchaseIdlb = new Label("PurchaseId: ");
         purchaseIdlb.setTextFill(Color.WHITE);
         TextField totalPriceInput = new TextField();
         Label totalPricelb = new Label("Total Price: ");
         totalPricelb.setTextFill(Color.WHITE);
         Button addbtn = new Button("Add");
         addbtn.setTextFill(Color.DARKBLUE);
         TextField quantitytxt = new TextField();
         Label quantitylb = new Label("Quantity: ");
         HBox quantityhbox = new HBox(10);
         quantitylb.setTextFill(Color.WHITE);
         quantityhbox.getChildren().addAll(quantitylb,quantitytxt);
         addbtn.setOnAction(e->{
         	int managerIdInt = Integer.parseInt(managerIdInput.getText());
             int purchaseId = Integer.parseInt( purchaseIdInput.getText());
             double totalPrice = Double.parseDouble(totalPriceInput.getText());
             int quantity = Integer.parseInt(quantitytxt.getText());
             Purchase newPurchase = new Purchase( quantity,purchaseId, totalPrice, managerIdInt,purchaseId);
             dataList.add(newPurchase);
             addData(newPurchase);
             managerIdInput.clear();
             purchaseIdInput.clear();
             totalPriceInput.clear();
             quantitytxt.clear();
              
         });
         List<Purchase> deleted = new ArrayList<>();
         myDataTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        Button deletebtn = new Button("Delete");
        deletebtn.setOnAction(e->{
     	 
     	   ObservableList<Purchase> saleslist = myDataTable.getSelectionModel().getSelectedItems();
     	   deleted.addAll(saleslist);
     	   dataList.removeAll(saleslist);
        });
        deletebtn.setTextFill(Color.DARKBLUE);
         inputHBox.getChildren().addAll(managerIdlb,managerIdInput);
         HBox salesinputhbox = new HBox(purchaseIdlb,purchaseIdInput);
         HBox totalhbox = new HBox( 20);
         totalhbox.getChildren().addAll(totalPricelb,totalPriceInput,addbtn,deletebtn);
 	    vbox.getChildren().addAll(quantityhbox,inputHBox,salesinputhbox,totalhbox);
 	    pane.setCenter(myDataTable);
 	    pane.setBottom(vbox);

    }
    private void getData() throws SQLException, ClassNotFoundException{//, ClassNotFoundException {
	    String SQL;

	    connectDB();
	    //System.out.println("Connection established");

	    SQL = "SELECT p2p.quantity, p.managerId, p.id AS purchaseId, p.totalPrice "
	    	     + "FROM maneger m "
	    	     + "JOIN purchase p ON m.id = p.managerId "
	    	     + "JOIN product2purchase p2p ON p.id = p2p.purchaseId "
	    	     + "ORDER BY m.id";

	    Statement stmt = con.createStatement();
	    ResultSet rs = stmt.executeQuery(SQL);

	    while (rs.next()) {
	        Maneger maneger = new Maneger();
	        maneger.setId(rs.getInt("managerId")); // Use "managerId" instead of "id"

	        double totalPrice = rs.getDouble("totalPrice");
	        int managerId = rs.getInt("managerId");
	        int purchaseId = rs.getInt("purchaseId"); // Add this line
	        int quantity = rs.getInt("quantity");
	        data.add(new Purchase(quantity,maneger, purchaseId, totalPrice, managerId,purchaseId));
	    }


	    rs.close();
	    stmt.close();
	    con.close();
	   // System.out.println("Connection closed" + data.size());
	}

    private void connectDB() throws SQLException {
        String dbURL = "jdbc:mysql://localhost:3307/storage_db?useSSL=false&serverTimezone=UTC";
        Properties p = new Properties();
        p.setProperty("user", "root");
        p.setProperty("password", ""); // or "leen1802" if you set it
        p.setProperty("autoReconnect", "true");

        con = DriverManager.getConnection(dbURL, p);
    }
	private void addData(Purchase purchase) {
	    try {
	        connectDB();
	        String insertSQL = "INSERT INTO purchase (managerId,id,totalPrice) VALUES ("
	                + purchase.getManagerId() + ","
	                + purchase.getId() + ","
	                + purchase.getTotalPrice() + ");";
	        ExecuteStatement(insertSQL);
	        con.close();
	      //  System.out.println("Connection closed" + data.size());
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


}
