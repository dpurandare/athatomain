import fileio.*;

class SeqVideoFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SeqVideoFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SeqVideoRecord", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SeqVideoRecord_EndOfFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SeqVideoRecord_SeqVideoCode", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SeqVideoRecord_SeqVideoTitle", 6, 0, 0, "X(40)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("SeqVideoRecord_SeqVideoSupplierCode", 2, 0, 0, "99");
        fld_1.addchild(fld_1_4);
        SeqVideoFilerecord.addField(fld_1);
        addRecord(SeqVideoFilerecord);
        super.init();
    }
}
