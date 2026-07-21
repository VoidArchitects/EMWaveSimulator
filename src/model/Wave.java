package model;
public class Wave {
    private double amplitude;
    private double frequency;
    private double speed;
    private double phase;
    public Wave() {
        amplitude = 80;
        frequency = 0.03;
        speed = 4;
        phase = 0;
    }
    public void update() {
        phase += speed;
    }
    public double getAmplitude() {
        return amplitude;
    }
    public double getFrequency() {
        return frequency;
    }
    public double getPhase() {
        return phase;
    }
    public double getSpeed() {
        return speed;
    }
    public void setAmplitude(double amplitude) {
        this.amplitude = amplitude;
    }
    public void setFrequency(double frequency) {
        this.frequency = frequency;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
    }
    public void reset() {
        phase = 0;
    }
}