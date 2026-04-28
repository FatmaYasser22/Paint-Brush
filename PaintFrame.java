package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaintFrame extends JFrame {

    // Shapes
    public static final String SHAPE_LINE = "LINE";
    public static final String SHAPE_RECT = "RECT";
    public static final String SHAPE_OVAL = "OVAL";
    public static final String SHAPE_HEART = "HEART";
    public static final String SHAPE_FREE = "FREE";
    public static final String SHAPE_NONE = "NONE";

    private DrawingPanel drawingPanel;

    public PaintFrame() {

        setTitle("Paint Brush Project");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        drawingPanel = new DrawingPanel();

        add(createColorPanel(), BorderLayout.NORTH);
        add(createShapePanel(), BorderLayout.WEST);
        add(drawingPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // COLORS PANEL
    private JPanel createColorPanel() {

        JPanel panel = new JPanel(new FlowLayout());

        panel.add(new JLabel("Colors:"));

        addColorButton(panel, "Red", Color.RED);
        addColorButton(panel, "Green", Color.GREEN);
        addColorButton(panel, "Blue", Color.BLUE);
        addColorButton(panel, "Pink", Color.PINK);
        addColorButton(panel, "Yellow", Color.YELLOW);
        addColorButton(panel, "Orange", Color.ORANGE);
        addColorButton(panel, "Cyan", Color.CYAN);
        addColorButton(panel, "Purple", new Color(128, 0, 128));

        return panel;
    }

    private void addColorButton(JPanel panel, String name, Color color) {
        JButton btn = new JButton(name);
        btn.setBackground(color);
        btn.setForeground(Color.BLACK);

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.setCurrentColor(color);
                drawingPanel.setEraser(false);
            }
        });

        panel.add(btn);
    }

    // SHAPES & ACTIONS PANEL
    private JPanel createShapePanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1));

        panel.add(new JLabel("Shapes:"));

        addShapeButton(panel, "Line", SHAPE_LINE);
        addShapeButton(panel, "Rectangle", SHAPE_RECT);
        addShapeButton(panel, "Oval", SHAPE_OVAL);
        addShapeButton(panel, "Heart", SHAPE_HEART);
        addShapeButton(panel, "Free Hand", SHAPE_FREE);

        JButton eraserBtn = new JButton("Eraser");
        eraserBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.setEraser(true);
                drawingPanel.setShape(SHAPE_NONE);
            }
        });
        panel.add(eraserBtn);

        JCheckBox filledCheckBox = new JCheckBox("Filled");
        filledCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                drawingPanel.setFilled(filledCheckBox.isSelected());
            }
        });

        JCheckBox dottedCheckBox = new JCheckBox("Dotted");
        dottedCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                drawingPanel.setDotted(dottedCheckBox.isSelected());
            }
        });

        panel.add(filledCheckBox);
        panel.add(dottedCheckBox);

        panel.add(new JLabel("Actions:"));

        JButton clearBtn = new JButton("Clear All");
        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.clearAll();
            }
        });

        JButton undoBtn = new JButton("Undo");
        undoBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.undo();
            }
        });

        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.saveImage();
            }
        });

        JButton openBtn = new JButton("Open");
        openBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.openImage();
            }
        });

        panel.add(clearBtn);
        panel.add(undoBtn);
        panel.add(saveBtn);
        panel.add(openBtn);

        return panel;
    }

    private void addShapeButton(JPanel panel, String name, String shape) {
        JButton btn = new JButton(name);
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingPanel.setShape(shape);
                drawingPanel.setEraser(false);
            }
        });
        panel.add(btn);
    }
}
