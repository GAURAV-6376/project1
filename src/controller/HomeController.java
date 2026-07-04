package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HomeController {

    @FXML
    private void openAddNote() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AddNote.fxml"));

            Stage stage = new Stage();
            stage.setTitle("Add Note");
            stage.setScene(new Scene(loader.load()));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openViewNotes() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ViewNotes.fxml"));

            Stage stage = new Stage();
            stage.setTitle("View Notes");
            stage.setScene(new Scene(loader.load()));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

