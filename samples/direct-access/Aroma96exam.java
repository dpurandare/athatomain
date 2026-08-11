import java.io.*;
import fileio.*;

class Aroma96exam extends Object{
    DspFileObject Oil_Details_File_FO;
    DspFileObject Oil_Stock_File_FO;
    DspFileObject Trans_File_FO;
    DspFileObject Report_File_FO;
    DspFileObject Error_File_FO;
    Oil_Details_FileDataItem Oil_Details_File_DI;
    DspFieldData ODF_Rec;
    DspFieldData ODF_Rec_End_Of_ODF;
    DspFieldData ODF_Rec_Oil_Num_ODF;
    DspFieldData ODF_Rec_Oil_Name_ODF;
    DspFieldData ODF_Rec_Unit_Size_ODF;
    DspFieldData ODF_Rec_Unit_Cost_ODF;
    Oil_Stock_FileDataItem Oil_Stock_File_DI;
    DspFieldData OSF_Rec;
    DspFieldData OSF_Rec_Oil_Num_OSF;
    DspFieldData OSF_Rec_Qty_In_Stock_OSF;
    Trans_FileDataItem Trans_File_DI;
    DspFieldData Trans_Rec;
    DspFieldData Trans_Rec_End_Of_Trans;
    DspFieldData Trans_Rec_Type_Code;
    DspFieldData Trans_Rec_Type_Code_Add_To_Stock;
    DspFieldData Trans_Rec_Type_Code_Remove_From_Stock;
    DspFieldData Trans_Rec_Oil_Num;
    DspFieldData Trans_Rec_Oil_Num_Rel_Rec_Num;
    DspFieldData Trans_Rec_Oil_Num_FILLER;
    DspFieldData Trans_Rec_Qty;
    Error_FileDataItem Error_File_DI;
    DspFieldData Error_Rec;
    Report_FileDataItem Report_File_DI;
    DspFieldData Status_Codes;
    DspFieldData Status_Codes_ODF_Status;
    DspFieldData Status_Codes_OSF_Status;
    DspFieldData Status_Codes_OSF_Status_No_Error_Found;
    DspFieldData Status_Codes_OSF_Status_Rec_Not_Found;
    DspFieldData Stock_Value;

