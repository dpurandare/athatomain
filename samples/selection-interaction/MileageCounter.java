import fileio.*;
import java.io.*;

class MileageCounter extends Object{
    DspFieldData Counters;
    DspFieldData Counters_HundredsCount;
    DspFieldData Counters_TensCount;
    DspFieldData Counters_UnitsCount;
    DspFieldData DisplayItems;
    DspFieldData DisplayItems_PrnHunds;
    DspFieldData DisplayItems_PrnTens;
    DspFieldData DisplayItems_PrnUnits;

    MileageCounter(){
        Counters= new DspFieldData("Counters", DspDataTypes.CB_NULL, 0, 0, " ");
        Counters_HundredsCount= new DspFieldData("Counters_HundredsCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Counters.addchild(Counters_HundredsCount);
        Counters_TensCount= new DspFieldData("Counters_TensCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Counters.addchild(Counters_TensCount);
        Counters_UnitsCount= new DspFieldData("Counters_UnitsCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Counters.addchild(Counters_UnitsCount);
        DisplayItems= new DspFieldData("DisplayItems", DspDataTypes.CB_NULL, 0, 0, " ");
        DisplayItems_PrnHunds= new DspFieldData("DisplayItems_PrnHunds", DspDataTypes.CB_FLOAT, 1, 0, "9");
        DisplayItems.addchild(DisplayItems_PrnHunds);
        DisplayItems_PrnTens= new DspFieldData("DisplayItems_PrnTens", DspDataTypes.CB_FLOAT, 1, 0, "9");
        DisplayItems.addchild(DisplayItems_PrnTens);
        DisplayItems_PrnUnits= new DspFieldData("DisplayItems_PrnUnits", DspDataTypes.CB_FLOAT, 1, 0, "9");
        DisplayItems.addchild(DisplayItems_PrnUnits);
    }

    void perform() {
    }
    public void Begin() {
        // Display statement
        System.out.printf("%s\n", "Using an out-of-line Perform");
        // Display statement
        System.out.printf("%s\n", "About to start mileage counter simulation");
        // Perform statement
        for(Counters_HundredsCount.doubleValue = 0; !(Counters_HundredsCount.doubleValue > 3); Counters_HundredsCount.doubleValue = Counters_HundredsCount.doubleValue + 1) {
            for(Counters_TensCount.doubleValue = 0; !(Counters_TensCount.doubleValue > 3); Counters_TensCount.doubleValue = Counters_TensCount.doubleValue + 1) {
                for(Counters_UnitsCount.doubleValue = 0; !(Counters_UnitsCount.doubleValue > 3); Counters_UnitsCount.doubleValue = Counters_UnitsCount.doubleValue + 1) {
                    // from para to para. : (XXX: 301-YTI)
                    CountMilage();
                }
            }
        }
        // Display statement
        System.out.printf("%s\n", "End of mileage counter simulation.");
        // Display statement
        System.out.printf("%s\n", "Now using in-line Performs");
        // Display statement
        System.out.printf("%s\n", "About to start mileage counter simulation");
        // Perform statement
        for(Counters_HundredsCount.doubleValue = 0; !(Counters_HundredsCount.doubleValue > 2); Counters_HundredsCount.doubleValue = Counters_HundredsCount.doubleValue + 1) {
            // Perform statement
            for(Counters_TensCount.doubleValue = 0; !(Counters_TensCount.doubleValue > 2); Counters_TensCount.doubleValue = Counters_TensCount.doubleValue + 1) {
                // Perform statement
                for(Counters_UnitsCount.doubleValue = 0; !(Counters_UnitsCount.doubleValue > 2); Counters_UnitsCount.doubleValue = Counters_UnitsCount.doubleValue + 1) {
                    // Move statement
                    DisplayItems_PrnHunds.doubleValue = Counters_HundredsCount.doubleValue;
                    // Move statement
                    DisplayItems_PrnTens.doubleValue = Counters_TensCount.doubleValue;
                    // Move statement
                    DisplayItems_PrnUnits.doubleValue = Counters_UnitsCount.doubleValue;
                    // Display statement
                    System.out.printf("%s%s%s%s%s\n", DisplayItems_PrnHunds.doubleValue, "-", DisplayItems_PrnTens.doubleValue, "-", DisplayItems_PrnUnits.doubleValue);
                }
            }
        }
        // Display statement
        System.out.printf("%s\n", "End of mileage counter simulation.");
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void CountMilage() {
        // Move statement
        DisplayItems_PrnHunds.doubleValue = Counters_HundredsCount.doubleValue;
        // Move statement
        DisplayItems_PrnTens.doubleValue = Counters_TensCount.doubleValue;
        // Move statement
        DisplayItems_PrnUnits.doubleValue = Counters_UnitsCount.doubleValue;
        // Display statement
        System.out.printf("%s%s%s%s%s\n", DisplayItems_PrnHunds.doubleValue, "-", DisplayItems_PrnTens.doubleValue, "-", DisplayItems_PrnUnits.doubleValue);
    }
}
