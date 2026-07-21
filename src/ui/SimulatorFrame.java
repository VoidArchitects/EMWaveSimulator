package ui;
import java.awt.BorderLayout;
import javax.swing.JFrame;
public class SimulatorFrame extends JFrame {
    public SimulatorFrame() {
        setTitle("Electromagnetic Wave Simulator");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        WavePanel panel = new WavePanel();
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(new ControlPanel(panel.getWave(), panel.getTimer()),
                BorderLayout.EAST);
        setVisible(true);
    }
}