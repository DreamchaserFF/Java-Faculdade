public class SensorTemperatura {
    private double temperatura;

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean confortavel() {
        return temperatura >= 20 && temperatura <= 25;
    }
}