package org.example.myproject.model;

import java.util.List;

public class Puzzle {
    public String levelId;
    public int width;
    public int height;
    public Position startNode;
    public Position endNode;
    public List<SpecialEdge> specialEdges;
    public List<Cell> cells;
}
