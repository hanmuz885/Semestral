package org.example.myproject.logic;

import org.example.myproject.model.*;
import java.util.*;

public class RegionDetector {
    /**
     * Splits the board into regions separated by the line
     */
    public List<Region> findRegions(Puzzle puzzle, List<Position> path) {
        List<Region> regions = new ArrayList<>();
        boolean[][] visited = new boolean[puzzle.width][puzzle.height];
        for (int y = 0; y < puzzle.height; y++) {
            for (int x = 0; x < puzzle.width; x++) {
                if (!visited[x][y]) {
                    regions.add(floodFill(x, y, visited, puzzle, path));
                }
            }
        }
        return regions;
    }

    private Region floodFill(int startX, int startY, boolean[][] visited, Puzzle puzzle, List<Position> path) {
        return new Region();
    }
}