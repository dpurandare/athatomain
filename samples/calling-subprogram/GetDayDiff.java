import fileio.*;

class GetDayDiff extends Object{
    DspFieldData Date1;
    DspFieldData Date2;
    DspFieldData Difference;

    GetDayDiff(){
        Date1= new DspFieldData("Date1", DspDataTypes.CB_FLOAT, 8, 0, "9(8)");
        Date2= new DspFieldData("Date2", DspDataTypes.CB_FLOAT, 8, 0, "9(8)");
        Difference= new DspFieldData("Difference", DspDataTypes.CB_FLOAT, 7, 0, "S9(7)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Compute statement
        Difference.doubleValue = INTEGER_OF_DATE(Date2) - INTEGER_OF_DATE(Date1);
        // Exit statement
        System.exit(1); // forced exit.
    }
}
