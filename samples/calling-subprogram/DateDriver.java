import fileio.*;
import java.io.*;

class DateDriver extends Object{
    DspFieldData FILLER;
    DspFieldData FILLER_EndOfInput;
    DspFieldData InputDateIn;
    DspFieldData ValidationResult;
    DspFieldData ValidationResult_DateIsValid;
    DspFieldData ValidationResult_DateNotNumeric;
    DspFieldData ValidationResult_YearContainsZeros;
    DspFieldData ValidationResult_MonthContainsZeros;
    DspFieldData ValidationResult_DayContainsZeros;
    DspFieldData ValidationResult_MonthGreaterThan12;
    DspFieldData ValidationResult_DayTooGreatForMonth;

    DateDriver(){
        FILLER= new DspFieldData("FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FILLER_EndOfInput= new DspFieldData("FILLER_EndOfInput", DspDataTypes.CB_INT, 0, 0, " ");
        FILLER.addchild(FILLER_EndOfInput);
        InputDateIn= new DspFieldData("InputDateIn", DspDataTypes.CB_FLOAT, 8, 0, "9(8)");
        ValidationResult= new DspFieldData("ValidationResult", DspDataTypes.CB_FLOAT, 1, 0, "9");
        ValidationResult_DateIsValid= new DspFieldData("ValidationResult_DateIsValid", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResult.addchild(ValidationResult_DateIsValid);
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
    }
    public void Begin() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s", "Input Date as DDMMYYYY > ");
            // Accept statement
            consoleIn.read(cbuf, 0,InputDateIn.length);
            InputDateIn.setVal(new String(cbuf, 0, InputDateIn.length));
            consoleIn.readLine();
            // Call statement
            Validate prg0 = new Validate();
            CallParam p0 = new CallParam(InputDateIn, false);
            prg0.addParam(p0);
            CallParam p1 = new CallParam(ValidationResult, false);
            prg0.addParam(p1);
            prg0.run();
            // Display statement
            System.out.printf("%s%s\n", "RESULT = ", ValidationResult.doubleValue);
            // Display statement
            System.out.printf("%s%s\n", "DATE IS NOW = ", InputDateIn.doubleValue);
            // Evaluate statement
            if(
                (ValidationResult.doubleValue == ValidationResult_DateIsValid.doubleValue)
                ) {
                    // Display statement
                    System.out.printf("%s\n", "Date is valid.");
                }
            else if(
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
                    System.out.printf("%s\n", "Month too great.");
                }
            else if(
                (ValidationResult.doubleValue == ValidationResult_DayTooGreatForMonth.doubleValue)
                ) {
                    // Display statement
                    System.out.printf("%s\n", "Day too great for month.");
                }
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
