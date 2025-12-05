package com.josephsystems.grafos_1.Controller;

import com.josephsystems.grafos_1.Entity.NodeGraph;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

import java.util.ArrayList;

public class GraphController {

    @FXML
    private Pane paneGraph;

    @FXML
    private Button btnClear;

    private ArrayList<NodeGraph> nodes = new ArrayList<>();
    private NodeGraph selectedNode = null;

    @FXML
    public void initialize() {

        // Evento para agregar NODOS al hacer clic
        paneGraph.setOnMouseClicked(event -> {
            addNode(event);
        });

        // Limpiar grafo
        btnClear.setOnAction(e -> {
            nodes.clear();
            paneGraph.getChildren().clear();
        });
    }

    private void addNode(MouseEvent event) {
        double x = event.getX();
        double y = event.getY();

        NodeGraph newNode = new NodeGraph(x, y);
        nodes.add(newNode);

        Circle circle = newNode.getCircle();
        paneGraph.getChildren().add(circle);

        // Evento para seleccionar nodos
        circle.setOnMouseClicked(ev -> {
            ev.consume(); // evita crear otro nodo encima

            if (selectedNode == null) {
                selectedNode = newNode;
                circle.setFill(Color.YELLOW);  // seleccionado
            } else {
                // conectar nodos
                connectNodes(selectedNode, newNode);

                selectedNode.getCircle().setFill(Color.CYAN);
                selectedNode = null;
            }
        });
    }

    // Línea para conectar nodos
    private void connectNodes(NodeGraph n1, NodeGraph n2) {
        Line line = new Line(
                n1.getX(), n1.getY(),
                n2.getX(), n2.getY()
        );
        line.setStroke(Color.WHITE);
        line.setStrokeWidth(2);

        paneGraph.getChildren().add(0, line); // detrás de los nodos
    }
}