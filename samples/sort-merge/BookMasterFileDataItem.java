import fileio.*;

class BookMasterFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord BookMasterFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("BMF_Record", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("BMF_Record_BMF_BookNum", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("BMF_Record_BMF_BookTitle", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("BMF_Record_BMF_AuthorName", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_3);
        BookMasterFilerecord.addField(fld_1);
        addRecord(BookMasterFilerecord);
        super.init();
    }
}
