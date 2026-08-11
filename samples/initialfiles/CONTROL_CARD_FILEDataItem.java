import fileio.*;

class CONTROL_CARD_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord CONTROL_CARD_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("CONTROL_RECORD", 6, 0, 0, "X(80)");
        CONTROL_CARD_FILErecord.addField(fld_1);
        addRecord(CONTROL_CARD_FILErecord);
        super.init();
    }
}
