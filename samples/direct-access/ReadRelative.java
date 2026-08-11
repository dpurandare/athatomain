import java.io.*;
import fileio.*;

class ReadRelative extends Object{
    DspFileObject SupplierFile_FO;
    SupplierFileDataItem SupplierFile_DI;
    DspFieldData SupplierRecord;
    DspFieldData SupplierRecord_EndOfFile;
    DspFieldData SupplierRecord_SupplierCode;
    DspFieldData SupplierRecord_SupplierName;
    DspFieldData SupplierRecord_SupplierAddress;
    DspFieldData SupplierStatus;
    DspFieldData SupplierStatus_RecordFound;
    DspFieldData SupplierKey;
    DspFieldData PrnSupplierRecord;
    DspFieldData PrnSupplierRecord_PrnSupplierCode;
    DspFieldData PrnSupplierRecord_PrnSupplierName;
    DspFieldData PrnSupplierRecord_PrnSupplierAddress;
    DspFieldData ReadType;
    DspFieldData ReadType_DirectRead;
    DspFieldData ReadType_SequentialRead;

    ReadRelative(){
        SupplierFile_FO = new DspFileObject("RELSUPP.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SupplierRecord= new DspFieldData("SupplierRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        SupplierRecord_EndOfFile= new DspFieldData("SupplierRecord_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SupplierRecord.addchild(SupplierRecord_EndOfFile);
        SupplierRecord_SupplierCode= new DspFieldData("SupplierRecord_SupplierCode", DspDataTypes.CB_FLOAT, 2, 0, "99");
        SupplierRecord.addchild(SupplierRecord_SupplierCode);
        SupplierRecord_SupplierName= new DspFieldData("SupplierRecord_SupplierName", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        SupplierRecord.addchild(SupplierRecord_SupplierName);
        SupplierRecord_SupplierAddress= new DspFieldData("SupplierRecord_SupplierAddress", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        SupplierRecord.addchild(SupplierRecord_SupplierAddress);
        SupplierStatus= new DspFieldData("SupplierStatus", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        SupplierStatus_RecordFound= new DspFieldData("SupplierStatus_RecordFound", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        SupplierStatus.addchild(SupplierStatus_RecordFound);
        SupplierKey= new DspFieldData("SupplierKey", DspDataTypes.CB_FLOAT, 2, 0, "99");
        PrnSupplierRecord= new DspFieldData("PrnSupplierRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        PrnSupplierRecord_PrnSupplierCode= new DspFieldData("PrnSupplierRecord_PrnSupplierCode", DspDataTypes.CB_FLOAT, 10, 0, "B");
        PrnSupplierRecord.addchild(PrnSupplierRecord_PrnSupplierCode);
        PrnSupplierRecord_PrnSupplierName= new DspFieldData("PrnSupplierRecord_PrnSupplierName", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        PrnSupplierRecord.addchild(PrnSupplierRecord_PrnSupplierName);
        PrnSupplierRecord_PrnSupplierAddress= new DspFieldData("PrnSupplierRecord_PrnSupplierAddress", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        PrnSupplierRecord.addchild(PrnSupplierRecord_PrnSupplierAddress);
        ReadType= new DspFieldData("ReadType", DspDataTypes.CB_FLOAT, 1, 0, "9");
        ReadType_DirectRead= new DspFieldData("ReadType_DirectRead", DspDataTypes.CB_INT, 0, 0, " ");
        ReadType.addchild(ReadType_DirectRead);
        ReadType_SequentialRead= new DspFieldData("ReadType_SequentialRead", DspDataTypes.CB_INT, 0, 0, " ");
        ReadType.addchild(ReadType_SequentialRead);
    }

    void perform() {
        BEGIN();
        DisplayRecord();
    }
    public void BEGIN() {
        try {
                BufferedReader SupplierFilebr = SupplierFile_FO.getReader();
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            SupplierFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            // Display statement
            System.out.printf("%s", "Read type : Direct read = 1, Sequential read = 2 --> ");
            // Accept statement
            consoleIn.read(cbuf, 0,ReadType.length);
            ReadType.setVal(new String(cbuf, 0, ReadType.length));
            consoleIn.readLine();
            // If-Else statement
            if((ReadType == ReadType_DirectRead)) {
                // Display statement
                System.out.printf("%s", "Enter supplier code key (2 digits) --> ");
                // Accept statement
                consoleIn.read(cbuf, 0,SupplierKey.length);
                SupplierKey.setVal(new String(cbuf, 0, SupplierKey.length));
                consoleIn.readLine();
                // Read statement
                SupplierFile_DI.readRandom((DspDataItem)SupplierFile_DI, "SupplierFile", null, 0, 0);
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                DisplayRecord();
            } 
            // If-Else statement
            if((ReadType == ReadType_SequentialRead)) {
                // Read statement
                int i1 = SupplierFile_DI.read(SupplierFilebr);
                if(i1 == 1) {
                    // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                    // in some cases it could be safely commented.
                    SupplierRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                }
                // Perform statement
            while ( !((SupplierRecord == SupplierRecord_EndOfFile))) {
                    // Perform statement
                    // from para to para. : (XXX: 301-YTI)
                    DisplayRecord();
                    // Read statement
                    int i2 = SupplierFile_DI.read(SupplierFilebr);
                    if(i2 == 1) {
                        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                        // in some cases it could be safely commented.
                        SupplierRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                    }
            }
            } 
            SupplierFile_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void DisplayRecord() {
        // If-Else statement
        if((SupplierStatus == SupplierStatus_RecordFound)) {
            // Move statement
            PrnSupplierRecord_PrnSupplierCode.doubleValue = SupplierRecord_SupplierCode.doubleValue;
            // Move statement
            PrnSupplierRecord_PrnSupplierName.valueStr = SupplierRecord_SupplierName.valueStr;
            // Move statement
            PrnSupplierRecord_PrnSupplierAddress.valueStr = SupplierRecord_SupplierAddress.valueStr;
            // Display statement
        } 
    }
}
