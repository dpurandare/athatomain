import java.io.*;
import fileio.*;

class Seq2Rel extends Object{
    DspFileObject SupplierFile_FO;
    DspFileObject SupplierFileSeq_FO;
    SupplierFileDataItem SupplierFile_DI;
    DspFieldData SupplierRecord;
    DspFieldData SupplierRecord_SupplierCode;
    DspFieldData SupplierRecord_SupplierName;
    DspFieldData SupplierRecord_SupplierAddress;
    SupplierFileSeqDataItem SupplierFileSeq_DI;
    DspFieldData SupplierRecordSeq;
    DspFieldData SupplierRecordSeq_EndOfFile;
    DspFieldData SupplierRecordSeq_SupplierCodeSeq;
    DspFieldData SupplierRecordSeq_SupplierNameSeq;
    DspFieldData SupplierRecordSeq_SupplierAddressSeq;
    DspFieldData SupplierStatus;
    DspFieldData SupplierKey;

    Seq2Rel(){
        SupplierFile_FO = new DspFileObject("RELSUPP.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SupplierFileSeq_FO = new DspFileObject("SEQSUPP.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SupplierRecord= new DspFieldData("SupplierRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        SupplierRecord_SupplierCode= new DspFieldData("SupplierRecord_SupplierCode", DspDataTypes.CB_FLOAT, 2, 0, "99");
        SupplierRecord.addchild(SupplierRecord_SupplierCode);
        SupplierRecord_SupplierName= new DspFieldData("SupplierRecord_SupplierName", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        SupplierRecord.addchild(SupplierRecord_SupplierName);
        SupplierRecord_SupplierAddress= new DspFieldData("SupplierRecord_SupplierAddress", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        SupplierRecord.addchild(SupplierRecord_SupplierAddress);
        SupplierRecordSeq= new DspFieldData("SupplierRecordSeq", DspDataTypes.CB_NULL, 0, 0, " ");
        SupplierRecordSeq_EndOfFile= new DspFieldData("SupplierRecordSeq_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SupplierRecordSeq.addchild(SupplierRecordSeq_EndOfFile);
        SupplierRecordSeq_SupplierCodeSeq= new DspFieldData("SupplierRecordSeq_SupplierCodeSeq", DspDataTypes.CB_FLOAT, 2, 0, "99");
        SupplierRecordSeq.addchild(SupplierRecordSeq_SupplierCodeSeq);
        SupplierRecordSeq_SupplierNameSeq= new DspFieldData("SupplierRecordSeq_SupplierNameSeq", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        SupplierRecordSeq.addchild(SupplierRecordSeq_SupplierNameSeq);
        SupplierRecordSeq_SupplierAddressSeq= new DspFieldData("SupplierRecordSeq_SupplierAddressSeq", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        SupplierRecordSeq.addchild(SupplierRecordSeq_SupplierAddressSeq);
        SupplierStatus= new DspFieldData("SupplierStatus", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        SupplierKey= new DspFieldData("SupplierKey", DspDataTypes.CB_FLOAT, 2, 0, "99");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        BufferedReader SupplierFileSeqbr = SupplierFileSeq_FO.getReader();
        SupplierFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        SupplierFileSeq_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = SupplierFileSeq_DI.read(SupplierFileSeqbr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            SupplierRecordSeq_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((SupplierRecordSeq == SupplierRecordSeq_EndOfFile))) {
            // Move statement
            SupplierKey.doubleValue = SupplierRecordSeq_SupplierCodeSeq.doubleValue;
            // Move statement
            SupplierRecord.valueStr = SupplierRecordSeq.valueStr;
            // Write statement
            bool i = CobUtil.write(SupplierFile_FO, SupplierRecord, null);
            // (XXX:802 - This is yet to be checked. if error found, report.)
            if(i == false) {
                // Display statement
                System.out.printf("%s%s\n", "Supplier status = ", SupplierStatus.valueStr);
            }
            // Read statement
            int i1 = SupplierFileSeq_DI.read(SupplierFileSeqbr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SupplierRecordSeq_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        SupplierFile_FO.close();
        SupplierFileSeq_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
