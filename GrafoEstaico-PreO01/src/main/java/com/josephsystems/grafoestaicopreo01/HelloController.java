package com.josephsystems.grafoestaicopreo01;

import javafx.fxml.FXML; import javafx.scene.canvas.Canvas; import javafx.scene.canvas.GraphicsContext; import javafx.scene.control.TextArea;
import java.util.*;
public class HelloController {
    @FXML Canvas canvas; @FXML TextArea output;
    Map<String, List<String>> g = new HashMap<>();
    Map<String,double[]> pos = new HashMap<>();
    public void initialize(){
// nodes
        g.put("A", Arrays.asList("B","D"));
        g.put("B", Arrays.asList("A","C"));
        g.put("C", Arrays.asList("B","E"));
        g.put("D", Arrays.asList("A","E"));
        g.put("E", Arrays.asList("D","C"));
        pos.put("A", new double[]{150,100}); pos.put("B", new double[]{300,70}); pos.put("C", new double[]{450,100});
        pos.put("D", new double[]{220,220}); pos.put("E", new double[]{400,220});
        draw();
    }
    void dfs(String s, Set<String> vis){ if(vis.contains(s)) return; vis.add(s); output.appendText(s+" "); for(String nei: g.getOrDefault(s, Collections.emptyList())) dfs(nei,vis); }
    @FXML void runDFS(){ output.clear(); dfs("A", new LinkedHashSet<>()); }
    void draw(){ GraphicsContext gc=canvas.getGraphicsContext2D(); gc.clearRect(0,0,800,400);
// draw edges
        for(String u: g.keySet()) for(String v: g.get(u)){
            double[] pu=pos.get(u), pv=pos.get(v); gc.strokeLine(pu[0],pu[1],pv[0],pv[1]); }
// draw nodes
        for(String n: pos.keySet()){ double[] p=pos.get(n); gc.strokeOval(p[0]-20,p[1]-20,40,40); gc.strokeText(n,p[0]-4,p[1]+4); }
    }
}