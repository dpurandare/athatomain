import fileio.*;

class SUPPLIER_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SUPPLIER_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SUPPLIER_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SUPPLIER_RECORD_SUPPLIER_CODE", 2, 0, 0, "99");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SUPPLIER_RECORD_SUPPLIER_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SUPPLIER_RECORD_SUPPLIER_ADDRESS", 6, 0, 0, "X(60)");
        fld_1.addchild(fld_1_3);
        SUPPLIER_FILErecord.addField(fld_1);
        addRecord(SUPPLIER_FILErecord);
        super.init();
    }
}
