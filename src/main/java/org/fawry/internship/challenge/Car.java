package org.fawry.internship.challenge;


class Car {
    Engine engine;
    int speed;

    public Car (Engine engine) {
        this.engine = engine;
        speed = 0;
    }

    public void replaceEngine(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        engine.start();
    }

    public void stop() {
        if (engine.getInternalSpeed() != 0) {
            throw new RuntimeException("Engine internal speed should be zero before stopping the car");
        }
        engine.stop();
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            engine.increase();
            engine.adviseCarSpeed(speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            engine.decrease();
            engine.adviseCarSpeed(speed);
        }
    }

    public int getSpeed() {
        return speed;
    }
}

