package com.josephsystems.arbolestaticopreo.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextArea;


public class HelloController {
    @FXML private Canvas canvas;
    @FXML private TextArea output;


    class Nodo{
        String v; Nodo i,d;
        Nodo(String x){ v=x; }
    }
    Nodo r;


    public void initialize(){
        r = new Nodo("A");
        r.i = new Nodo("B");
        r.d = new Nodo("C");
        r.i.i = new Nodo("D");
        r.i.d = new Nodo("E");
        dibujar();
    }


    void pre(Nodo n){
        if(n==null) return;
        output.appendText(n.v+" ");
        pre(n.i);
        pre(n.d);
    }


    @FXML void ejecutar(){ output.clear(); pre(r); }


    void dibujar(){
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0,0,600,400);
        g.strokeText("A",300,50);
        g.strokeLine(300,55,200,120);
        g.strokeLine(300,55,400,120);
        g.strokeText("B",200,140);
        g.strokeText("C",400,140);
        g.strokeLine(200,145,150,200);
        g.strokeLine(200,145,250,200);
        g.strokeText("D",150,220);
        g.strokeText("E",250,220);
    }
}