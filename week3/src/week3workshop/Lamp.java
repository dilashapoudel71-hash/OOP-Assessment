package week3workshop;

 public class Lamp {
    boolean isOn;   

    void turnOn() {
        isOn = true;
        System.out.println("Lamp is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Lamp is OFF");
    }


    public static void main(String[] args) {
        Lamp lamp1 = new Lamp(); 
        lamp1.turnOn(); 
        lamp1.turnOff();  
}
}