import fileio.*;

class InsertionsFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord InsertionsFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("InsertionRec", 6, 0, 0, "X(30)");
        InsertionsFilerecord.addField(fld_1);
        addRecord(InsertionsFilerecord);
        super.init();
    }
}
