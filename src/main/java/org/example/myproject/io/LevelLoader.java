package org.example.myproject.io;

import com.google.gson.Gson;
import org.example.myproject.model.Puzzle;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class LevelLoader {
    public Puzzle loadLevel(String resourcePath) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            assert is != null;
            try (InputStreamReader reader = new InputStreamReader(is)) {
                Gson gson = new Gson();
                return gson.fromJson(reader, Puzzle.class);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
