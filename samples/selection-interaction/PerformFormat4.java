import fileio.*;
import java.io.*;

class PerformFormat4 extends Object{
    DspFieldData LoopCount;
    DspFieldData LoopCount2;

    PerformFormat4(){
        LoopCount= new DspFieldData("LoopCount", DspDataTypes.CB_FLOAT, 1, 0, "9");
        LoopCount2= new DspFieldData("LoopCount2", DspDataTypes.CB_FLOAT, 1, 0, "S9");
    }

    void perform() {
        Begin();
        LoopBody();
    }
    public void Begin() {
        // Display statement
        System.out.printf("%s\n", "Start WHILE Iteration of LoopBody");
        // Perform statement
        for(LoopCount.doubleValue = 1; !(LoopCount.doubleValue > 5); LoopCount.doubleValue = LoopCount.doubleValue + 2) {
            // from para to para. : (XXX: 301-YTI)
            LoopBody();
        }
        // Display statement
        System.out.printf("%s%s\n", "Finished WHILE iteration.  LoopCount = ", LoopCount.doubleValue);
        // Display statement
        System.out.printf("%s\n", "Start REPEAT Iteration of LoopBody");
        // Perform statement
        for(LoopCount.doubleValue = 1; !(LoopCount.doubleValue > 5); LoopCount.doubleValue = LoopCount.doubleValue + 2) {
            // from para to para. : (XXX: 301-YTI)
            LoopBody();
        }
        // Display statement
        System.out.printf("%s%s\n", "Finished REPEAT iteration. LoopCount = ", LoopCount.doubleValue);
        // Display statement
        System.out.printf("%s\n", "Start inline loops");
        // Perform statement
        for(LoopCount.doubleValue = 1; !(LoopCount.doubleValue > 4); LoopCount.doubleValue = LoopCount.doubleValue + 1) {
            // Perform statement
            for(LoopCount2.doubleValue = 5; !(LoopCount2.doubleValue < DspConstants.ZEROS); LoopCount2.doubleValue = LoopCount2.doubleValue + (-2)) {
                // Display statement
                System.out.printf("%s", "InLine loop ");
                // Display statement
                System.out.printf("%s%s%s%s\n", "LoopCount = ", LoopCount.doubleValue, " LoopCount2 = ", LoopCount2.doubleValue);
            }
        }
        // Display statement
        System.out.printf("%s\n", "Finished inline loops");
        // Display statement
        System.out.printf("%s\n", "Start PERFORM VARYING..AFTER");
        // Perform statement
        for(LoopCount.doubleValue = 1; !(LoopCount.doubleValue > 4); LoopCount.doubleValue = LoopCount.doubleValue + 1) {
            for(LoopCount2.doubleValue = 5; !(LoopCount2.doubleValue < DspConstants.ZEROS); LoopCount2.doubleValue = LoopCount2.doubleValue + (-2)) {
                // from para to para. : (XXX: 301-YTI)
                LoopBody();
            }
        }
        // Display statement
        System.out.printf("%s\n", "Finished PERFORM VARYING..AFTER");
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void LoopBody() {
        // Display statement
        System.out.printf("%s", "LoopBody ");
        // Display statement
        System.out.printf("%s%s%s%s\n", "LoopCount = ", LoopCount.doubleValue, " LoopCount2 = ", LoopCount2.doubleValue);
    }
}
