package com.asc.finalfall2025;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class FormController {

    @FXML private ImageView companyLogo;
    @FXML private TextField fullNameField;
    @FXML private TextField contactField;
    @FXML private ComboBox<String> educationCombo;
    @FXML private DatePicker datePicker;
    @FXML private TextField salaryField;

    @FXML
    public void initialize() {
        try {
            Image img = new Image(getClass().getResource("alekah-logo.png").toString());
            companyLogo.setImage(img);
        } catch (Exception e) {
            System.out.println("Logo not found, skipping...");
        }

        // education options
        educationCombo.getItems().addAll(
                "Masters",
                "Bachelors",
                "College Diploma"
        );
    }

    @FXML
    private void handleSubmit() {
        if (!validateFields()) {
            return;
        }

        String fullName = fullNameField.getText();
        String contact = contactField.getText();
        String education = educationCombo.getValue();
        LocalDate date = datePicker.getValue();
        String salary = salaryField.getText();

        // Insert into database
        String sql = "INSERT INTO ApplicantTable (full_name, contact_number, education, application_date, salary) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, fullName);
            stmt.setString(2, contact);
            stmt.setString(3, education);
            stmt.setDate(4, java.sql.Date.valueOf(date));
            stmt.setDouble(5, Double.parseDouble(salary));

            stmt.executeUpdate();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Application submitted successfully!");
            alert.showAndWait();

            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText(null);
            alert.setContentText("Could not insert data into the database.");
            alert.showAndWait();
        }
    }

    
    private boolean validateFields() {
        String fullName = fullNameField.getText();
        String contact = contactField.getText();
        String salary = salaryField.getText();
        LocalDate date = datePicker.getValue();

        // Full name validation
        if (!fullName.matches("[a-zA-Z ]{1,50}")) {
            showError("Full name must be alphabetic and up to 50 characters.");
            return false;
        }

        // Contact number validation (10 digits)
        if (!contact.matches("\\d{10}")) {
            showError("Contact number must be exactly 10 digits.");
            return false;
        }

        // Education validation
        if (educationCombo.getValue() == null) {
            showError("Please select a level of education.");
            return false;
        }

        // Date validation
        if (date == null) {
            showError("Please select a valid date.");
            return false;
        }

        // Salary validation: up to 8 digits + 2 decimal places
        if (!salary.matches("\\d{1,8}\\.\\d{2}")) {
            showError("Salary must be in format 12345678.50 (max 8 digits + 2 decimals).");
            return false;
        }

        return true;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        fullNameField.clear();
        contactField.clear();
        educationCombo.setValue(null);
        datePicker.setValue(null);
        salaryField.clear();
    }
}
