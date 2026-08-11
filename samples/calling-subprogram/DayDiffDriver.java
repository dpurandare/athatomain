import fileio.*;
import java.io.*;

class DayDiffDriver extends Object{
    DspFieldData Dates;
    DspFieldData Dates_FirstDate;
    DspFieldData Dates_SecondDate;
    DspFieldData Dates_FirstDatePrn;
    DspFieldData Dates_SecondDatePrn;
    DspFieldData DayDiffs;
    DspFieldData DayDiffs_DayDifference;
    DspFieldData DayDiffs_DayDifferencePrn;
    DspFieldData ValidationResult;
    DspFieldData ValidationResult_DateIsValid;
    DspFieldData ValidationResult_DateIsNotValid;
    DspFieldData ValidationResult_DateNotNumeric;
    DspFieldData ValidationResult_YearContainsZeros;
    DspFieldData ValidationResult_MonthContainsZeros;
    DspFieldData ValidationResult_DayContainsZeros;
    DspFieldData ValidationResult_MonthGreaterThan12;
    DspFieldData ValidationResult_DayTooGreatForMonth;

    DayDiffDriver(){
        Dates= new DspFieldData("Dates", DspDataTypes.CB_NULL, 0, 0, " ");
        Dates_FirstDate= new DspFieldData("Dates_FirstDate", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        Dates.addchild(Dates_FirstDate);
        Dates_SecondDate= new DspFieldData("Dates_SecondDate", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        Dates.addchild(Dates_SecondDate);
        Dates_FirstDatePrn= new DspFieldData("Dates_FirstDatePrn", DspDataTypes.CB_CHRPTR, 25, 0, "X");
        Dates.addchild(Dates_FirstDatePrn);
        Dates_SecondDatePrn= new DspFieldData("Dates_SecondDatePrn", DspDataTypes.CB_CHRPTR, 25, 0, "X");
        Dates.addchild(Dates_SecondDatePrn);
        DayDiffs= new DspFieldData("DayDiffs", DspDataTypes.CB_NULL, 0, 0, " ");
        DayDiffs_DayDifference= new DspFieldData("DayDiffs_DayDifference", DspDataTypes.CB_FLOAT, 7, 0, "S9(7)");
        DayDiffs.addchild(DayDiffs_DayDifference);
        DayDiffs_DayDifferencePrn= new DspFieldData("DayDiffs_DayDifferencePrn", DspDataTypes.CB_FLOAT, 20, 0, "-");
        DayDiffs.addchild(DayDiffs_DayDifferencePrn);
        ValidationResult= new DspFieldData("ValidationResult", DspDataTypes.CB_FLOAT, 1, 0, "9");
        ValidationResult_DateIsValid= new DspFieldData("ValidationResult_DateIsValid", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_DateIsValid);
        ValidationResult_DateIsNotValid= new DspFieldData("ValidationResult_DateIsNotValid", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_DateIsNotValid);
        ValidationResult_DateNotNumeric= new DspFieldData("ValidationResult_DateNotNumeric", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_DateNotNumeric);
        ValidationResult_YearContainsZeros= new DspFieldData("ValidationResult_YearContainsZeros", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_YearContainsZeros);
        ValidationResult_MonthContainsZeros= new DspFieldData("ValidationResult_MonthContainsZeros", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_MonthContainsZeros);
        ValidationResult_DayContainsZeros= new DspFieldData("ValidationResult_DayContainsZeros", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_DayContainsZeros);
        ValidationResult_MonthGreaterThan12= new DspFieldData("ValidationResult_MonthGreaterThan12", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_MonthGreaterThan12);
        ValidationResult_DayTooGreatForMonth= new DspFieldData("ValidationResult_DayTooGreatForMonth", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_DayTooGreatForMonth);
    }

    void perform() {
        Begin();
        GetValidFirstDate();
        GetValidSecondDate();
        DisplayErrorMessage();
    }
    public void Begin() {
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        ValidationResult_DateIsNotValid.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        // Perform statement
        while ( !((ValidationResult == ValidationResult_DateIsValid))) {
            // from para to para. : (XXX: 301-YTI)
            GetValidFirstDate();
        }
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        ValidationResult_DateIsNotValid.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        // Perform statement
        while ( !((ValidationResult == ValidationResult_DateIsValid))) {
            // from para to para. : (XXX: 301-YTI)
            GetValidSecondDate();
        }
        // Call statement
        EuroDateToSortDate prg0 = new EuroDateToSortDate();
        CallParam p0 = new CallParam(Dates_FirstDate, false);
        prg0.addParam(p0);
        CallParam p1 = new CallParam(Dates_FirstDate, false);
        prg0.addParam(p1);
        prg0.run();
        // Call statement
        EuroDateToSortDate prg1 = new EuroDateToSortDate();
        CallParam p2 = new CallParam(Dates_SecondDate, false);
        prg1.addParam(p2);
        CallParam p3 = new CallParam(Dates_SecondDate, false);
        prg1.addParam(p3);
        prg1.run();
        // Call statement
        GetDayDiff prg2 = new GetDayDiff();
        CallParam p4 = new CallParam(Dates_FirstDate, true);
        prg2.addParam(p4);
        CallParam p5 = new CallParam(Dates_SecondDate, true);
        prg2.addParam(p5);
        CallParam p6 = new CallParam(DayDiffs_DayDifference, false);
        prg2.addParam(p6);
        prg2.run();
        // Call statement
        SortDateToEuroDate prg3 = new SortDateToEuroDate();
        CallParam p7 = new CallParam(Dates_FirstDate, false);
        prg3.addParam(p7);
        CallParam p8 = new CallParam(Dates_FirstDate, false);
        prg3.addParam(p8);
        prg3.run();
        // Call statement
        SortDateToEuroDate prg4 = new SortDateToEuroDate();
        CallParam p9 = new CallParam(Dates_SecondDate, false);
        prg4.addParam(p9);
        CallParam p10 = new CallParam(Dates_SecondDate, false);
        prg4.addParam(p10);
        prg4.run();
        // Move statement
        DayDiffs_DayDifferencePrn.doubleValue = DayDiffs_DayDifference.doubleValue;
        // Move statement
        Dates_FirstDatePrn.valueStr = Dates_FirstDate.valueStr;
        // Move statement
        Dates_SecondDatePrn.valueStr = Dates_SecondDate.valueStr;
        // Display statement
        System.out.printf("%s\n", DspConstants.SPACES);
        // Display statement
        System.out.printf("%s%s%s%s%s%s%s\n", "The difference between ", Dates_FirstDatePrn.valueStr, " and ", Dates_SecondDatePrn.valueStr, " is ", DayDiffs_DayDifferencePrn.doubleValue, " days.");
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void GetValidFirstDate() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", DspConstants.SPACES);
            // Display statement
            System.out.printf("%s", "Enter the first  date in DDMMYYYY format ");
            // Accept statement
            consoleIn.read(cbuf, 0,Dates_FirstDate.length);
            Dates_FirstDate.setVal(new String(cbuf, 0, Dates_FirstDate.length));
            consoleIn.readLine();
            // Call statement
            Validate prg5 = new Validate();
            CallParam p11 = new CallParam(Dates_FirstDate, true);
            prg5.addParam(p11);
            CallParam p12 = new CallParam(ValidationResult, false);
            prg5.addParam(p12);
            prg5.run();
            // If-Else statement
            if((ValidationResult == ValidationResult_DateIsNotValid)) {
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                DisplayErrorMessage();
            } 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GetValidSecondDate() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", DspConstants.SPACES);
            // Display statement
            System.out.printf("%s", "Enter the second date in DDMMYYYY format ");
            // Accept statement
            consoleIn.read(cbuf, 0,Dates_SecondDate.length);
            Dates_SecondDate.setVal(new String(cbuf, 0, Dates_SecondDate.length));
            consoleIn.readLine();
            // Call statement
            Validate prg6 = new Validate();
            CallParam p13 = new CallParam(Dates_SecondDate, true);
            prg6.addParam(p13);
            CallParam p14 = new CallParam(ValidationResult, false);
            prg6.addParam(p14);
            prg6.run();
            // If-Else statement
            if((ValidationResult == ValidationResult_DateIsNotValid)) {
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                DisplayErrorMessage();
            } 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void DisplayErrorMessage() {
        // Display statement
        System.out.printf("%s%s\n", "Invalid date . Return code  = ", ValidationResult.doubleValue);
        // Evaluate statement
        if(
            (ValidationResult.doubleValue == ValidationResult_DateNotNumeric.doubleValue)
            ) {
                // Display statement
                System.out.printf("%s\n", "Date is not numeric.");
            }
        else if(
            (ValidationResult.doubleValue == ValidationResult_YearContainsZeros.doubleValue)
            ) {
                // Display statement
                System.out.printf("%s\n", "Year contains all zeros.");
            }
        else if(
            (ValidationResult.doubleValue == ValidationResult_MonthContainsZeros.doubleValue)
            ) {
                // Display statement
                System.out.printf("%s\n", "Month contains all zeros.");
            }
        else if(
            (ValidationResult.doubleValue == ValidationResult_DayContainsZeros.doubleValue)
            ) {
                // Display statement
                System.out.printf("%s\n", "Day contains all zeros.");
            }
        else if(
            (ValidationResult.doubleValue == ValidationResult_MonthGreaterThan12.doubleValue)
            ) {
                // Display statement
                System.out.printf("%s\n", "Month to great.");
            }
        else if(
            (ValidationResult.doubleValue == ValidationResult_DayTooGreatForMonth.doubleValue)
            ) {
                // Display statement
                System.out.printf("%s\n", "Day to great for month.");
            }
    }
}
