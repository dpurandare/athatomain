import fileio.*;
import java.io.*;

class MultiplyNums extends Object{
    DspFieldData Param1;
    DspFieldData Param2;
    DspFieldData Answer;
    DspFieldData StrA;
    DspFieldData StrB;

    MultiplyNums(){
        Param1= new DspFieldData("Param1", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        Param2= new DspFieldData("Param2", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        Answer= new DspFieldData("Answer", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        StrA= new DspFieldData("StrA", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        StrB= new DspFieldData("StrB", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Display statement
        System.out.printf("%s\n", ">>>>>>>>>>>>>>>>> In the sub-program");
        // Display statement
        // Display statement
        // Multiply statement
        Answer.doubleValue = Param1.doubleValue * Param2.doubleValue;
        // Move statement
        StrA.valueStr = "VALUE OVERWRITTEN";
        // Move statement
        StrB.valueStr = "VALUE OVERWRITTEN";
        // Display statement
        System.out.printf("%s\n", "<<<<<<<<<<<<<< Leaving sub-program now");
        // Exit statement
        System.exit(1); // forced exit.
    }
}
