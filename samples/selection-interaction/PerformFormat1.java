import java.io.*;

class PerformFormat1 extends Object{

    void perform() {
        TopLevel();
        TwoLevelsDown();
        OneLevelDown();
        ThreeLevelsDown();
    }
    public void TopLevel() {
        // Display statement
        System.out.printf("%s\n", "In TopLevel. Starting to run program");
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        OneLevelDown();
        // Display statement
        System.out.printf("%s\n", "Back in TopLevel.");
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void TwoLevelsDown() {
        // Display statement
        System.out.printf("%s\n", ">>>>>>>> Now in TwoLevelsDown.");
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        ThreeLevelsDown();
        // Display statement
        System.out.printf("%s\n", ">>>>>>>> Back in TwoLevelsDown.");
    }
    public void OneLevelDown() {
        // Display statement
        System.out.printf("%s\n", ">>>> Now in OneLevelDown");
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        TwoLevelsDown();
        // Display statement
        System.out.printf("%s\n", ">>>> Back in OneLevelDown");
    }
    public void ThreeLevelsDown() {
        // Display statement
        System.out.printf("%s\n", ">>>>>>>>>>>> Now in ThreeLevelsDown");
    }
}
