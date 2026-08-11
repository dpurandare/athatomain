import fileio.*;

class Error_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Error_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Error_Rec", 6, 0, 0, "X(10)");
        Error_Filerecord.addField(fld_1);
        addRecord(Error_Filerecord);
        super.init();
    }
}
