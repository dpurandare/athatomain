import fileio.*;

class SORTED_NAMESDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SORTED_NAMESrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SORTED_REC", 6, 0, 0, "X(101)");
        SORTED_NAMESrecord.addField(fld_1);
        addRecord(SORTED_NAMESrecord);
        super.init();
    }
}
