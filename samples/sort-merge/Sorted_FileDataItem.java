import fileio.*;

class Sorted_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Sorted_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Sorted_Rec", 6, 0, 0, "X(33)");
        Sorted_Filerecord.addField(fld_1);
        addRecord(Sorted_Filerecord);
        super.init();
    }
}
