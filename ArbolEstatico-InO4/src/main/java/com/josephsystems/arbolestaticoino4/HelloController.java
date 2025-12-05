package com.josephsystems.arbolestaticoino4;

import javafx.fxml.FXML; import javafx.scene.canvas.Canvas; import javafx.scene.canvas.GraphicsContext; import javafx.scene.control.TextArea;

public class HelloController{
    @FXML Canvas canvas; @FXML TextArea output;
    class Node{String v; Node l,r; Node(String s){v=s;}}
    Node root;
    public void initialize(){ root=new Node("R"); root.l=new Node("C"); root.r=new Node("U"); root.l.l=new Node("A"); root.l.r=new Node("L"); draw(); }
    void in(Node n){ if(n==null) return; in(n.l); output.appendText(n.v+" "); in(n.r); }
    @FXML void runIn(){ output.clear(); in(root); }
    void draw(){ GraphicsContext g=canvas.getGraphicsContext2D(); g.clearRect(0,0,800,400);
        g.strokeOval(360,20,60,60); g.strokeText("R",390,55);
        g.strokeLine(390,80,240,160); g.strokeLine(410,80,540,160);
        g.strokeOval(220,150,50,50); g.strokeText("C",245,185);
        g.strokeOval(520,150,50,50); g.strokeText("U",545,185);
        g.strokeLine(245,200,190,260); g.strokeLine(245,200,300,260);
        g.strokeOval(170,240,40,40); g.strokeText("A",185,265);
        g.strokeOval(280,240,40,40); g.strokeText("L",295,265);
    }
}