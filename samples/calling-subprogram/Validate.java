import fileio.*;

class Validate extends Object{
    DspFieldData MonthDayTable;
    DspFieldData MonthDayTable_TableValues;
    DspFieldData MonthDayTable_FILLER;
    DspFieldData MonthDayTable_FILLER_DaysInMonth;
    DspFieldData CurruptDate;
    DspFieldData LeapQuot;
    DspFieldData LeapRemain;
    DspFieldData FILLER;
    DspFieldData FILLER_LeapYear;
    DspFieldData InputDateLA;
    DspFieldData InputDateLA_DayLA;
    DspFieldData InputDateLA_MonthLA;
    DspFieldData InputDateLA_MonthLA_MonthInvalid;
    DspFieldData InputDateLA_MonthLA_MonthIsFebruary;
    DspFieldData InputDateLA_YearLA;
    DspFieldData ValidationResultLB;
    DspFieldData ValidationResultLB_DateIsValid;
    DspFieldData ValidationResultLB_DateNotNumeric;
    DspFieldData ValidationResultLB_YearContainsZeros;
    DspFieldData ValidationResultLB_MonthContainsZeros;
    DspFieldData ValidationResultLB_DayContainsZeros;
    DspFieldData ValidationResultLB_MonthGreaterThan12;
    DspFieldData ValidationResultLB_DayTooGreatForMonth;

