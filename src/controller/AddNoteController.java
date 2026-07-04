package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Note;
import model.NoteStorage;

public class AddNoteController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea noteArea;

    @FXML
    private void saveNote() {

        String title = titleField.getText().trim();
        String content = noteArea.getText().trim();

        if (title.isEmpty() || content.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Please enter both title and note.");
            alert.showAndWait();
            return;
        }

        Note note = new Note(title, content);
        NoteStorage.notes.add(note);

        System.out.println("Saved: " + title);

        Stage stage = (Stage) titleField.getScene().getWindow();
        stage.close();
    }
}