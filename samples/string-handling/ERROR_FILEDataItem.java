import fileio.*;

class ERROR_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord ERROR_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("ERROR_REC", 6, 0, 0, "X(99)");
        ERROR_FILErecord.addField(fld_1);
        addRecord(ERROR_FILErecord);
        super.init();
    }
}
