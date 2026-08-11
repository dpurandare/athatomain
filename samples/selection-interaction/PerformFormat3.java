import fileio.*;
import java.io.*;
import java.util.*;

class PerformFormat3 extends Object{
    DspFieldData IterCount;
    DspFieldData IterCount_MaxCountReached;
    DspFieldData UserInput;
    DspFieldData UserInput_EndOfUserInput;
    DspFieldData RunningTotal;
    DspFieldData AverageValue;

    PerformFormat3(){
        IterCount= new DspFieldData("IterCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        IterCount_MaxCountReached= new DspFieldData("IterCount_MaxCountReached", DspDataTypes.CB_INT, 0, 0, " ");
        IterCount.addchild(IterCount_MaxCountReached);
        UserInput= new DspFieldData("UserInput", DspDataTypes.CB_FLOAT, 2, 0, "99");
        UserInput_EndOfUserInput= new DspFieldData("UserInput_EndOfUserInput", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        UserInput.addchild(UserInput_EndOfUserInput);
        RunningTotal= new DspFieldData("RunningTotal", DspDataTypes.CB_FLOAT, 3, 0, "999");
        AverageValue= new DspFieldData("AverageValue", DspDataTypes.CB_FLOAT, 2, 0, "99");
    }

    void perform() {
        Begin();
        GetUserInput();
    }
    public void Begin() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Perform statement
            while ( !(IterCount.doubleValue == 5)) {
                // Display statement
                System.out.printf("%s%s\n", "IterCount = ", IterCount.doubleValue);
                // Add statement
                IterCount.doubleValue = IterCount.doubleValue + 1;
            }
            // Display statement
            System.out.printf("%s\n", "Finished in line Perform.");
            // Initialize statement
            Vector <DspFieldData> fieldnames0 = new Vector <DspFieldData>();
            fieldnames0.add(IterCount);
            CobUtil.initialize(fieldnames0, false, 0, null,false);
            // Display statement
            System.out.printf("%s\n", "Enter a stream of up to 99 numbers.");
            // Display statement
            System.out.printf("%s\n", "Each number must be in the range 1-99.  Enter 0 to stop.");
            // Display statement
            System.out.printf("%s", "Enter number :- ");
            // Accept statement
            consoleIn.read(cbuf, 0,UserInput.length);
            UserInput.setVal(new String(cbuf, 0, UserInput.length));
            consoleIn.readLine();
            // Perform statement
            while ( !((UserInput == UserInput_EndOfUserInput) || ((IterCount == IterCount_MaxCountReached)))) {
                // from para to para. : (XXX: 301-YTI)
                GetUserInput();
            }
            // Display statement
            System.out.printf("%s%s\n", "The final total is - ", RunningTotal.doubleValue);
            // Display statement
            System.out.printf("%s%s\n", "The final count is - ", IterCount.doubleValue);
            // Compute statement
            AverageValue.doubleValue = RunningTotal.doubleValue / IterCount.doubleValue;
            // Display statement
            System.out.printf("%s%s\n", "The average value entered is - ", AverageValue.doubleValue);
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GetUserInput() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Add statement
            RunningTotal.doubleValue = RunningTotal.doubleValue + UserInput.doubleValue;
            // Display statement
            System.out.printf("%s%s\n", "Total so far is - ", RunningTotal.doubleValue);
            // Display statement
            System.out.printf("%s%s\n", "Count so far is - ", IterCount.doubleValue);
            // Display statement
            System.out.printf("%s", "Enter number :- ");
            // Accept statement
            consoleIn.read(cbuf, 0,UserInput.length);
            UserInput.setVal(new String(cbuf, 0, UserInput.length));
            consoleIn.readLine();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
