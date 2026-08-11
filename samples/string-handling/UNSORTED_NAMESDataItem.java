import fileio.*;

class UNSORTED_NAMESDataItem extends DspDataItem {

    void Init() {
        DspDataRecord UNSORTED_NAMESrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("UNSORTED_REC", 6, 0, 0, "X(99)");
        UNSORTED_NAMESrecord.addField(fld_1);
        addRecord(UNSORTED_NAMESrecord);
        super.init();
    }
}
