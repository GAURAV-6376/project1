package controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import model.Note;
import model.NoteStorage;

public class ViewNotesController {

    @FXML
    private ListView<Note> notesList;

    @FXML
    public void initialize() {
        notesList.getItems().addAll(NoteStorage.notes);
    }
}