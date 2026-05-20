package edu.cmu.hcii.paint;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class PaintCanvas extends JPanel {

    Vector history;
    
    Vector paintObjects;

    private PaintObject temporaryObject;
    private PaintObject hoveringObject;

    private int canvasWidth;
    private int canvasHeight;
    
    public PaintCanvas(int initialWidth, int initialHeight) {
        
        setPreferredSize(new Dimension(initialWidth, initialHeight));
        
        paintObjects = new Vector();
        
        history = new Vector();
        
    }
    
    public void paintComponent(Graphics g) {
        
		((Graphics2D) g).addRenderingHints(
			new java.awt.RenderingHints(
				java.awt.RenderingHints.KEY_ANTIALIASING,
				java.awt.RenderingHints.VALUE_ANTIALIAS_ON));
        
        Rectangle clipBounds = g.getClipBounds();
        g.setColor(Color.white);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        Iterator paintObjectIterator = paintObjects.iterator();
        while(paintObjectIterator.hasNext())
			try {
		        ((PaintObject)paintObjectIterator.next()).paint((Graphics2D)g); 
			} catch(Exception e) { 
				System.err.println("The graphics context isn't a Graphics2D. No anti-aliasing!");
			}
        
        if(temporaryObject != null) temporaryObject.paint((Graphics2D)g);
        
		if(hoveringObject != null) {
			
			Rectangle rect = hoveringObject.getBoundingBox();
			g.setColor(Color.black);
			g.drawRect((int)rect.getX() - 1, (int)rect.getY() - 1, (int)rect.getWidth() + 2, (int)rect.getHeight() + 2);
			hoveringObject.paint((Graphics2D)g);
			
		}
        
    }
    
    public int sizeOfHistory() { return history.size(); }
    
    public void setTemporaryObject(PaintObject temporaryObject) {
        
        this.temporaryObject = temporaryObject;
        if (temporaryObject != null) {
            updateCanvasDimensions(temporaryObject.getBoundingBox());
        }
        repaint();
        
    }
    
    public void setHoveringObject(PaintObject hoveringObject) {
    	
    	this.hoveringObject = hoveringObject;
    	repaint();
    	
    }
    
    public void addPaintObject(PaintObject newObject) {
        
        history.addElement(new Vector(paintObjects));
        paintObjects.addElement(newObject);
        updateCanvasDimensions(newObject.getBoundingBox());
        repaint();
        
    }
    
    public void clear() {
        
        history.addElement(new Vector(paintObjects));
        paintObjects.removeAllElements();
        repaint();

    }

    public void undo() { 
        
        paintObjects = (Vector)history.lastElement();
        history.removeElement(history.lastElement());
        
    }

    private void updateCanvasDimensions(Rectangle bounds) {
        int farX = (int) (bounds.getX() + bounds.getWidth());
        int farY = (int) (bounds.getY() + bounds.getHeight());

        boolean sizeChanged = false;
        if (farX > canvasWidth) {
            canvasWidth = farX + 50; // Added padding to feel smoother
            sizeChanged = true;
        }
        if (farY > canvasHeight) {
            canvasHeight = farY + 50; // Added padding to feel smoother
            sizeChanged = true;
        }

        if (sizeChanged) {
            setPreferredSize(new Dimension(canvasWidth, canvasHeight));
            revalidate(); // Instructs JScrollPane to update its scrollbars
        }
    }


}
