


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2:
	//  declare five buttons, a label, and a textfield
	private Button button1;
	private Button button2;
	private Button button3;
	private Button button4;
	private Button button5;
	
	private Label label;
	private TextField textField;
	
	//  declare two HBoxes
	private HBox hbox1;
	private HBox hbox2;
	
	
	//student Task #4:
	//  declare an instance of DataManager
	private DataManager dataManager;
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	FXMainPane() {
		//student Task #2:
		//  instantiate the buttons, label, and textfield
		button1 = new Button("Hello");
		button2 = new Button("Howdy");
		button3 = new Button("Chinese");
		button4 = new Button("Clear");
		button5 = new Button("Exit");

		label = new Label("Feedback:");
	    textField = new TextField();

		//  instantiate the HBoxes
	    hbox1 = new HBox();
	    hbox2 = new HBox();
		
		//student Task #4:
		//instantiate the DataManager instance
		dataManager = new DataManager();
		
		// Student Task #4 3b: Center each HBox
		  hbox1.setAlignment(Pos.CENTER); 
		  hbox2.setAlignment(Pos.CENTER);
		  
		  //Student Task #4 3a: set margins and set alignment of the components
		  Insets inset = new Insets(10); 
		  HBox.setMargin(button1, inset);
		  HBox.setMargin(button2, inset); 
		  HBox.setMargin(button3, inset);
		  HBox.setMargin(button4, inset); 
		  HBox.setMargin(button5, inset);
		  
		// student Task #4: 2a) Set buttons to respond to clicks
		    button1.setOnAction(new ButtonHandler());
		    button2.setOnAction(new ButtonHandler());
		    button3.setOnAction(new ButtonHandler());
		    button4.setOnAction(new ButtonHandler());
		    button5.setOnAction(new ButtonHandler());
		  
		//student Task #3:
		//  add the label and textfield to one of the HBoxes
		hbox2.getChildren().addAll(label, textField);
		//  add the buttons to the other HBox
		hbox1.getChildren().addAll(button1, button2, button3, button4, button5);
		//  add the HBoxes to this FXMainPanel (a VBox)
		this.getChildren().addAll(hbox1, hbox2);
		
	}
	
	//Task #4:
	//  create a private inner class to handle the button clicks
	
	private class ButtonHandler implements EventHandler<ActionEvent> {
	    @Override
	    public void handle(ActionEvent event) {
	        // 2b) Get the object that caused the event
	        Object target = event.getTarget();

	        // 2c) Implement if-else-if structure
	        if (target == button1) {
	            textField.setText(dataManager.getHello());
	        } else if (target == button2) {
	            textField.setText(dataManager.getHowdy());
	        } else if (target == button3) {
	            textField.setText(dataManager.getChinese());
	        } else if (target == button4) {
	            // Clear the text field
	            textField.setText("");
	        } else if (target == button5) {
	            // Exit the application
	            Platform.exit();
	            System.exit(0);
	        }
	    }
	}
}

	
