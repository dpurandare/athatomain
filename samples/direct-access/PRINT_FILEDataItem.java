import fileio.*;

class Print_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Print_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Print_Line", 6, 0, 0, "X(76)");
        Print_Filerecord.addField(fld_1);
        addRecord(Print_Filerecord);
        super.init();
    }
}
