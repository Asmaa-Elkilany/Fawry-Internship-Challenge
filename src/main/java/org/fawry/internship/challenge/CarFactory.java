package org.fawry.internship.challenge;


class CarFactory {

    public static Car createCar(EngineType type) {
        Engine e = buildEngine(type);
        return new Car(e);
    }

    public static void replaceEngine(Car c, EngineType type) {
        Engine e = buildEngine(type);
        c.replaceEngine(e);
    }

    private static Engine buildEngine(EngineType type) {
        Engine e;

        switch (type) {
            case GAS:
                e = new GasEngine();
                break;

            case ELECTRIC:
                e = new ElectricEngine();
                break;

            case HYBRID:
                GasEngine gasEngine = new GasEngine();
                ElectricEngine electricEngine = new ElectricEngine();
                e = new HybridEngine(gasEngine, electricEngine);
                break;

            default:
                throw new RuntimeException("Unknown engine type");
        }

        return e;
    }
}

