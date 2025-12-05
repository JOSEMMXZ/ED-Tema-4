package com.josephsystems.arbolestaticopreo2;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextArea;

public class HelloController{

    @FXML Canvas canvas;
    @FXML TextArea output;
    class Nodo{String v; Nodo l,r; Nodo(String s){v=s;}}
    Nodo root;
    public void initialize(){ root=new Nodo("M"); root.l=new Nodo("H"); root.r=new Nodo("T"); root.l.l=new Nodo("A"); root.l.r=new Nodo("K"); draw(); }
    void pre(Nodo n){ if(n==null) return; output.appendText(n.v+" "); pre(n.l); pre(n.r); }
    @FXML void runPre(){ output.clear(); pre(root); }
    void draw(){ GraphicsContext g=canvas.getGraphicsContext2D(); g.clearRect(0,0,800,400);
        g.strokeOval(370,20,60,60); g.strokeText("M",400,55);
        g.strokeLine(400,80,250,160); g.strokeLine(420,80,560,160);
        g.strokeOval(230,150,50,50); g.strokeText("H",255,185);
        g.strokeOval(550,150,50,50); g.strokeText("T",575,185);
        g.strokeLine(255,200,200,260); g.strokeLine(255,200,320,260);
        g.strokeOval(180,240,40,40); g.strokeText("A",195,265);
        g.strokeOval(300,240,40,40); g.strokeText("K",315,265);
    }
}