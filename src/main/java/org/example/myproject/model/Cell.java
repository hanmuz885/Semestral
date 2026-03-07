package org.example.myproject.model;

import java.util.List;

public class Cell {
    public int x;
    public int y;
    public CellType type;
    public Color color;
    public List<List<Integer>> shape; //For Tetris shapes only
}
