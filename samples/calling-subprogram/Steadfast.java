import fileio.*;
import java.io.*;

class Steadfast extends Object{
    DspFieldData RunningTotal;
    DspFieldData Param1;

    Steadfast(){
        RunningTotal= new DspFieldData("RunningTotal", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Param1= new DspFieldData("Param1", DspDataTypes.CB_FLOAT, 2, 0, "99");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Add statement
        RunningTotal.doubleValue = RunningTotal.doubleValue + Param1.doubleValue;
        // Display statement
        System.out.printf("%s%s\n", "The total so far is ", RunningTotal.doubleValue);
        // Exit statement
        System.exit(1); // forced exit.
    }
}
