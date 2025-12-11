package com.asc.finalfall2025;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application{
	
	@Override
	public void start(Stage primaryStage) {
		try {
			  Scene scene = new Scene(FXMLLoader.load(getClass().getResource("form.fxml")));
	            primaryStage.setTitle("Final Exam Application Form");
	            primaryStage.setScene(scene);
	            primaryStage.show();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
