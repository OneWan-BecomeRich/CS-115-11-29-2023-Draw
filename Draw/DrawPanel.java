package Draw;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.Stroke;
import javax.swing.JPanel;
import java.awt.geom.*;

/**
 * Class used to create a DrawPanel where shapes will be drawn by the programmer (via code).
 * 
 * @author Jared N. Plumb
 * @version 1.0
 * @since 2019-11-26
 * @Minor modifications by Jeff Light
 * @since 2019-12-01
 */
public class DrawPanel extends JPanel {
	//Attributes
	private static final long serialVersionUID = 6311020027600344213L;

	public DrawPanel() {
		this.setPreferredSize(new Dimension(1600, 900));	//Sets the dimensions of the DrawPanel.  Change this if your screen doesn't support this size.
		this.setOpaque(true);
		this.setBackground(Color.WHITE);			//Sets the background of the DrawPanel LIGHT_GRAY.  You may change this if desired.
	}
	
	
	/**
	 * Overrides the JComponent.paintComponent method.
	 * EVERYTHING that gets drawn to the Component (which sits on the content frame of the JFrame) is drawn in this method.
	 * Draw12a
	 * Draw all your objects in the paintComponent method.
	 * Automatically called by the event handler whenever the screen needs to be redrawn.
	 * DO NOT CALL THIS METHOD MANUALLY
	 * 
	 * @param	g	//All drawing in Java must go through a Graphics object
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;			//Allows us to draw using both the Graphics class methods and the Graphics2D class methods

		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);	//Makes drawn shapes and fonts clearer
		
		/*
		 * Use this section to write your code.
		 * DrawShapes
		 * Draw at least 6 shapes in BOTH draw and fill formats using methods found in the Graphics class and/or the Graphics2D class.
		 * In other words, if you draw an empty rectangle, you should also draw a filled rectangle.  That counts as one (1) shape.
		 * The empty and filled versions of the shape should be at different orientations.
		 * One of the shapes MUST be a triangle.
		 * Each shape should be a different color.  An empty and a filled rectangle may be the same color, but they must be a different color from an empty and filled triangle.
		 * At least one of the colors should NOT be a standard color from the COLOR palette.
		 * Each empty shape should have a different stroke size.
		 * Be sure all shapes are located such that they can all be seen.
		 */
		
		g2.setColor(Color.orange);
		g2.setStroke(new BasicStroke(4));
		Ellipse2D.Double circle = new Ellipse2D.Double(450, 50, 300, 50);
		g2.draw(circle);
		Ellipse2D.Double circle2 = new Ellipse2D.Double(750, 50, 50, 300);
		g2.fill(circle2);
		
		
		
		g2.setColor(Color.gray);
		g2.setStroke(new BasicStroke(4));
		Ellipse2D.Double circle3 = new Ellipse2D.Double(550, 450, 100, 100);
		g2.draw(circle3);
		Ellipse2D.Double circle4 = new Ellipse2D.Double(750, 450, 100, 100);
		g2.fill(circle4);
		
		
		
		//Draw12a a rectangle
		g2.setColor(Color.blue);
		g2.setStroke(new BasicStroke(1));
		g2.drawRect(50, 50, 200, 100);
		g2.fillRect(300, 50, 100, 200);

		 

		//Draw12a a triangle
		g2.setColor(Color.red);
		g2.setStroke(new BasicStroke(3));
		int[] xPoints1 = {1000, 1100, 1200}; //Define the x cords for each point
		int[] yPoints1 = {250, 50, 250}; //Define the y cords for each point
		g2.drawPolygon(xPoints1, yPoints1, 3);
		
		int[] xPoints2 = {1300, 1300, 1500}; //Define the x cords for each point
		int[] yPoints2 = {250, 50, 150}; //Define the y cords for each point
		g2.fillPolygon(xPoints2, yPoints2, 3);
		
		g2.setColor(Color.black);
		g2.setStroke(new BasicStroke(8));
		int[] xPoints3 = {1000, 1100, 1200, 1200, 1100, 1000, 900, 900}; //Define the x cords for each point
		int[] yPoints3 = {400, 400, 450, 500, 550, 550, 500, 450}; //Define the y cords for each point
		g2.drawPolygon(xPoints3, yPoints3, 8);
		
		int[] xPoints4 = {1350, 1450, 1550, 1550, 1450, 1350, 1250, 1250}; //Define the x cords for each point
		int[] yPoints4 = {400, 400, 450, 500, 550, 550, 500, 450}; //Define the y cords for each point
		g2.fillPolygon(xPoints4, yPoints4, 8);
		 

		//Create a rounded rectangle object and draw it
		g2.setColor(Color.decode("808080"));
		g2.setStroke(new BasicStroke(4));
		var emptyRR = new RoundRectangle2D.Double(50, 350, 200, 100, 30, 30);
		g2.draw(emptyRR);
		
		var filltyRR = new RoundRectangle2D.Double(300, 350, 100, 200, 30, 30);
		double cx = filltyRR.getCenterX();
		double cy = filltyRR.getCenterY();
		g2.rotate(35,cx,cy);
		g2.fill(filltyRR);
		
		
		
//		g2.setColor(Color.red);
//		g2.setStroke(new BasicStroke(3));
//		int[] xPoints3 = {900, 1000, 1100}; //Define the x cords for each point
//		int[] yPoints3 = {300, 300, 350}; //Define the y cords for each point
//		g2.drawPolygon(xPoints3, yPoints3, 3);
//		
		
//		, 1100, 1000, 900, 800, 800
//		, 400, 450, 450, 400, 350
		
		

		
	}//end of method paintComponent(Graphics)

}//end of class DrawPanel