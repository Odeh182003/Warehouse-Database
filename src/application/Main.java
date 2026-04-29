package application;
	

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;



public class Main extends Application {
	Label rootlbl,passwardlbl;
	PasswordField passwordField;
	TextField roottxt;
	Button loginbtn= new Button("Login");
	Image image = new Image(getClass().getResource("dark-blue.png").toExternalForm());
    ImageView img = new ImageView(image);
	Button reports = new Button("Our Reports");
	Button tables = new Button("Our Tabels");
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			reports.setTextFill(Color.DARKBLUE);
			reports.setMaxSize(240, 25);
			tables.setMaxSize(240, 25);
			//reports.setBorder(Border.stroke(Color.DARKBLUE));
			tables.setTextFill(Color.DARKBLUE);
			//tables.setBorder(Border.stroke(Color.DARKBLUE));
			root.setCenter(getMain());
			Scene scene = new Scene(root,500,600);//mytables.bpane
			
			loginbtn.setOnAction(e->{
			    String roottext = roottxt.getText();
			    String password = passwordField.getText();
			    
			    if(roottext.equals("root") && password.equals("")) {
			        BorderPane panee = new BorderPane();
			        panee.setCenter(getSecond());
			        Scene sc = new Scene(panee,500,600);
			        primaryStage.setScene(sc);
			        primaryStage.show();
			    } else {
			        Stage errorst = new Stage();
			        Label lb = new Label("Incorrect Password or User Name");
			        lb.setFont(Font.font(20));
			        lb.setTextFill(Color.DARKBLUE);
			        Scene errorsc = new Scene(lb,300,100);
			        errorst.setScene(errorsc);
			        errorst.setTitle("Error Stage");
			        errorst.show();
			    }
			});

				
			 tables.setOnAction(e->{
					MyTablesLeen mytables = new MyTablesLeen(roottxt.getText(),passwordField.getText());
					 Stage stt = new Stage();
			    	   Scene sce = new Scene(mytables.bpane,500,400);
			    	   stt.setScene(sce);
			    	   stt.setTitle("Our Tales");
			    	   stt.show();
				 
		    	   
			 });
			 reports.setOnAction(e->{
					DBTable myreport = new DBTable(roottxt.getText(),passwordField.getText());
					 Stage stn = new Stage();
					 Scene scx = new Scene(myreport.pane,500,400);
					 stn.setScene(scx);
					 stn.setTitle("Reports");
					 stn.show();
				 
				 
			 });
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setTitle("Storge Login");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	public BorderPane getMain() {
		BorderPane pane = new BorderPane();
		StackPane stack = new StackPane();
		stack.getChildren().addAll(img,createWelcomeLabel());
		img.setFitWidth(250);
		img.setFitHeight(600);
		VBox vbox = new VBox(10);
		vbox.setAlignment(Pos.CENTER);
		pane.setLeft(stack);
		pane.setRight(vbox);
		rootlbl = new Label("Username:");
		rootlbl.setFont(Font.font(15));
		rootlbl.setTextFill(Color.BLACK);
		 roottxt = new TextField();
		HBox roothbox = new HBox(10);
		roothbox.getChildren().addAll(rootlbl,roottxt);
		roothbox.setAlignment(Pos.CENTER);
		 passwardlbl = new Label("Passward:");
		 passwardlbl.setFont(Font.font(15));
		 passwardlbl .setTextFill(Color.BLACK);
        passwordField = new PasswordField();
       HBox passhbox = new HBox(10);
       passhbox.getChildren().addAll(passwardlbl,passwordField);
       passhbox.setAlignment(Pos.CENTER);
     //  loginbtn = new Button("Login in");
       loginbtn.setFont(Font.font(20));
       loginbtn.setTextFill(Color.DARKBLUE);
      // loginbtn .setBorder(Border.stroke(Color.DARKBLUE));
		//tichumanbtn.setPrefSize(200, 50);
		//ticRandom.setPrefSize(200, 50);
		//miniMaxtoebtn.setPrefSize(200, 50);
		vbox.getChildren().addAll(roothbox,passhbox,loginbtn);
		return pane;
	}
	private Label createWelcomeLabel() {
        Label welcomeLabel = new Label("Welcome\nTo Our Storage Company");
        welcomeLabel.setFont(Font.font(20)); 
        welcomeLabel.setTextFill(Color.WHITE); 
        return welcomeLabel;
    }
	public BorderPane getSecond() {
		StackPane spane = new StackPane();
		Label lb = new Label("Welcome Backe!!");
		lb.setAlignment(Pos.TOP_CENTER);
		lb.setFont(Font.font(25));
		lb.setTextFill(Color.WHITE);
		spane.getChildren().addAll(img , lb);

		
		BorderPane pane = new BorderPane();
		
		reports.setFont(Font.font(20));
		tables.setFont(Font.font(20));
		pane.setRight(spane);
		VBox vbox = new VBox(20);
		vbox.getChildren().addAll(reports,tables);
		vbox.setAlignment(Pos.CENTER);
		pane.setCenter(vbox);
		return pane;
	}
	public static void main(String[] args) {
		launch(args);
	}	
	}
	
	

