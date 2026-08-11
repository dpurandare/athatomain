import fileio.*;

class POSTAGE_RATE extends Object{
    DspFieldData POST_NUM_LA;
    DspFieldData POST_CHARGE_LA;

    POSTAGE_RATE(){
        POST_NUM_LA= new DspFieldData("POST_NUM_LA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        POST_CHARGE_LA= new DspFieldData("POST_CHARGE_LA", DspDataTypes.CB_FLOAT, 15, 2, "9");
    }

    void perform() {
        BEGIN();
    }
    public void BEGIN() {
        // Evaluate statement
        if(
            1 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 1.25;
            }
        else if(
            2 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 1.35;
            }
        else if(
            3 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 1.4;
            }
        else if(
            4 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 1.65;
            }
        else if(
            5 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 1.9;
            }
        else if(
            6 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 2.5;
            }
        else if(
            7 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 2.9;
            }
        else if(
            8 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 3.5;
            }
        else if(
            9 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 5.1;
            }
        else if(
            10 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 8.25;
            }
        else if(
            11 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 10.25;
            }
        else if(
            12 == POST_NUM_LA.doubleValue
            ) {
                // Move statement
                POST_CHARGE_LA.doubleValue = 15.75;
            }
        // Exit statement
        System.exit(1); // forced exit.
    }
}
