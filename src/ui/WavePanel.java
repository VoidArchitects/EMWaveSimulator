package ui;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import model.Wave;

public class WavePanel extends JPanel implements ActionListener {
    private final Wave wave;
    private final Timer timer;
    public WavePanel() {
        setBackground(Color.WHITE);
        wave = new Wave();
        timer = new Timer(20, this);
        timer.start();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        wave.update();
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        drawBackground(g2);
        drawGrid(g2);
        drawAxes(g2);
        drawElectricField(g2);
        drawMagneticField(g2);
        drawLabels(g2);
        drawInfoPanel(g2);
        drawStatus(g2);
        drawFooter(g2);
        g2.setColor(new Color(100,100,120));
        g2.drawRect(5,5,getWidth()-11,getHeight()-11);
    }
    private void drawGrid(Graphics2D g2) {
        g2.setColor(new Color(60,60,75,120));
        for(int x=0;x<getWidth();x+=50)
            g2.drawLine(x,0,x,getHeight());
        for(int y=0;y<getHeight();y+=50)
            g2.drawLine(0,y,getWidth(),y);
    }

    private void drawBackground(Graphics2D g2) {
        GradientPaint gradient = new GradientPaint(
                0,
                0,
                new Color(15,20,35),
                0,
                getHeight(),
                new Color(30,35,55)
        );
        g2.setPaint(gradient);
        g2.fillRect(0,0,getWidth(),getHeight());
    }

    private void drawAxes(Graphics2D g2) {
        int centerY = getHeight() / 2;
        g2.setStroke(new BasicStroke(2));
        g2.setColor(new Color(120, 255, 120));
        // X Axis
        g2.drawLine(50, centerY, getWidth() - 70, centerY);
        Polygon arrow = new Polygon();

        arrow.addPoint(getWidth() - 70, centerY);
        arrow.addPoint(getWidth() - 82, centerY - 7);
        arrow.addPoint(getWidth() - 82, centerY + 7);
        g2.fillPolygon(arrow);
        // Y Axis
        g2.drawLine(70, getHeight() - 100, 70, 100);
        Polygon up = new Polygon();
        up.addPoint(70, 100);
        up.addPoint(64, 112);
        up.addPoint(76, 112);
        g2.fillPolygon(up);
        g2.setColor(Color.WHITE);
        g2.drawString("Y", 55, 90);
        g2.drawString("X", getWidth() - 55, centerY + 20);
        g2.drawString("Z", 95, centerY + 155);
        g2.setStroke(new BasicStroke(1));
    }
    private void drawElectricField(Graphics2D g2) {
    int centerY = getHeight() / 2;
    drawWave(g2, new Color(0, 180, 255, 40), 8f, centerY);
    drawWave(g2, new Color(0, 180, 255, 120), 5f, centerY);
    drawWave(g2, new Color(0, 255, 255), 2f, centerY);
    }
    private void drawWave(Graphics2D g2, Color color, float strokeWidth, int centerY) {
        g2.setColor(color);
        g2.setStroke(new BasicStroke(strokeWidth));
        int previousX = 50;
        int previousY = centerY;
        for (int x = 51; x < getWidth() - 70; x++) {
            double angle =
                    x * wave.getFrequency()
                            - Math.toRadians(wave.getPhase());
            int y = centerY -
                    (int) (wave.getAmplitude() * Math.sin(angle));
            g2.drawLine(previousX, previousY, x, y);
            previousX = x;
            previousY = y;
    }

    g2.setStroke(new BasicStroke(1));
}

    private void drawMagneticField(Graphics2D g2) {
        int centerY = getHeight() / 2;
        g2.setColor(new Color(255,90,90));
        g2.setFont(new Font("Segoe UI Symbol", Font.BOLD, 18));
        int offset = (int)(wave.getPhase() * 2) % 45;
        for (int x = 80 - offset; x < getWidth() - 80; x += 45) {
            double angle = x * wave.getFrequency()
                    - Math.toRadians(wave.getPhase());
            double value = Math.sin(angle);
            if (value >= 0) {
                g2.drawOval(x, centerY + 130, 18, 18);
                g2.drawString("•", x + 6, centerY + 144);
            } else {
                g2.drawOval(x, centerY + 130, 18, 18);
                g2.drawLine(x + 4, centerY + 134,
                        x + 14, centerY + 144);
                g2.drawLine(x + 14, centerY + 134,
                        x + 4, centerY + 144);
            }
        }
    }
    private void drawLabels(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 24));
        g2.drawString("Electromagnetic Wave Simulator", 250, 35);
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        g2.setColor(new Color(180, 180, 180));
        g2.drawString("Visualization of Electromagnetic Wave Propagation", 275, 58);
        g2.setColor(new Color(0, 255, 255));
        g2.drawString("Electric Field (E) : Oscillates along Y-axis",60,80);
        g2.setColor(Color.RED);
        g2.drawString("Magnetic Field (B) : Along Z-axis",60,getHeight()-45);
        g2.setColor(Color.GREEN);
        g2.drawString("Wave Propagates along X-axis", getWidth() - 280, getHeight() / 2 - 15);
    }
    private void drawInfoPanel(Graphics2D g2) {
        int width = 220;
        int height = 120;
        int x = getWidth() - width - 20;
        int y = 20;
        g2.setColor(new Color(40, 40, 55, 220));
        g2.fillRoundRect(x, y, width, height, 20, 20);
        g2.setColor(Color.WHITE);
        g2.drawRoundRect(x, y, width, height, 20, 20);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        g2.drawString("Wave Properties", x + 35, y + 25);
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        g2.drawString("Amplitude : " + (int) wave.getAmplitude(), x + 15, y + 50);
        g2.drawString(
                String.format("Frequency : %.2f", wave.getFrequency()),
                x + 15,
                y + 70);
        g2.drawString(
                "Speed : " + (int) wave.getSpeed(),
                x + 15,
                y + 90);
        g2.drawString(
                "Phase : " + (int) wave.getPhase() + "°",
                x + 15,
                y + 110);
    }
    private void drawFooter(Graphics2D g2){
        g2.setFont(new Font("Segoe UI",Font.PLAIN,13));
        g2.setColor(new Color(180,180,180));
        g2.drawString(
                "Developed by Krishna Tiwari & Kumar Harsh | EM Wave Simulator v1.0",
                getWidth()/2-80,
                getHeight()-15);
    }
    private void drawStatus(Graphics2D g2) {
        int x = 20;
        int y = getHeight() - 25;
        g2.setColor(new Color(0, 255, 100));
        g2.fillOval(x, y - 10, 10, 10);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2.drawString("Simulation Running", x + 18, y);
    }
    public Wave getWave() {
        return wave;
    }

    public Timer getTimer() {
        return timer;
    }
}