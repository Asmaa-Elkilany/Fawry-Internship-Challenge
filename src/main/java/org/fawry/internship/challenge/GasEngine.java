package org.fawry.internship.challenge;

class GasEngine extends Engine {
    public GasEngine() {
        internalSpeed = 0;
    }

    @Override
    public void start() {
        System.out.println("Gas engine started");
    }

    @Override
    public void stop() {
        System.out.println("Gas engine stopped");
    }

    @Override
    public void adviseCarSpeed(int carSpeed) {
        // intentional
    }
}

