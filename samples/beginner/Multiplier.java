import fileio.*;
import java.io.*;

class Multiplier extends Object{
    DspFieldData Num1;
    DspFieldData Num2;
    DspFieldData Result;

    Multiplier(){
        Num1= new DspFieldData("Num1", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Num2= new DspFieldData("Num2", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Result= new DspFieldData("Result", DspDataTypes.CB_FLOAT, 2, 0, "99");
    }

    void perform() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s", "Enter first number  (1 digit) : ");
            // Accept statement
            consoleIn.read(cbuf, 0,Num1.length);
            Num1.setVal(new String(cbuf, 0, Num1.length));
            consoleIn.readLine();
            // Display statement
            System.out.printf("%s", "Enter second number (1 digit) : ");
            // Accept statement
            consoleIn.read(cbuf, 0,Num2.length);
            Num2.setVal(new String(cbuf, 0, Num2.length));
            consoleIn.readLine();
            // Multiply statement
            Result.doubleValue = Num1.doubleValue * Num2.doubleValue;
            // Display statement
            System.out.printf("%s%s\n", "Result is = ", Result.doubleValue);
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
