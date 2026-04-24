package org.fawry.internship.challenge;


class ElectricEngine extends Engine {
    public ElectricEngine() {
        internalSpeed = 0;
    }

    @Override
    public void start() {
        System.out.println("Electric engine started");
    }

    @Override
    public void stop() {
        System.out.println("Electric engine stopped");
    }

    @Override
    public void adviseCarSpeed(int carSpeed) {
        // intentional
    }
}

