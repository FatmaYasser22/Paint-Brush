package project;

import java.awt.Color;
import java.awt.Graphics2D;

// Represents a single shape in the drawing.

public class ShapeData {

    int x1, y1, x2, y2;
    Color color;
    String type;
    boolean filled;
    boolean dotted;

    public ShapeData(int x1, int y1, int x2, int y2, Color color, String type, boolean filled, boolean dotted) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.color = color;
        this.type = type;
        this.filled = filled;
        this.dotted = dotted;
    }

    public void draw(Graphics2D g) {
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        int w = Math.abs(x1 - x2);
        int h = Math.abs(y1 - y2);

        if (type.equals(PaintFrame.SHAPE_LINE)) {
            g.drawLine(x1, y1, x2, y2);
        }
        else if (type.equals(PaintFrame.SHAPE_RECT)) {
            if (filled)
                g.fillRect(x, y, w, h);
            else
                g.drawRect(x, y, w, h);
        }
        else if (type.equals(PaintFrame.SHAPE_OVAL)) {
            if (filled)
                g.fillOval(x, y, w, h);
            else
                g.drawOval(x, y, w, h);
        }
        else if (type.equals(PaintFrame.SHAPE_HEART)) {
            int[] xPoints = {x + w/2, x, x + w/4, x + w/2, x + 3*w/4, x + w};
            int[] yPoints = {y + h, y + h/3, y, y + h/3, y, y + h/3};

            if (filled)
                g.fillPolygon(xPoints, yPoints, xPoints.length);
            else
                g.drawPolygon(xPoints, yPoints, xPoints.length);
        }
    }
}
