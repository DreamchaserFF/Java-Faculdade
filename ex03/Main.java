import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SensorTemperatura sensor = new SensorTemperatura();
        double valor = sc.nextDouble();

        sensor.setTemperatura(valor);

        System.out.println("Temperatura registrada: " + sensor.getTemperatura() + "°C");

        if (sensor.confortavel()) {
            System.out.println("Temperatura confortável.");
        } else {
            System.out.println("Temperatura não confortável.");
        }

        sc.close();

    }
}
