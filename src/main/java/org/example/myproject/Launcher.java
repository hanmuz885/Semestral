package org.example.myproject;

import javafx.application.Application;
import org.example.myproject.io.LevelLoader;
import org.example.myproject.model.Puzzle;
import org.example.myproject.view.MainApp;

public class Launcher {
    static void main(String[] args) {
        LevelLoader loader = new LevelLoader();
        Puzzle puzzle = loader.loadLevel("/levels/simple01.json");
        System.out.println("Loaded level: " + puzzle.levelId + " size " + puzzle.width + "x" + puzzle.height);
        Application.launch(MainApp.class, args);
    }
}
