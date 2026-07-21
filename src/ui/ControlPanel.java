package ui;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import model.Wave;
public class ControlPanel extends JPanel {
    private final JLabel ampValue;
    private final JLabel freqValue;
    private final JLabel speedValue;
    public ControlPanel(Wave wave, Timer timer) {
        setPreferredSize(new Dimension(250, 700));
        setBackground(new Color(28, 28, 40));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel("CONTROL PANEL");
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        add(heading);
        add(Box.createVerticalStrut(30));
        //-----------------------------
        // Amplitude
        //-----------------------------
        JLabel ampLabel = createLabel("Amplitude");
        ampValue = createValueLabel("80");
        JSlider ampSlider = createSlider(20, 150, 80);
        ampSlider.addChangeListener(e -> {
            wave.setAmplitude(ampSlider.getValue());
            ampValue.setText(String.valueOf(ampSlider.getValue()));
        });

        add(ampLabel);
        add(ampSlider);
        add(ampValue);
        add(Box.createVerticalStrut(20));

        //-----------------------------
        // Frequency
        //-----------------------------

        JLabel freqLabel = createLabel("Frequency");
        freqValue = createValueLabel("0.03");
        JSlider freqSlider = createSlider(1, 10, 3);
        freqSlider.addChangeListener(e -> {
            double value = freqSlider.getValue() / 100.0;
            wave.setFrequency(value);
            freqValue.setText(String.format("%.2f", value));
        });

        add(freqLabel);
        add(freqSlider);
        add(freqValue);
        add(Box.createVerticalStrut(20));

        //-----------------------------
        // Speed
        //-----------------------------
        JLabel speedLabel = createLabel("Speed");
        speedValue = createValueLabel("4");
        JSlider speedSlider = createSlider(1, 15, 4);
        speedSlider.addChangeListener(e -> {
            wave.setSpeed(speedSlider.getValue());
            speedValue.setText(String.valueOf(speedSlider.getValue()));
        });
        add(speedLabel);
        add(speedSlider);
        add(speedValue);
        add(Box.createVerticalGlue());

        //-----------------------------
        // Buttons
        //-----------------------------

        JButton start = createButton("▶ Start");
        JButton pause = createButton("⏸ Pause");
        JButton reset = createButton("↺ Reset");
        start.addActionListener(e -> timer.start());
        pause.addActionListener(e -> timer.stop());
        reset.addActionListener(e -> {
            wave.reset();
            timer.restart();
        });

        add(start);
        add(Box.createVerticalStrut(10));
        add(pause);
        add(Box.createVerticalStrut(10));
        add(reset);

    }

    //-------------------------------------------------

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        return label;
    }

    //-------------------------------------------------

    private JLabel createValueLabel(String value) {
        JLabel label = new JLabel(value);
        label.setForeground(new Color(0,255,255));
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return label;
    }

    //-------------------------------------------------

    private JSlider createSlider(int min, int max, int value) {
        JSlider slider = new JSlider(min,max,value);
        slider.setBackground(new Color(28,28,40));
        slider.setForeground(Color.WHITE);
        return slider;
    }

    //-------------------------------------------------

    private JButton createButton(String text){
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(180,40));
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI",Font.BOLD,14));
        return button;
    }

}