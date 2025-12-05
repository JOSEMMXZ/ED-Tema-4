package com.josephsystems.grafodinamico03;

import javafx.fxml.FXML;
import javafx.scene.canvas.*;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import java.util.*;


public class HelloController {
    @FXML private Canvas canvas;
    @FXML private TextField nodoInput, origenInput, destinoInput, inicioBFS;
    @FXML private TextArea output;

private Map<String, List<String>> grafo = new HashMap<>();
private Map<String, double[]> posiciones = new HashMap<>();


public void initialize(){ refrescarCanvas(); }


@FXML
void agregarNodo(){
    String n = nodoInput.getText().trim();
    if(n.isEmpty()) return;
    grafo.putIfAbsent(n, new ArrayList<>());
    posiciones.put(n, new double[]{ 100 + Math.random()*400, 80 + Math.random()*250 });
    nodoInput.clear(); refrescarCanvas();
}


@FXML
void agregarArista(){
    String o = origenInput.getText().trim();
    String d = destinoInput.getText().trim();
    if(!grafo.containsKey(o) || !grafo.containsKey(d)) return;
    grafo.get(o).add(d);
    origenInput.clear(); destinoInput.clear();
    refrescarCanvas();
}


@FXML
void ejecutarBFS(){
    String start = inicioBFS.getText().trim();
    if(!grafo.containsKey(start)) return;
    output.clear();


    Queue<String> q = new LinkedList<>();
    Set<String> visitados = new HashSet<>();


    q.add(start);
    visitados.add(start);


    while(!q.isEmpty()){
        String nodo = q.poll();
        output.appendText(nodo + " ");
        for(String v : grafo.get(nodo)){
            if(!visitados.contains(v)){
                visitados.add(v);
                q.add(v);
            }
        }
    }
}


private void refrescarCanvas(){
    GraphicsContext g = canvas.getGraphicsContext2D();
    g.setFill(Color.WHITE);
    g.fillRect(0,0,600,350);
    g.setStroke(Color.BLACK);


    for(String o : grafo.keySet()){
        double[] p1 = posiciones.get(o);
        for(String d : grafo.get(o)){
            double[] p2 = posiciones.get(d);
            g.strokeLine(p1[0], p1[1], p2[0], p2[1]);
        }
    }
    for(String n : posiciones.keySet()){
        double[] p = posiciones.get(n);
        g.setFill(Color.rgb(255,180,120));
        g.fillOval(p[0]-20, p[1]-20, 40, 40);
        g.setStroke(Color.BLACK);
        g.strokeOval(p[0]-20, p[1]-20, 40, 40);
        g.setFill(Color.BLACK);
        g.fillText(n, p[0]-5, p[1]+5);
    }
}
}