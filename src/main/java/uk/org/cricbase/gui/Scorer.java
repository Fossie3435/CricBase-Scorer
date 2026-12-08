package uk.org.cricbase.gui;

import uk.org.cricbase.models.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Scorer extends Application {
	private Match match;	
	
	public Scorer() {
		this.match = new Match();
	}

	@Override
    public void start(Stage stage) {
        Label label = new Label("CricBase Scorer");

        Button button = new Button("Click me");
        button.setOnAction(e ->
            label.setText("Button clicked!")
        );

        VBox layout = new VBox(10, label, button);

        Scene scene = new Scene(layout, 400, 300);

        stage.setTitle("My JavaFX Application");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
	
}
