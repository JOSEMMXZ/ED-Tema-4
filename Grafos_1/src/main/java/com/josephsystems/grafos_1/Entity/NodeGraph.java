package com.josephsystems.grafos_1.Entity;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class NodeGraph {

    private double x, y;
    private Circle circle;

    public NodeGraph(double x, double y) {
        this.x = x;
        this.y = y;

        circle = new Circle(x, y, 15);
        circle.setFill(Color.CYAN);
        circle.setStroke(Color.WHITE);
        circle.setStrokeWidth(2);
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public Circle getCircle() {
        return circle;
    }
}
