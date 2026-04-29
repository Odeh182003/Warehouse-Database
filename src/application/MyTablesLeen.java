package application;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;

public class MyTablesLeen {
	Tab product2saletable,product2purchasetable,purchasetable,saletable;
	TabPane tpane = new TabPane();
	BorderPane bpane = new BorderPane();
	String name,pass;
public MyTablesLeen(String name,String pass) {
this.name=name;
this.pass=pass;
	product2salesDB product2saleDB = new product2salesDB(name,pass);
	Purchase2ProductDB product2purchase = new Purchase2ProductDB(name,pass);
	SalesDB saleDB = new SalesDB(name,pass);
	PurchaseDB purchaseDB = new PurchaseDB(name,pass);
	product2saletable = new Tab("Product2Sales");
	product2purchasetable = new Tab("Product2Purchase");
	purchasetable = new Tab("Purchase Table");
	saletable = new Tab("Sales Table");
	product2saletable.setContent(product2saleDB.pane);
	product2purchasetable.setContent(product2purchase.pane);
	saletable.setContent(saleDB.pane);
	purchasetable.setContent(purchaseDB.pane);
	tpane.getTabs().addAll(product2saletable,product2purchasetable,purchasetable,saletable);
	//stackpane.getChildren().addAll(,tpane)
	//bpane.setBorder(Border.stroke(Color.DARKBLUE));
	//bpane.setBackground(Background.fill(Color.DARKBLUE));
	bpane.setCenter(tpane);
	
}
}
