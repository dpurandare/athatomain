import fileio.*;

class Book_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Book_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Book_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("Book_Rec_Bf_Book_Num", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("Book_Rec_Bf_Publisher_Num", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("Book_Rec_Bf_Book_Title", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_3);
        Book_Filerecord.addField(fld_1);
        addRecord(Book_Filerecord);
        super.init();
    }
}
