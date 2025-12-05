package com.josephsystems.grafoestaicopreo02;

import javafx.fxml.FXML; import javafx.scene.canvas.Canvas; import javafx.scene.canvas.GraphicsContext; import javafx.scene.control.*;
import java.util.*;


public class HelloController {
    @FXML Canvas canvas; @FXML TextField nodeField, fromField, toField; @FXML TextArea output;
    Map<String, List<String>> g = new LinkedHashMap<>(); Map<String,double[]> pos=new LinkedHashMap<>();
    Random rnd=new Random();
    public void initialize(){ draw(); }
    @FXML void addNode(){ String name=nodeField.getText().trim(); if(name.isEmpty()) return; if(g.containsKey(name)) return; g.put(name,new ArrayList<>());
        pos.put(name, new double[]{50 + rnd.nextDouble()*700, 50 + rnd.nextDouble()*300}); nodeField.clear(); draw(); }
    @FXML void addEdge(){ String a=fromField.getText().trim(), b=toField.getText().trim(); if(!g.containsKey(a)||!g.containsKey(b)) return; g.get(a).add(b); g.get(b).add(a); fromField.clear(); toField.clear(); draw(); }
    void dfs(String s, Set<String> vis){ if(vis.contains(s)) return; vis.add(s); output.appendText(s+" "); for(String n: g.getOrDefault(s,Collections.emptyList())) dfs(n,vis); }
    @FXML void runDFS(){ output.clear(); if(g.isEmpty()) return; dfs(g.keySet().iterator().next(), new LinkedHashSet<>()); }
    void draw(){ GraphicsContext gc=canvas.getGraphicsContext2D(); gc.clearRect(0,0,800,400);
        for(String u: g.keySet()) for(String v: g.get(u)){
            double[] pu=pos.get(u), pv=pos.get(v); if(pu!=null && pv!=null) gc.strokeLine(pu[0],pu[1],pv[0],pv[1]); }
        for(String n: pos.keySet()){ double[] p=pos.get(n); gc.strokeOval(p[0]-18,p[1]-18,36,36); gc.strokeText(n,p[0]-4,p[1]+4); }
    }
}