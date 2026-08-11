import fileio.*;

class PHONE_FILE1DataItem extends DspDataItem {

    void Init() {
        DspDataRecord PHONE_FILE1record = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("PHONE_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("PHONE_RECORD_PHONE_LAST_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("PHONE_RECORD_PHONE_FIRST_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("PHONE_RECORD_PHONE_NUMBER", 6, 0, 0, "X(15)");
        fld_1.addchild(fld_1_3);
        PHONE_FILE1record.addField(fld_1);
        addRecord(PHONE_FILE1record);
        super.init();
    }
}
