package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

// Panel responsible for drawing shapes and handling mouse events.
// Stores drawn shapes in ArrayList.

public class DrawingPanel extends JPanel
        implements MouseListener, MouseMotionListener {

    private ArrayList<ShapeData> shapes = new ArrayList<>();
    private ArrayList<ShapeData> undoStack = new ArrayList<>();

    private int startX, startY, endX, endY;

    private Color currentColor = Color.BLACK;
    private String currentShape = PaintFrame.SHAPE_LINE;
    private boolean filled = false;
    private boolean dotted = false;
    private boolean eraser = false;

    private BufferedImage loadedImage = null; // For Open image

    public DrawingPanel() {
        setBackground(Color.WHITE);
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    // UI controls
    public void setCurrentColor(Color c)
    {
        currentColor = c;
    }

    public void setShape(String s)
    {
        currentShape = s;
    }

    public void setFilled(boolean f)
    {
        filled = f;
    }

    public void setDotted(boolean d)
    {
        dotted = d;
    }

    public void setEraser(boolean e)
    {
        eraser = e;
    }

    // Clear all shapes
    public void clearAll() {
        shapes.clear();
        undoStack.clear();
        repaint();
    }

    // Undo last action
    public void undo() {
        if (!shapes.isEmpty()) {
            ShapeData last = shapes.remove(shapes.size() - 1);
            undoStack.add(last);
            repaint();
        }
    }

    // Save current drawing as PNG
    public void saveImage() {
        BufferedImage image = new BufferedImage(
                getWidth(),
                getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        Graphics2D g2 = image.createGraphics();
        paint(g2);
        g2.dispose();

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Image");

        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            String path = file.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".png")) {
                file = new File(path + ".png");
            }

            try {
                ImageIO.write(image, "png", file);
                JOptionPane.showMessageDialog(this, "Image saved as PNG \u2714"); //(✔)
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Open image
    public void openImage() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                loadedImage = ImageIO.read(file);
                repaint();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error Opening File!");
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw loaded image first if exists
        if (loadedImage != null) {
            g.drawImage(loadedImage, 0, 0, null);
        }

        Graphics2D g2 = (Graphics2D) g;

        for (ShapeData s : shapes) {
            g2.setColor(s.color);

            if (s.dotted) {
                float[] dash = {5f};
                g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, dash, 0f));
            } else {
                g2.setStroke(new BasicStroke(2));
            }

            s.draw(g2);
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();

        if (currentShape.equals(PaintFrame.SHAPE_FREE)) {
            shapes.add(new ShapeData(startX, startY, x, y, currentColor, PaintFrame.SHAPE_LINE, filled, dotted));
            startX = x;
            startY = y;
            repaint();
        } else if (eraser) {
            shapes.add(new ShapeData(startX, startY, x, y, Color.WHITE, PaintFrame.SHAPE_LINE, false, false));
            startX = x;
            startY = y;
            repaint();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        startX = e.getX();
        startY = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (!currentShape.equals(PaintFrame.SHAPE_FREE) && !eraser) {
            endX = e.getX();
            endY = e.getY();
            shapes.add(new ShapeData(startX, startY, endX, endY, currentColor, currentShape, filled, dotted));
            repaint();
        }
    }


    public void mouseClicked(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
    public void mouseMoved(MouseEvent e) {}
}
