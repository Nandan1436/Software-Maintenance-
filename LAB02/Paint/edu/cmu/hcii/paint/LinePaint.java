package edu.cmu.hcii.paint;
import java.awt.*;

public class LinePaint extends PaintObject {

    private Point start;
    private Point end;

    public void define(Point[] points) {
        start = points[0];
        end = points[points.length - 1];
    }

    public double getStartX() { return start.getX(); }
    public double getStartY() { return start.getY(); }
    public double getEndX()   { return end.getX(); }
    public double getEndY()   { return end.getY(); }

    public Rectangle getBoundingBox() {
        int x = (int) Math.min(start.getX(), end.getX());
        int y = (int) Math.min(start.getY(), end.getY());
        int w = (int) Math.abs(end.getX() - start.getX());
        int h = (int) Math.abs(end.getY() - start.getY());
        return new Rectangle(x, y, w, h);
    }

    public void paint(Graphics2D g) {
        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(thickness));
        g.setColor(color);
        g.drawLine((int)start.getX(), (int)start.getY(),
                (int)end.getX(),   (int)end.getY());
        g.setStroke(oldStroke);
    }
}