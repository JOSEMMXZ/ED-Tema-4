package com.josephsystems.demo1arbolestaticoino3;

import javafx.fxml.FXML; import javafx.scene.canvas.Canvas; import javafx.scene.canvas.GraphicsContext; import javafx.scene.control.TextArea;
public class HelloController {
    @FXML Canvas canvas; @FXML TextArea output;
    class N{String v; N l,r; N(String s){v=s;}}
    N root;
    public void initialize(){ root=new N("F"); root.l=new N("B"); root.r=new N("G"); root.l.l=new N("A"); root.l.r=new N("D"); draw(); }
    void in(N n){ if(n==null) return; in(n.l); output.appendText(n.v+" "); in(n.r); }
    @FXML void runIn(){ output.clear(); in(root); }
    void draw(){ GraphicsContext g=canvas.getGraphicsContext2D(); g.clearRect(0,0,800,400);
        g.strokeOval(360,20,60,60); g.strokeText("F",390,55);
        g.strokeLine(390,80,200,160); g.strokeLine(390,80,520,160);
        g.strokeOval(180,150,50,50); g.strokeText("B",205,185);
        g.strokeOval(500,150,50,50); g.strokeText("G",525,185);
        g.strokeLine(205,200,140,260); g.strokeLine(205,200,260,260);
        g.strokeOval(120,240,40,40); g.strokeText("A",135,265);
        g.strokeOval(240,240,40,40); g.strokeText("D",255,265);
    }
}