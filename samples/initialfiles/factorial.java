import fileio.*;
import java.io.*;

class factorial extends Object{
    DspFieldData numb;
    DspFieldData fact;

    factorial(){
        numb= new DspFieldData("numb", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        fact= new DspFieldData("fact", DspDataTypes.CB_FLOAT, 8, 0, "9(8)");
    }

    void perform() {
        // Move statement
        num.doubleValue = numb.doubleValue;
        // If-Else statement
        if(numb.doubleValue == 0) {
            // Move statement
            fact.doubleValue = 1;
        } 
        else {
            // Subtract statement
            numb.doubleValue = numb.doubleValue - 1;
            // Call statement
            factorial prg0 = new factorial();
            // Multiply statement
            fact.doubleValue = fact.doubleValue * num.doubleValue;
        } 
        // Display statement
        System.out.printf("%s%s%s\n", num.doubleValue, "! = ", fact.doubleValue);
        // Goback statement
        return;
    }
}
