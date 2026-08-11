import fileio.*;

class PRINT_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord PRINT_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("FD_PRINT_RECORD", 6, 0, 0, "X(97)");
        PRINT_FILErecord.addField(fld_1);
        addRecord(PRINT_FILErecord);
        super.init();
    }
}
