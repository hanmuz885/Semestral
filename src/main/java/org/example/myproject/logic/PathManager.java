package org.example.myproject.logic;

import org.example.myproject.model.EdgeType;
import org.example.myproject.model.Position;
import org.example.myproject.model.Puzzle;
import org.example.myproject.model.SpecialEdge;

import java.util.ArrayList;
import java.util.List;

public class PathManager {
    private final Puzzle puzzle;
    private final List<Position> path = new ArrayList<>();

    public PathManager(Puzzle puzzle) {
        this.puzzle = puzzle;
        // Add starting point to list
        this.path.add(puzzle.startNode);
    }

    public void move(int deltaX, int deltaY) {
        Position current = path.getLast();
        Position next = new Position(current.x + deltaX, current.y + deltaY);

        // 1. Check for out of bound
        if (next.x < 0 || next.x > puzzle.width || next.y < 0 || next.y > puzzle.height) {
            return;
        }

        // 2. Check for crossing path
        if (path.contains(next)) {
            return;
        }

        // 3. Check for blocked edge
        if (edgeIsBlocked(current, next)) {
            return;
        }

        // 4. Remove from list on reverse move
        if (path.size() > 1 && path.get(path.size() - 2).equals(next)) {
            path.removeLast();
            return;
        }

        path.add(next);
    }

    private boolean edgeIsBlocked(Position current, Position next) {
        for (SpecialEdge edge : puzzle.specialEdges) {
            if (edge.type == EdgeType.GAP) {
                // Check in both directions
                boolean matchDirect = (edge.x1 == current.x && edge.y1 == current.y && edge.x2 == next.x && edge.y2 == next.y);
                boolean matchReverse = (edge.x1 == next.x && edge.y1 == next.y && edge.x2 == current.x && edge.y2 == current.y);

                if (matchDirect || matchReverse) {
                    return true;
                }
            }
        }
        return false;
    }
}
