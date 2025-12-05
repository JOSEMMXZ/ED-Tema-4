package com.josephsystems.arbolestaticoposto5;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class HelloController {

    @FXML
    private Canvas canvas;

    @FXML
    private TextArea output;

    // ------------------------------
    // CLASE NODO
    // ------------------------------
    class Nodo {
        String valor;
        Nodo izq, der;

        Nodo(String v) {
            valor = v;
        }
    }

    private Nodo raiz;

    // ------------------------------
    // INICIALIZAR ÁRBOL
    // ------------------------------
    public void initialize() {
        raiz = new Nodo("Z");
        raiz.izq = new Nodo("P");
        raiz.der = new Nodo("T");
        raiz.izq.izq = new Nodo("N");
        raiz.izq.der = new Nodo("Q");

        dibujarArbol();
    }

    // ------------------------------
    // RECORRIDO POSTORDEN
    // ------------------------------
    private void postorden(Nodo nodo) {
        if (nodo == null) return;

        postorden(nodo.izq);
        postorden(nodo.der);
        output.appendText(nodo.valor + " ");
    }

    @FXML
    private void ejecutar() {
        output.clear();
        postorden(raiz);
    }

    // ------------------------------
    // DIBUJAR ÁRBOL EN CANVAS
    // ------------------------------
    private void dibujarArbol() {
        GraphicsContext g = canvas.getGraphicsContext2D();

        // Limpiar
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        g.setStroke(Color.BLACK);
        g.setFont(new Font(20));

        // Líneas
        g.strokeLine(300, 60, 200, 150);  // Z -> P
        g.strokeLine(300, 60, 400, 150);  // Z -> T
        g.strokeLine(200, 150, 150, 240); // P -> N
        g.strokeLine(200, 150, 250, 240); // P -> Q

        // Nodos
        dibujarNodo(g, "Z", 300, 60);
        dibujarNodo(g, "P", 200, 150);
        dibujarNodo(g, "T", 400, 150);
        dibujarNodo(g, "N", 150, 240);
        dibujarNodo(g, "Q", 250, 240);
    }

    private void dibujarNodo(GraphicsContext g, String valor, double x, double y) {
        g.setFill(Color.web("#ffb347"));
        g.fillOval(x - 20, y - 20, 40, 40);

        g.setStroke(Color.BLACK);
        g.strokeOval(x - 20, y - 20, 40, 40);

        g.setFill(Color.BLACK);
        g.fillText(valor, x - 5, y + 5);
    }
}
