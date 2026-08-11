import java.io.*;
import fileio.*;

class UnstringFileEg extends Object{
    DspFileObject VarLengthRecFile_FO;
    VarLengthRecFileDataItem VarLengthRecFile_DI;
    DspFieldData VarLenRec;
    DspFieldData VarLenRec_EndOfFile;
    DspFieldData VarLenRec_TypeCode;
    DspFieldData VarLenRec_TypeCode_DeleteSupplier;
    DspFieldData VarLenRec_TypeCode_DeleteVideo;
    DspFieldData VarLenRec_TypeCode_InsertVideo;
    DspFieldData VarLenRec_TypeCode_InsertSupplier;
    DspFieldData VarLenRec_TypeCode_ValidTypeCode;
    DspFieldData VarLenRec_RemainingRec;
    DspFieldData InsertSupplierRec;
    DspFieldData InsertSupplierRec_TransType;
    DspFieldData InsertSupplierRec_TransDate;
    DspFieldData InsertSupplierRec_Supplier_Code;
    DspFieldData InsertSupplierRec_Supplier_Name;
    DspFieldData InsertSupplierRec_Supplier_Address;
    DspFieldData InsertSupplierCounts;
    DspFieldData InsertSupplierCounts_DateCount;
    DspFieldData InsertSupplierCounts_DateCount_ValidDate;
    DspFieldData InsertSupplierCounts_SuppCodeCount;
    DspFieldData InsertSupplierCounts_SuppCodeCount_ValidSuppCode;
    DspFieldData InsertSupplierCounts_SuppNameCount;
    DspFieldData InsertSupplierCounts_SuppNameCount_ValidSuppName;
    DspFieldData InsertSupplierCounts_SuppAdrCount;
    DspFieldData InsertSupplierCounts_SuppAdrCount_ValidSuppAdr;
    DspFieldData StringEnd;

