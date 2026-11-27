package edu.focusforge.ui;
import javax.swing.*;
import java.awt.*;
/** Rounded green gradient surface shared by dashboard cards and focus surfaces. */
public class GradientPanel extends JPanel {
 private final Color first, second;
 private final Integer variant;
 public GradientPanel(LayoutManager layout){this(layout,null,null,null);}
 public GradientPanel(LayoutManager layout, int variant){this(layout,null,null,variant);}
 public GradientPanel(LayoutManager layout, Color first, Color second){this(layout,first,second,null);}
 private GradientPanel(LayoutManager layout, Color first, Color second, Integer variant){super(layout);this.first=first;this.second=second;this.variant=variant;setOpaque(false);}
 @Override protected void paintComponent(Graphics g){
  if(variant!=null){Color[] pair=ThemeManager.statGradient(variant);ThemeManager.paintGradient(g,this,pair[0],pair[1]);}
  else if(first==null||second==null)ThemeManager.paintGradient(g,this,ThemeManager.panelGradientStart(),ThemeManager.panelGradientEnd());
  else ThemeManager.paintGradient(g,this,first,second);
  super.paintComponent(g);
 }
}
