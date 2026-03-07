package org.example.myproject.logic;

import org.example.myproject.model.*;
import java.util.List;

public class Validator {
    private final RegionDetector detector = new RegionDetector();

    public boolean validate(Puzzle puzzle, List<Position> path) {
        return false;
    }
    private boolean checkColorSeparation(Region region) {
        return false;
    }
    private boolean checkTetrisBlock(Region  region) {
        return false;
    }
    private boolean checkTriangles(Region  region) {
        return false;
    }
    private boolean checkStars(Region  region) {
        return false;
    }
}
