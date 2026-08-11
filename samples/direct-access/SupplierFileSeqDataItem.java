import fileio.*;

class SupplierFileSeqDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SupplierFileSeqrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SupplierRecordSeq", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SupplierRecordSeq_EndOfFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SupplierRecordSeq_SupplierCodeSeq", 2, 0, 0, "99");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SupplierRecordSeq_SupplierNameSeq", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("SupplierRecordSeq_SupplierAddressSeq", 6, 0, 0, "X(50)");
        fld_1.addchild(fld_1_4);
        SupplierFileSeqrecord.addField(fld_1);
        addRecord(SupplierFileSeqrecord);
        super.init();
    }
}
