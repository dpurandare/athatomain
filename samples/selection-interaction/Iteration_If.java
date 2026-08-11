import fileio.*;
import java.io.*;

class Iteration_If extends Object{
    DspFieldData Num1;
    DspFieldData Num2;
    DspFieldData Result;
    DspFieldData Operator;

    Iteration_If(){
        Num1= new DspFieldData("Num1", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Num2= new DspFieldData("Num2", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Result= new DspFieldData("Result", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Operator= new DspFieldData("Operator", DspDataTypes.CB_CHRPTR, 1, 0, "X");
    }

    void perform() {
        Calculator();
    }
    public void Calculator() {
        try {
                char [] cbuf = new char[120];
                BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Perform statement
            for(int i = 0; i < 3; i++) {
                // Display statement
                System.out.printf("%s", "Enter First Number      : ");
                // Accept statement
                consoleIn.read(cbuf, 0,Num1.length);
                Num1.setVal(new String(cbuf, 0, Num1.length));
                consoleIn.readLine();
                // Display statement
                System.out.printf("%s", "Enter Second Number     : ");
                // Accept statement
                consoleIn.read(cbuf, 0,Num2.length);
                Num2.setVal(new String(cbuf, 0, Num2.length));
                consoleIn.readLine();
                // Display statement
                System.out.printf("%s", "Enter operator (+ or *) : ");
                // Accept statement
                consoleIn.read(cbuf, 0,Operator.length);
                Operator.setVal(new String(cbuf, 0, Operator.length));
                consoleIn.readLine();
                // If-Else statement
                if(Operator.valueStr == "+") {
                    // Add statement
                    double tmpa0;
                    tmpa0 = Num1.doubleValue + Num2.doubleValue;
                    Result.doubleValue = tmpa0;
                } 
                // If-Else statement
                if(Operator.valueStr == "*") {
                    // Multiply statement
                    Result.doubleValue = Num1.doubleValue * Num2.doubleValue;
                } 
                // Display statement
                System.out.printf("%s%s\n", "Result is = ", Result.doubleValue);
            }
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
