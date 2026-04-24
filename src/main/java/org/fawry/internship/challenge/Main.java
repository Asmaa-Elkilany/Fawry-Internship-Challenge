package org.fawry.internship.challenge;

public class Main {
    public static void main(String[] args) {
        Car c = CarFactory.createCar(EngineType.GAS);
        c.start();
        c.accelerate();
        System.out.println("Current Car Speed: " + c.getSpeed());
        c.brake();
        c.stop();
        System.out.println();

        CarFactory.replaceEngine(c, EngineType.ELECTRIC);
        c.start();
        c.accelerate();
        System.out.println("Current Car Speed: " + c.getSpeed());
        c.brake();
        c.stop();
        System.out.println();

        CarFactory.replaceEngine(c, EngineType.HYBRID);
        c.start();
        c.accelerate();
        System.out.println("Current Car Speed: " + c.getSpeed());
        c.brake();
        c.stop();
        System.out.println();
    }
}