    Aroma96exam(){
        Oil_Details_File_FO = new DspFileObject("ODF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Oil_Stock_File_FO = new DspFileObject("OSF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Trans_File_FO = new DspFileObject("TRANS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Report_File_FO = new DspFileObject("OILSTOCK.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Error_File_FO = new DspFileObject("ERROR.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        ODF_Rec= new DspFieldData("ODF_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        ODF_Rec_End_Of_ODF= new DspFieldData("ODF_Rec_End_Of_ODF", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        ODF_Rec.addchild(ODF_Rec_End_Of_ODF);
        ODF_Rec_Oil_Num_ODF= new DspFieldData("ODF_Rec_Oil_Num_ODF", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        ODF_Rec.addchild(ODF_Rec_Oil_Num_ODF);
        ODF_Rec_Oil_Name_ODF= new DspFieldData("ODF_Rec_Oil_Name_ODF", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        ODF_Rec.addchild(ODF_Rec_Oil_Name_ODF);
        ODF_Rec_Unit_Size_ODF= new DspFieldData("ODF_Rec_Unit_Size_ODF", DspDataTypes.CB_FLOAT, 2, 0, "9(2)");
        ODF_Rec.addchild(ODF_Rec_Unit_Size_ODF);
        ODF_Rec_Unit_Cost_ODF= new DspFieldData("ODF_Rec_Unit_Cost_ODF", DspDataTypes.CB_FLOAT, 15, 2, "9");
        ODF_Rec.addchild(ODF_Rec_Unit_Cost_ODF);
        OSF_Rec= new DspFieldData("OSF_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        OSF_Rec_Oil_Num_OSF= new DspFieldData("OSF_Rec_Oil_Num_OSF", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        OSF_Rec.addchild(OSF_Rec_Oil_Num_OSF);
        OSF_Rec_Qty_In_Stock_OSF= new DspFieldData("OSF_Rec_Qty_In_Stock_OSF", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        OSF_Rec.addchild(OSF_Rec_Qty_In_Stock_OSF);
        Trans_Rec= new DspFieldData("Trans_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        Trans_Rec_End_Of_Trans= new DspFieldData("Trans_Rec_End_Of_Trans", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        Trans_Rec.addchild(Trans_Rec_End_Of_Trans);
        Trans_Rec_Type_Code= new DspFieldData("Trans_Rec_Type_Code", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Trans_Rec.addchild(Trans_Rec_Type_Code);
        Trans_Rec_Type_Code_Add_To_Stock= new DspFieldData("Trans_Rec_Type_Code_Add_To_Stock", DspDataTypes.CB_INT, 0, 0, " ");
        Trans_Rec_Type_Code.addchild(Trans_Rec_Type_Code_Add_To_Stock);
        Trans_Rec_Type_Code_Remove_From_Stock= new DspFieldData("Trans_Rec_Type_Code_Remove_From_Stock", DspDataTypes.CB_INT, 0, 0, " ");
        Trans_Rec_Type_Code.addchild(Trans_Rec_Type_Code_Remove_From_Stock);
        Trans_Rec_Oil_Num= new DspFieldData("Trans_Rec_Oil_Num", DspDataTypes.CB_NULL, 0, 0, " ");
        Trans_Rec.addchild(Trans_Rec_Oil_Num);
        Trans_Rec_Oil_Num_Rel_Rec_Num= new DspFieldData("Trans_Rec_Oil_Num_Rel_Rec_Num", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        Trans_Rec_Oil_Num.addchild(Trans_Rec_Oil_Num_Rel_Rec_Num);
        Trans_Rec_Oil_Num_FILLER= new DspFieldData("Trans_Rec_Oil_Num_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Trans_Rec_Oil_Num.addchild(Trans_Rec_Oil_Num_FILLER);
        Trans_Rec_Qty= new DspFieldData("Trans_Rec_Qty", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        Trans_Rec.addchild(Trans_Rec_Qty);
        Error_Rec= new DspFieldData("Error_Rec", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        Status_Codes= new DspFieldData("Status_Codes", DspDataTypes.CB_NULL, 0, 0, " ");
        Status_Codes_ODF_Status= new DspFieldData("Status_Codes_ODF_Status", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        Status_Codes.addchild(Status_Codes_ODF_Status);
        Status_Codes_OSF_Status= new DspFieldData("Status_Codes_OSF_Status", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        Status_Codes.addchild(Status_Codes_OSF_Status);
        Status_Codes_OSF_Status_No_Error_Found= new DspFieldData("Status_Codes_OSF_Status_No_Error_Found", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Status_Codes_OSF_Status.addchild(Status_Codes_OSF_Status_No_Error_Found);
        Status_Codes_OSF_Status_Rec_Not_Found= new DspFieldData("Status_Codes_OSF_Status_Rec_Not_Found", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Status_Codes_OSF_Status.addchild(Status_Codes_OSF_Status_Rec_Not_Found);
        Stock_Value= new DspFieldData("Stock_Value", DspDataTypes.CB_FLOAT, 15, 2, "9");
    }

    void perform() {
        Begin();
        Process_Transactions();
        Print_Stock_Report();
    }
    public void Begin() {
        BufferedReader Oil_Details_Filebr = Oil_Details_File_FO.getReader();
        BufferedReader Trans_Filebr = Trans_File_FO.getReader();
        Oil_Details_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
        Oil_Stock_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
        Error_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        Trans_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = Trans_File_DI.read(Trans_Filebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            Trans_Rec_End_Of_Trans.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((Trans_Rec == Trans_Rec_End_Of_Trans))) {
            // from para to para. : (XXX: 301-YTI)
            Process_Transactions();
        }
        Error_File_FO.close();
        Trans_File_FO.close();
        Report_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Initiate statement: (XXX: 921-NTI)
        // Move statement
        ODF_Rec_Oil_Name_ODF.valueStr = DspConstants.SPACES;
        // Start statement
        StartOptions startopts0 = new StartOptions();
        startopts0.type = 1;
        startopts0.op = 1;
        startopts0.keyValue = ODF_Rec_Oil_Name_ODF.valueStr;
        startopts0.withsize = 1;
        startopts0.withValue = NULL;
        startopts0.isreverse = 0;
        Oil_Details_File_FO.setStartOptions(startopts0);
        // Read statement
        int i1 = Oil_Details_File_DI.read(Oil_Details_Filebr);
        if(i1 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            ODF_Rec_End_Of_ODF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((ODF_Rec == ODF_Rec_End_Of_ODF))) {
            // from para to para. : (XXX: 301-YTI)
            Print_Stock_Report();
        }
        // Terminate statement: (XXX: 922-NTI)
        Oil_Details_File_FO.close();
        Oil_Stock_File_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void Process_Transactions() {
        try {
            BufferedReader Trans_Filebr = Trans_File_FO.getReader();
            // Read statement
            Oil_Stock_File_DI.readRandom((DspDataItem)Oil_Stock_File_DI, "Oil_Stock_File", null, 0, 0);
            // If-Else statement
            if((Status_Codes_OSF_Status == Status_Codes_OSF_Status_No_Error_Found)) {
                // Evaluate statement
                if(
                    (Trans_Rec_Type_Code.doubleValue == Trans_Rec_Type_Code_Add_To_Stock.doubleValue)
                    ) {
                        // Add statement
                        OSF_Rec_Qty_In_Stock_OSF.doubleValue = OSF_Rec_Qty_In_Stock_OSF.doubleValue + Trans_Rec_Qty.doubleValue;
                    }
                else if(
                    (Trans_Rec_Type_Code.doubleValue == Trans_Rec_Type_Code_Remove_From_Stock.doubleValue)
                    ) {
                        // Subtract statement
                        OSF_Rec_Qty_In_Stock_OSF.doubleValue = OSF_Rec_Qty_In_Stock_OSF.doubleValue - Trans_Rec_Qty.doubleValue;
                    }
                else {
                    // Display statement
                    System.out.printf("%s%s\n", "Type code not 1 or 2 Rec = ", Trans_Rec.valueStr);
                }
                // Rewrite statement
                CobUtil.rewrite(Oil_Details_File_FO, OSF_Rec, null);
            } 
            else {
                // If-Else statement
                if((Status_Codes_OSF_Status == Status_Codes_OSF_Status_Rec_Not_Found)) {
                    // Write statement
                    BufferedWriter Oil_Details_Filebw = Oil_Details_File_FO.getWriter();
                    Error_Rec.write(Oil_Details_Filebw);
                } 
            } 
            // Read statement
            int i3 = Trans_File_DI.read(Trans_Filebr);
            if(i3 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                Trans_Rec_End_Of_Trans.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void Print_Stock_Report() {
        BufferedReader Oil_Details_Filebr = Oil_Details_File_FO.getReader();
        // Move statement
        Trans_Rec_Oil_Num.valueStr = ODF_Rec_Oil_Num_ODF.doubleValue;
        // Read statement
        Oil_Stock_File_DI.readRandom((DspDataItem)Oil_Stock_File_DI, "Oil_Stock_File", null, 0, 0);
        // Compute statement
        Stock_Value.doubleValue = ODF_Rec_Unit_Cost_ODF.doubleValue * OSF_Rec_Qty_In_Stock_OSF.doubleValue;
        // Generate statement: (XXX: 923-NTI)
        // Read statement
        int i5 = Oil_Details_File_DI.read(Oil_Details_Filebr);
        if(i5 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            ODF_Rec_End_Of_ODF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
}
