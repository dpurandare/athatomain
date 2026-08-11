import java.io.*;
import fileio.*;

class ReportExampleA extends Object{
    DspFileObject SalesFile_FO;
    DspFileObject PrintFile_FO;
    SalesFileDataItem SalesFile_DI;
    DspFieldData SalesRecord;
    DspFieldData SalesRecord_EndOfFile;
    DspFieldData SalesRecord_CityCode;
    DspFieldData SalesRecord_SalesPersonNum;
    DspFieldData SalesRecord_ValueOfSale;
    PrintFileDataItem PrintFile_DI;
    DspFieldData NameTable;
    DspFieldData NameTable_TableValues;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData NameTable_FILLER_CityName;

    ReportExampleA(){
        SalesFile_FO = new DspFileObject("GBSALES.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PrintFile_FO = new DspFileObject("SALESREPORTA.LPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SalesRecord= new DspFieldData("SalesRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        SalesRecord_EndOfFile= new DspFieldData("SalesRecord_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SalesRecord.addchild(SalesRecord_EndOfFile);
        SalesRecord_CityCode= new DspFieldData("SalesRecord_CityCode", DspDataTypes.CB_FLOAT, 1, 0, "9");
        SalesRecord.addchild(SalesRecord_CityCode);
        SalesRecord_SalesPersonNum= new DspFieldData("SalesRecord_SalesPersonNum", DspDataTypes.CB_FLOAT, 1, 0, "9");
        SalesRecord.addchild(SalesRecord_SalesPersonNum);
        SalesRecord_ValueOfSale= new DspFieldData("SalesRecord_ValueOfSale", DspDataTypes.CB_FLOAT, 15, 2, "9");
        SalesRecord.addchild(SalesRecord_ValueOfSale);
        NameTable= new DspFieldData("NameTable", DspDataTypes.CB_NULL, 0, 0, " ");
        NameTable_TableValues= new DspFieldData("NameTable_TableValues", DspDataTypes.CB_NULL, 0, 0, " ");
        NameTable.addchild(NameTable_TableValues);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 18, 0, "X(18)");
        NameTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 18, 0, "X(18)");
        NameTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 18, 0, "X(18)");
        NameTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        NameTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        NameTable.addchild(filler);
        NameTable_FILLER_CityName= new DspFieldData("NameTable_FILLER_CityName", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        filler.addchild(NameTable_FILLER_CityName);
    }

    void perform() {
    }
    public void Begin() {
        BufferedReader SalesFilebr = SalesFile_FO.getReader();
        SalesFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        PrintFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = SalesFile_DI.read(SalesFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            SalesRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Initiate statement: (XXX: 921-NTI)
        // Perform statement
        while ( !((SalesRecord == SalesRecord_EndOfFile))) {
            // from para to para. : (XXX: 301-YTI)
            PrintSalaryReport();
        }
        // Terminate statement: (XXX: 922-NTI)
        SalesFile_FO.close();
        PrintFile_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void PrintSalaryReport() {
        BufferedReader SalesFilebr = SalesFile_FO.getReader();
        // Generate statement: (XXX: 923-NTI)
        // Read statement
        int i1 = SalesFile_DI.read(SalesFilebr);
        if(i1 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            SalesRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
}
