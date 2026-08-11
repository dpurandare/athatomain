import fileio.*;
import java.io.*;

class PerformFormat2 extends Object{
    DspFieldData NumofTimes;

    PerformFormat2(){
        NumofTimes= new DspFieldData("NumofTimes", DspDataTypes.CB_FLOAT, 1, 0, "9");
    }

    void perform() {
        Begin();
        OutOfLineEG();
    }
    public void Begin() {
        // Display statement
        System.out.printf("%s\n", "Starting to run program");
        // Perform statement
        for(int i = 0; i < 3; i++) {
            // Display statement
            System.out.printf("%s\n", ">>>>This is an in line Perform");
        }
        // Display statement
        System.out.printf("%s\n", "Finished in line Perform");
        // Perform statement
        for(int i = 0; i < NumofTimes.doubleValue; i++) {
            // from para to para. : (XXX: 301-YTI)
            OutOfLineEG();
        }
        // Display statement
        System.out.printf("%s\n", "Back in Begin. About to Stop");
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void OutOfLineEG() {
        // Display statement
        System.out.printf("%s\n", ">>>> This is an out of line Perform");
    }
}
