package com.josephsystems.grafodinamico04;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import java.util.*;


public class HelloController {
    @FXML
    private TextField nodoA;
    @FXML
    private TextField nodoB;
    @FXML
    private Canvas canvas;


    private final Map<String, List<String>> graph = new HashMap<>();
    private final Random r = new Random();
    private final Map<String, double[]> positions = new HashMap<>();


    @FXML
    public void initialize() {
        drawGraph();
    }


    @FXML
    private void agregarNodo() {
        String a = nodoA.getText();
        if (!a.isEmpty() && !graph.containsKey(a)) {
            graph.put(a, new ArrayList<>());
            positions.put(a, new double[]{50 + r.nextInt(400), 50 + r.nextInt(300)});
            drawGraph();
        }
    }


    @FXML
    private void agregarArista() {
        String a = nodoA.getText();
        String b = nodoB.getText();
        if (graph.containsKey(a) && graph.containsKey(b)) {
            graph.get(a).add(b);
            drawGraph();
        }
    }


    @FXML
    private void ejecutarDFS() {
        if (graph.isEmpty()) return;
        String start = graph.keySet().iterator().next();
        Set<String> visited = new HashSet<>();
        dfs(start, visited);
        drawGraphHighlighted(visited);
    }

    private void drawGraphHighlighted(Set<String> visited) {
        
    }

    private void dfs(String current, Set<String> visited) {
        visited.add(current);
        for (String next : graph.get(current)) {
            if (!visited.contains(next)) dfs(next, visited);
        }
    }


    private void drawGraph() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());


        for (String a : graph.keySet()) {
            double[] pA = positions.get(a);
            for (String b : graph.get(a)) {
                double[] pB = positions.get(b);
                g.setStroke(Color.BLACK);
                g.strokeLine(pA[0], pA[1], pB[0], pB[1]);
            }
        }

    }
}