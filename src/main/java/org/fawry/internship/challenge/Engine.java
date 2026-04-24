package org.fawry.internship.challenge;

abstract class Engine {
    int internalSpeed;

    abstract public void start();
    abstract public void stop();
    abstract void adviseCarSpeed(int carSpeed);

    int getInternalSpeed() {
        return this.internalSpeed;
    }

    public void increase() {
        internalSpeed++;
    }

    public void decrease() {
        internalSpeed--;
    }

}
