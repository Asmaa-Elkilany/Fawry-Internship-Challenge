package org.fawry.internship.challenge;


class HybridEngine extends Engine {
    GasEngine gasEngine;
    ElectricEngine electricEngine;

    Engine activeEngine;

    public HybridEngine(GasEngine gasEngine, ElectricEngine electricEngine) {
        this.gasEngine = gasEngine;
        this.electricEngine = electricEngine;
        this.activeEngine = electricEngine;
    }

    @Override
    public void start() {
        activeEngine.start();
    }

    @Override
    public void stop() {
        activeEngine.stop();
    }

    @Override
    public int getInternalSpeed() {
        return activeEngine.getInternalSpeed();
    }

    @Override
    public void increase() {
        activeEngine.increase();
    }

    @Override
    public void decrease() {
        activeEngine.decrease();
    }

    @Override
    public void adviseCarSpeed(int carSpeed) {
        if (carSpeed < 50) this.activeEngine = electricEngine;
        else this.activeEngine = gasEngine;
    }
}

