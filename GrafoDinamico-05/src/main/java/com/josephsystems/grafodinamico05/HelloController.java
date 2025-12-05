package com.josephsystems.grafodinamico05;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import java.util.*;


public class HelloController {
    @FXML private TextField nodoA;
    @FXML private TextField nodoB;
    @FXML private Canvas canvas;


    private final Map<String, List<String>> graph = new HashMap<>();
    private final Random r = new Random();
    private final Map<String, double[]> positions = new HashMap<>();


    @FXML
    public void initialize() {
        drawGraph();

void drawGraph;() {
    GraphicsContext g = canvas.getGraphicsContext2D();
    g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());


    for (String a : graph.keySet()) {
        for (String b : graph.get(a)) {
            double[] pA = positions.get(a);
            double[] pB = positions.get(b);
            g.setStroke(Color.GRAY);
            g.strokeLine(pA[0], pA[1], pB[0], pB[1]);
        }
    }


    for (String a : graph.keySet()) {
        double[] p = positions.get(a);
        g.setFill(Color.DARKTURQUOISE);
        g.fillOval(p[0] - 15, p[1] - 15, 30, 30);
        g.setFill(Color.WHITE);
        g.fillText(a, p[0] - 5, p[1] + 5);
    }
}


private void drawGraphHighlighted(Set<String> visited) {
    drawGraph();
    GraphicsContext g = canvas.getGraphicsContext2D();


    for (String a : visited) {
        double[] p = positions.get(a);
        g.setFill(Color.LIME);
        g.fillOval(p[0] - 15, p[1] - 15, 30, 30);
        g.setFill(Color.BLACK);
        g.fillText(a, p[0] - 5, p[1] + 5);
    }
}
}