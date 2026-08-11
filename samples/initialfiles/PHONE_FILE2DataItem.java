import fileio.*;

class PHONE_FILE2DataItem extends DspDataItem {

    void Init() {
        DspDataRecord PHONE_FILE2record = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("PHONE_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("PHONE_RECORD_PHONE_LAST_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("PHONE_RECORD_PHONE_FIRST_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("PHONE_RECORD_PHONE_NUMBER", 6, 0, 0, "X(15)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1 = new DspFieldData("PROMPT_1", 6, 0, 0, "X(9)");
        PHONE_FILE2record.addField(fld_1);
        PHONE_FILE2record.addField(fld_2);
        addRecord(PHONE_FILE2record);
        super.init();
    }
}
