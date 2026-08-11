import java.io.*;
import fileio.*;

class PHNADD02 extends Object{
    DspFileObject PHONE_FILE2_FO;
    PHONE_FILE2DataItem PHONE_FILE2_DI;
    DspFieldData PHONE_RECORD;
    DspFieldData PHONE_RECORD_PHONE_LAST_NAME;
    DspFieldData PHONE_RECORD_PHONE_FIRST_NAME;
    DspFieldData PHONE_RECORD_PHONE_NUMBER;
    DspFieldData PROMPT_1;
    DspFieldData YES_NO;
    DspFieldData ENTRY_OK;
    DspFieldData PROMPT_1;
    DspFieldData PROMPT_2;
    DspFieldData PROMPT_3;

    PHNADD02(){
        PHONE_FILE2_FO = new DspFileObject("phone.dat", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PHONE_RECORD= new DspFieldData("PHONE_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        PHONE_RECORD_PHONE_LAST_NAME= new DspFieldData("PHONE_RECORD_PHONE_LAST_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        PHONE_RECORD.addchild(PHONE_RECORD_PHONE_LAST_NAME);
        PHONE_RECORD_PHONE_FIRST_NAME= new DspFieldData("PHONE_RECORD_PHONE_FIRST_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        PHONE_RECORD.addchild(PHONE_RECORD_PHONE_FIRST_NAME);
        PHONE_RECORD_PHONE_NUMBER= new DspFieldData("PHONE_RECORD_PHONE_NUMBER", DspDataTypes.CB_CHRPTR, 15, 0, "X(15)");
        PHONE_RECORD.addchild(PHONE_RECORD_PHONE_NUMBER);
        PROMPT_1= new DspFieldData("PROMPT_1", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        YES_NO= new DspFieldData("YES_NO", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        ENTRY_OK= new DspFieldData("ENTRY_OK", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        PROMPT_1= new DspFieldData("PROMPT_1", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        PROMPT_2= new DspFieldData("PROMPT_2", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        PROMPT_3= new DspFieldData("PROMPT_3", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
    }

    void perform() {
        MAIN-LOGIC();
    }
    void MAIN_LOGIC() {
        PROGRAM_BEGIN();
        D60_10_CHECK_FOR_SERIES_UPDATE();
        PROGRAM_DONE();
    }
    public void PROGRAM_BEGIN() {
        // Perform statement
        while ( !(YES_NO.valueStr == "N")) {
            // from para to para. : (XXX: 301-YTI)
            ADD_RECORDS();
        }
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        CLOSING_PROCEDURE();
    }
    public void D60_10_CHECK_FOR_SERIES_UPDATE() {
        // If-Else statement
        if(CobUtil.isnumeric(WB_SEQ_1.valueStr)) {
            // GO TO statement
            D60_30_CHECK_END();
        } 
        // If-Else statement
        if(CobUtil.isnumeric(WB_SEQ_2.valueStr)) {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            D62_SERIES_UPDATE();
            // GO TO statement
            D60_30_CHECK_END();
        } 
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            D67_LINE_UPDATE();
        } 
    }
    public void PROGRAM_DONE() {
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