    UnstringFileEg(){
        VarLengthRecFile_FO = new DspFileObject("VarLen.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        VarLenRec= new DspFieldData("VarLenRec", DspDataTypes.CB_NULL, 0, 0, " ");
        VarLenRec_EndOfFile= new DspFieldData("VarLenRec_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        VarLenRec.addchild(VarLenRec_EndOfFile);
        VarLenRec_TypeCode= new DspFieldData("VarLenRec_TypeCode", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        VarLenRec.addchild(VarLenRec_TypeCode);
        VarLenRec_TypeCode_DeleteSupplier= new DspFieldData("VarLenRec_TypeCode_DeleteSupplier", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        VarLenRec_TypeCode.addchild(VarLenRec_TypeCode_DeleteSupplier);
        VarLenRec_TypeCode_DeleteVideo= new DspFieldData("VarLenRec_TypeCode_DeleteVideo", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        VarLenRec_TypeCode.addchild(VarLenRec_TypeCode_DeleteVideo);
        VarLenRec_TypeCode_InsertVideo= new DspFieldData("VarLenRec_TypeCode_InsertVideo", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        VarLenRec_TypeCode.addchild(VarLenRec_TypeCode_InsertVideo);
        VarLenRec_TypeCode_InsertSupplier= new DspFieldData("VarLenRec_TypeCode_InsertSupplier", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        VarLenRec_TypeCode.addchild(VarLenRec_TypeCode_InsertSupplier);
        VarLenRec_TypeCode_ValidTypeCode= new DspFieldData("VarLenRec_TypeCode_ValidTypeCode", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        VarLenRec_TypeCode.addchild(VarLenRec_TypeCode_ValidTypeCode);
        VarLenRec_RemainingRec= new DspFieldData("VarLenRec_RemainingRec", DspDataTypes.CB_CHRPTR, 78, 0, "X(78)");
        VarLenRec.addchild(VarLenRec_RemainingRec);
        InsertSupplierRec= new DspFieldData("InsertSupplierRec", DspDataTypes.CB_NULL, 0, 0, " ");
        InsertSupplierRec_TransType= new DspFieldData("InsertSupplierRec_TransType", DspDataTypes.CB_FLOAT, 1, 0, "9");
        InsertSupplierRec.addchild(InsertSupplierRec_TransType);
        InsertSupplierRec_TransDate= new DspFieldData("InsertSupplierRec_TransDate", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        InsertSupplierRec.addchild(InsertSupplierRec_TransDate);
        InsertSupplierRec_Supplier_Code= new DspFieldData("InsertSupplierRec_Supplier_Code", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        InsertSupplierRec.addchild(InsertSupplierRec_Supplier_Code);
        InsertSupplierRec_Supplier_Name= new DspFieldData("InsertSupplierRec_Supplier_Name", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        InsertSupplierRec.addchild(InsertSupplierRec_Supplier_Name);
        InsertSupplierRec_Supplier_Address= new DspFieldData("InsertSupplierRec_Supplier_Address", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        InsertSupplierRec.addchild(InsertSupplierRec_Supplier_Address);
        InsertSupplierCounts= new DspFieldData("InsertSupplierCounts", DspDataTypes.CB_NULL, 0, 0, " ");
        InsertSupplierCounts_DateCount= new DspFieldData("InsertSupplierCounts_DateCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        InsertSupplierCounts.addchild(InsertSupplierCounts_DateCount);
        InsertSupplierCounts_DateCount_ValidDate= new DspFieldData("InsertSupplierCounts_DateCount_ValidDate", DspDataTypes.CB_INT, 0, 0, " ");
        InsertSupplierCounts_DateCount.addchild(InsertSupplierCounts_DateCount_ValidDate);
        InsertSupplierCounts_SuppCodeCount= new DspFieldData("InsertSupplierCounts_SuppCodeCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        InsertSupplierCounts.addchild(InsertSupplierCounts_SuppCodeCount);
        InsertSupplierCounts_SuppCodeCount_ValidSuppCode= new DspFieldData("InsertSupplierCounts_SuppCodeCount_ValidSuppCode", DspDataTypes.CB_INT, 0, 0, " ");
        InsertSupplierCounts_SuppCodeCount.addchild(InsertSupplierCounts_SuppCodeCount_ValidSuppCode);
        InsertSupplierCounts_SuppNameCount= new DspFieldData("InsertSupplierCounts_SuppNameCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        InsertSupplierCounts.addchild(InsertSupplierCounts_SuppNameCount);
        InsertSupplierCounts_SuppNameCount_ValidSuppName= new DspFieldData("InsertSupplierCounts_SuppNameCount_ValidSuppName", DspDataTypes.CB_INT, 0, 0, " ");
        InsertSupplierCounts_SuppNameCount.addchild(InsertSupplierCounts_SuppNameCount_ValidSuppName);
        InsertSupplierCounts_SuppAdrCount= new DspFieldData("InsertSupplierCounts_SuppAdrCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        InsertSupplierCounts.addchild(InsertSupplierCounts_SuppAdrCount);
        InsertSupplierCounts_SuppAdrCount_ValidSuppAdr= new DspFieldData("InsertSupplierCounts_SuppAdrCount_ValidSuppAdr", DspDataTypes.CB_INT, 0, 0, " ");
        InsertSupplierCounts_SuppAdrCount.addchild(InsertSupplierCounts_SuppAdrCount_ValidSuppAdr);
        StringEnd= new DspFieldData("StringEnd", DspDataTypes.CB_FLOAT, 2, 0, "99");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        BufferedReader VarLengthRecFilebr = VarLengthRecFile_FO.getReader();
        VarLengthRecFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = VarLengthRecFile_DI.read(VarLengthRecFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            VarLenRec_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((VarLenRec == VarLenRec_EndOfFile))) {
            // Move statement
            InsertSupplierCounts.valueStr = DspConstants.ZEROS;
            // Perform statement
            for(StringEnd.doublevalue = 78; !(VarLenRec_RemainingRec((StringEnd)).valueStr != DspConstants.SPACES); StringEnd.doublevalue = StringEnd.doublevalue + (-1)) {
            }
            // If-Else statement
            if((VarLenRec_TypeCode == VarLenRec_TypeCode_InsertSupplier)) {
                // UNSTRING statement. 
                java.util.Vector <Object> fields0 = new java.util.Vector <Object>();
                fields0.add(InsertSupplierRec_TransDate);
                fields0.add(InsertSupplierRec_Supplier_Code);
                fields0.add(InsertSupplierRec_Supplier_Name);
                fields0.add(InsertSupplierRec_Supplier_Address);
                java.util.Vector<String> delims0 = new java.util.Vector<String>();
                delims0.add(new String(","));
                CobUtil.unString(VarLenRec_RemainingRec((1)).valueStr, fields0, delims0, null);
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                CheckForErrors();
            } 
            else {
                // If-Else statement
                if(!(VarLenRec_TypeCode == VarLenRec_TypeCode_ValidTypeCode)) {
                    // Display statement
                    System.out.printf("%s\n", DspConstants.SPACES);
                    // Display statement
                    System.out.printf("%s%s\n", "Record = ", VarLenRec((1)).valueStr);
                    // Display statement
                    System.out.printf("%s\n", "Type code is not valid");
                } 
            } 
            // Read statement
            int i1 = VarLengthRecFile_DI.read(VarLengthRecFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                VarLenRec_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        VarLengthRecFile_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void CheckForErrors() {
        // Display statement
        System.out.printf("%s\n", DspConstants.SPACES);
        // Display statement
        System.out.printf("%s%s\n", "Record = ", VarLenRec((1)).valueStr);
        // If-Else statement
        if(!(InsertSupplierCounts_DateCount == InsertSupplierCounts_DateCount_ValidDate)) {
            // Display statement
            System.out.printf("%s\n", "Date Size Error");
        } 
        // If-Else statement
        if(!(InsertSupplierCounts_SuppCodeCount == InsertSupplierCounts_SuppCodeCount_ValidSuppCode)) {
            // Display statement
            System.out.printf("%s\n", "Supplier Code Error");
        } 
        // If-Else statement
        if(!(InsertSupplierCounts_SuppNameCount == InsertSupplierCounts_SuppNameCount_ValidSuppName)) {
            // Display statement
            System.out.printf("%s\n", "Supplier name Error");
        } 
        // If-Else statement
        if(!(InsertSupplierCounts_SuppAdrCount == InsertSupplierCounts_SuppAdrCount_ValidSuppAdr)) {
            // Display statement
            System.out.printf("%s\n", "Supplier address Error");
        } 
    }
}
