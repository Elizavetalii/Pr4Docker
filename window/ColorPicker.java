import javax.swing.*;
import java.awt.*;

public class ColorPicker extends JFrame {
    private JPanel colorPanel;
    private JLabel hexLabel;
    private JSlider red, green, blue;

    public ColorPicker() {
        setTitle("Color Picker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLayout(new BorderLayout());
        colorPanel = new JPanel();
        colorPanel.setPreferredSize(new Dimension(400, 100));
        colorPanel.setBackground(new Color(128, 128, 128));

        hexLabel = new JLabel("#808080", JLabel.CENTER);
        hexLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        hexLabel.setOpaque(true);
        hexLabel.setBackground(Color.WHITE);
        hexLabel.setForeground(Color.BLACK);

        JPanel sliders = new JPanel(new GridLayout(3, 1));
        red = createSlider(128);
        green = createSlider(128);
        blue = createSlider(128);
        sliders.add(makeLabeledPanel("Red", red, Color.RED));
        sliders.add(makeLabeledPanel("Green", green, Color.GREEN));
        sliders.add(makeLabeledPanel("Blue", blue, Color.BLUE));

        add(colorPanel, BorderLayout.NORTH);
        add(hexLabel, BorderLayout.CENTER);
        add(sliders, BorderLayout.SOUTH);

        updateColor();
        setLocationRelativeTo(null);
    }

    private JPanel makeLabeledPanel(String name, JSlider slider, Color labelColor) {
        JPanel p = new JPanel(new BorderLayout());
        JLabel l = new JLabel(name);
        l.setForeground(labelColor);
        p.add(l, BorderLayout.WEST);
        p.add(slider, BorderLayout.CENTER);
        return p;
    }

    private JSlider createSlider(int value) {
        JSlider s = new JSlider(0, 255, value);
        s.addChangeListener(e -> updateColor());
        return s;
    }

    private void updateColor() {
        int r = red.getValue();
        int g = green.getValue();
        int b = blue.getValue();
        Color c = new Color(r, g, b);
        colorPanel.setBackground(c);
        hexLabel.setText(String.format("#%02X%02X%02X", r, g, b));

        double luminance = (0.299 * r + 0.587 * g + 0.114 * b) / 255;
        hexLabel.setForeground(luminance > 0.5 ? Color.BLACK : Color.WHITE);
        hexLabel.setBackground(luminance > 0.5 ? Color.WHITE : Color.BLACK);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ColorPicker().setVisible(true));
    }
}
