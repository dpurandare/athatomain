import fileio.*;

class PRINT_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord PRINT_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("PRINT_REC", 6, 0, 0, "X(120)");
        DspFieldData fld_1 = new DspFieldData("DUMMY_RECORD", 6, 0, 0, "X(120)");
        PRINT_FILErecord.addField(fld_1);
        PRINT_FILErecord.addField(fld_2);
        addRecord(PRINT_FILErecord);
        super.init();
    }
}
