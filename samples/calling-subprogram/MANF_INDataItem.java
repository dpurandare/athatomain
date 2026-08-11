import fileio.*;

class MANF_INDataItem extends DspDataItem {

    void Init() {
        DspDataRecord MANF_INrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("IN_MANF_REC", 6, 0, 0, "X(104)");
        MANF_INrecord.addField(fld_1);
        addRecord(MANF_INrecord);
        super.init();
    }
}