    Validate(){
        MonthDayTable= new DspFieldData("MonthDayTable", DspDataTypes.CB_NULL, 0, 0, " ");
        MonthDayTable_TableValues= new DspFieldData("MonthDayTable_TableValues", DspDataTypes.CB_CHRPTR, 24, 0, "X(24)");
        MonthDayTable.addchild(MonthDayTable_TableValues);
        MonthDayTable_FILLER= new DspFieldData("MonthDayTable_FILLER", DspDataTypes.CB_NULL, 0, 0, " ");
        MonthDayTable.addchild(MonthDayTable_FILLER);
        MonthDayTable_FILLER_DaysInMonth= new DspFieldData("MonthDayTable_FILLER_DaysInMonth", DspDataTypes.CB_FLOAT, 2, 0, "99");
        MonthDayTable_FILLER.addchild(MonthDayTable_FILLER_DaysInMonth);
        CurruptDate= new DspFieldData("CurruptDate", DspDataTypes.CB_FLOAT, 8, 0, "9(8)");
        LeapQuot= new DspFieldData("LeapQuot", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        LeapRemain= new DspFieldData("LeapRemain", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        FILLER= new DspFieldData("FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FILLER_LeapYear= new DspFieldData("FILLER_LeapYear", DspDataTypes.CB_INT, 0, 0, " ");
        FILLER.addchild(FILLER_LeapYear);
        InputDateLA= new DspFieldData("InputDateLA", DspDataTypes.CB_NULL, 0, 0, " ");
        InputDateLA_DayLA= new DspFieldData("InputDateLA_DayLA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        InputDateLA.addchild(InputDateLA_DayLA);
        InputDateLA_MonthLA= new DspFieldData("InputDateLA_MonthLA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        InputDateLA.addchild(InputDateLA_MonthLA);
        InputDateLA_MonthLA_MonthInvalid= new DspFieldData("InputDateLA_MonthLA_MonthInvalid", DspDataTypes.CB_INT, 0, 0, " ");
        InputDateLA_MonthLA.addchild(InputDateLA_MonthLA_MonthInvalid);
        InputDateLA_MonthLA_MonthIsFebruary= new DspFieldData("InputDateLA_MonthLA_MonthIsFebruary", DspDataTypes.CB_INT, 0, 0, " ");
        InputDateLA_MonthLA.addchild(InputDateLA_MonthLA_MonthIsFebruary);
        InputDateLA_YearLA= new DspFieldData("InputDateLA_YearLA", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        InputDateLA.addchild(InputDateLA_YearLA);
        ValidationResultLB= new DspFieldData("ValidationResultLB", DspDataTypes.CB_FLOAT, 1, 0, "9");
        ValidationResultLB_DateIsValid= new DspFieldData("ValidationResultLB_DateIsValid", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_DateIsValid);
        ValidationResultLB_DateNotNumeric= new DspFieldData("ValidationResultLB_DateNotNumeric", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_DateNotNumeric);
        ValidationResultLB_YearContainsZeros= new DspFieldData("ValidationResultLB_YearContainsZeros", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_YearContainsZeros);
        ValidationResultLB_MonthContainsZeros= new DspFieldData("ValidationResultLB_MonthContainsZeros", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_MonthContainsZeros);
        ValidationResultLB_DayContainsZeros= new DspFieldData("ValidationResultLB_DayContainsZeros", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_DayContainsZeros);
        ValidationResultLB_MonthGreaterThan12= new DspFieldData("ValidationResultLB_MonthGreaterThan12", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_MonthGreaterThan12);
        ValidationResultLB_DayTooGreatForMonth= new DspFieldData("ValidationResultLB_DayTooGreatForMonth", DspDataTypes.CB_INT, 0, 0, " ");
        ValidationResultLB.addchild(ValidationResultLB_DayTooGreatForMonth);
    }

    void perform() {
        Begin();
        CheckForValidDay();
    }
    public void Begin() {
        // Evaluate statement
        if(
            CobUtil.isnumeric(InputDateLA.valueStr)
            ) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                ValidationResultLB_DateNotNumeric.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        else if(
            InputDateLA_YearLA.doubleValue == DspConstants.ZEROS
            ) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                ValidationResultLB_YearContainsZeros.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        else if(
            InputDateLA_MonthLA.doubleValue == DspConstants.ZEROS
            ) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                ValidationResultLB_MonthContainsZeros.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        else if(
            InputDateLA_DayLA.doubleValue == DspConstants.ZEROS
            ) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                ValidationResultLB_DayContainsZeros.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        else if(
            (InputDateLA_MonthLA.doubleValue == InputDateLA_MonthLA_MonthInvalid.doubleValue)
            ) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                ValidationResultLB_MonthGreaterThan12.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            CheckForValidDay();
        }
        // Exit statement
        System.exit(1); // forced exit.
    }
    public void CheckForValidDay() {
        // Divide statement
        LeapQuot.doubleValue = (int)InputDateLA_YearLA.doubleValue / (int)400;
        LeapRemain.doubleValue = (int)InputDateLA_YearLA.doubleValue % (int)400;
        // If-Else statement
        if(LeapRemain.doubleValue == 0) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FILLER_LeapYear.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        } 
        else {
            // Divide statement
            LeapQuot.doubleValue = (int)InputDateLA_YearLA.doubleValue / (int)100;
            LeapRemain.doubleValue = (int)InputDateLA_YearLA.doubleValue % (int)100;
            // If-Else statement
            if(LeapRemain.doubleValue != 0) {
                // Divide statement
                LeapQuot.doubleValue = (int)InputDateLA_YearLA.doubleValue / (int)4;
                LeapRemain.doubleValue = (int)InputDateLA_YearLA.doubleValue % (int)4;
                // If-Else statement
                if(LeapRemain.doubleValue == 0) {
                    // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                    // in some cases it could be safely commented.
                    FILLER_LeapYear.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                } 
            } 
        } 
        // If-Else statement
        if((FILLER == FILLER_LeapYear) && ((InputDateLA_MonthLA == InputDateLA_MonthLA_MonthIsFebruary))) {
            // Move statement
            MonthDayTable_FILLER_DaysInMonth(2).doubleValue = 29;
        } 
        // If-Else statement
        if(InputDateLA_DayLA.doubleValue > MonthDayTable_FILLER_DaysInMonth(MonthLA).doubleValue) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            ValidationResultLB_DayTooGreatForMonth.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        } 
        else {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            ValidationResultLB_DateIsValid.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        } 
    }
}
