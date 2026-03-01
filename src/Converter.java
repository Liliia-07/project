public class Converter {
    final int STEP_LENGTH_CM = 75;
    final int CM_IN_KM = 100000;
    final int CAL_IN_STEP = 50;
    final int CALS_IN_KCAL = 1000;

    int convertToKm(int steps){
        return (steps * STEP_LENGTH_CM) / CM_IN_KM;
    }

    int convertStepsToKilocalories(int steps){
        return (steps * CAL_IN_STEP) / CALS_IN_KCAL;
    }
}
