import java.io.*;
import fileio.*;

class ReportExampleSummary extends Object{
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
    DspFieldData RateTable;
    DspFieldData RateTable_TableValues;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData RateTable_FILLER_City;
    DspFieldData RateTable_FILLER_City_FixedRate;
    DspFieldData MiscVariables;
    DspFieldData MiscVariables_Commission;
    DspFieldData MiscVariables_Percentage;
    DspFieldData MiscVariables_Salary;
    DspFieldData MiscVariables_SalesPersonNow;
    DspFieldData MiscVariables_CityNow;

    ReportExampleSummary(){
        SalesFile_FO = new DspFileObject("GBSALES.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PrintFile_FO = new DspFileObject("SUMMARYSALESREPORT.LPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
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
        RateTable= new DspFieldData("RateTable", DspDataTypes.CB_NULL, 0, 0, " ");
        RateTable_TableValues= new DspFieldData("RateTable_TableValues", DspDataTypes.CB_NULL, 0, 0, " ");
        RateTable.addchild(RateTable_TableValues);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        RateTable_TableValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        RateTable.addchild(filler);
        RateTable_FILLER_City= new DspFieldData("RateTable_FILLER_City", DspDataTypes.CB_NULL, 0, 0, " ");
        filler.addchild(RateTable_FILLER_City);
        RateTable_FILLER_City_FixedRate= new DspFieldData("RateTable_FILLER_City_FixedRate", DspDataTypes.CB_FLOAT, 15, 2, "9");
        RateTable_FILLER_City.addchild(RateTable_FILLER_City_FixedRate);
        MiscVariables= new DspFieldData("MiscVariables", DspDataTypes.CB_NULL, 0, 0, " ");
        MiscVariables_Commission= new DspFieldData("MiscVariables_Commission", DspDataTypes.CB_FLOAT, 15, 2, "9");
        MiscVariables.addchild(MiscVariables_Commission);
        MiscVariables_Percentage= new DspFieldData("MiscVariables_Percentage", DspDataTypes.CB_FLOAT, 10, 2, "V");
        MiscVariables.addchild(MiscVariables_Percentage);
        MiscVariables_Salary= new DspFieldData("MiscVariables_Salary", DspDataTypes.CB_FLOAT, 15, 2, "9");
        MiscVariables.addchild(MiscVariables_Salary);
        MiscVariables_SalesPersonNow= new DspFieldData("MiscVariables_SalesPersonNow", DspDataTypes.CB_FLOAT, 1, 0, "9");
        MiscVariables.addchild(MiscVariables_SalesPersonNow);
        MiscVariables_CityNow= new DspFieldData("MiscVariables_CityNow", DspDataTypes.CB_FLOAT, 1, 0, "9");
        MiscVariables.addchild(MiscVariables_CityNow);
    }

    void perform() {
    }
    void Main() {
        Begin();
        PrintSalaryReport();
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
        // Move statement
        MiscVariables_CityNow.doublevalue = SalesRecord_CityCode.doublevalue;
        // Move statement
        MiscVariables_SalesPersonNow.doublevalue = SalesRecord_SalesPersonNum.doublevalue;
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
