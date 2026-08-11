import java.io.*;
import fileio.*;

class PHNADD01 extends Object{
    DspFileObject PHONE_FILE1_FO;
    PHONE_FILE1DataItem PHONE_FILE1_DI;
    DspFieldData PHONE_RECORD;
    DspFieldData PHONE_RECORD_PHONE_LAST_NAME;
    DspFieldData PHONE_RECORD_PHONE_FIRST_NAME;
    DspFieldData PHONE_RECORD_PHONE_NUMBER;
    DspFieldData PROMPT_1;
    DspFieldData PROMPT_2;
    DspFieldData PROMPT_3;
    DspFieldData YES_NO;
    DspFieldData ENTRY_OK;

    PHNADD01(){
        PHONE_FILE1_FO = new DspFileObject("phone.dat", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PHONE_RECORD= new DspFieldData("PHONE_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        PHONE_RECORD_PHONE_LAST_NAME= new DspFieldData("PHONE_RECORD_PHONE_LAST_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        PHONE_RECORD.addchild(PHONE_RECORD_PHONE_LAST_NAME);
        PHONE_RECORD_PHONE_FIRST_NAME= new DspFieldData("PHONE_RECORD_PHONE_FIRST_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        PHONE_RECORD.addchild(PHONE_RECORD_PHONE_FIRST_NAME);
        PHONE_RECORD_PHONE_NUMBER= new DspFieldData("PHONE_RECORD_PHONE_NUMBER", DspDataTypes.CB_CHRPTR, 15, 0, "X(15)");
        PHONE_RECORD.addchild(PHONE_RECORD_PHONE_NUMBER);
        PROMPT_1= new DspFieldData("PROMPT_1", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        PROMPT_2= new DspFieldData("PROMPT_2", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        PROMPT_3= new DspFieldData("PROMPT_3", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
        YES_NO= new DspFieldData("YES_NO", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        ENTRY_OK= new DspFieldData("ENTRY_OK", DspDataTypes.CB_CHRPTR, 1, 0, "X");
    }

    void perform() {
        MAIN-LOGIC();
    }
    void MAIN_LOGIC() {
        PROGRAM_BEGIN();
        PROGRAM_DONE();
        OPENING_PROCEDURE();
        CLOSING_PROCEDURE();
        ADD_RECORDS();
        GET_FIELDS();
        VALIDATE_FIELDS();
        ADD_THIS_RECORD();
        GO_AGAIN();
    }
    public void PROGRAM_BEGIN() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        OPENING_PROCEDURE();
        // Display statement
        System.out.printf("%s%s\n", PROMPT_1.valueStr, " ? ");
        // Move statement
        YES_NO.valueStr = "Y";
        // Perform statement
        while ( !(YES_NO.valueStr == "N")) {
            // from para to para. : (XXX: 301-YTI)
            ADD_RECORDS();
        }
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        CLOSING_PROCEDURE();
    }
    public void PROGRAM_DONE() {
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void OPENING_PROCEDURE() {
        PHONE_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
    }
    public void CLOSING_PROCEDURE() {
        PHONE_FILE_FO.close();
    }
    public void ADD_RECORDS() {
        // Move statement
        ENTRY_OK.valueStr = "N";
        // Perform statement
        while ( !(ENTRY_OK.valueStr == "Y")) {
            // from para to para. : (XXX: 301-YTI)
            GET_FIELDS();
        }
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        ADD_THIS_RECORD();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        GO_AGAIN();
    }
    public void GET_FIELDS() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Move statement
            PHONE_RECORD.valueStr = DspConstants.SPACES;
            // Display statement
            System.out.printf("%s%s\n", PROMPT_1.valueStr, " ? ");
            // Accept statement
            consoleIn.read(cbuf, 0,PHONE_RECORD_PHONE_LAST_NAME.length);
            PHONE_RECORD_PHONE_LAST_NAME.setVal(new String(cbuf, 0, PHONE_RECORD_PHONE_LAST_NAME.length));
            consoleIn.readLine();
            // Display statement
            System.out.printf("%s%s\n", PROMPT_2.valueStr, " ? ");
            // Accept statement
            consoleIn.read(cbuf, 0,PHONE_RECORD_PHONE_FIRST_NAME.length);
            PHONE_RECORD_PHONE_FIRST_NAME.setVal(new String(cbuf, 0, PHONE_RECORD_PHONE_FIRST_NAME.length));
            consoleIn.readLine();
            // Display statement
            System.out.printf("%s%s\n", PROMPT_3.valueStr, " ? ");
            // Accept statement
            consoleIn.read(cbuf, 0,PHONE_RECORD_PHONE_NUMBER.length);
            PHONE_RECORD_PHONE_NUMBER.setVal(new String(cbuf, 0, PHONE_RECORD_PHONE_NUMBER.length));
            consoleIn.readLine();
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            VALIDATE_FIELDS();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void VALIDATE_FIELDS() {
        // Move statement
        ENTRY_OK.valueStr = "Y";
        // If-Else statement
        if(PHONE_RECORD_PHONE_LAST_NAME.valueStr == DspConstants.SPACES) {
            // Display statement
            System.out.printf("%s\n", "LAST NAME MUST BE ENTERED");
            // Move statement
            ENTRY_OK.valueStr = "N";
        } 
    }
    public void ADD_THIS_RECORD() {
        try {
            // Write statement
            BufferedWriter PHONE_FILE1bw = PHONE_FILE1_FO.getWriter();
            PHONE_RECORD.write(PHONE_FILE1bw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GO_AGAIN() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "GO AGAIN?");
            // Accept statement
            consoleIn.read(cbuf, 0,YES_NO.length);
            YES_NO.setVal(new String(cbuf, 0, YES_NO.length));
            consoleIn.readLine();
            // If-Else statement
            if(YES_NO.valueStr == "y") {
                // Move statement
                YES_NO.valueStr = "Y";
            } 
            // If-Else statement
            if(YES_NO.valueStr != "Y") {
                // Move statement
                YES_NO.valueStr = "N";
            } 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
