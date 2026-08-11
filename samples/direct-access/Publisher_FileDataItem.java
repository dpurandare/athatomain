import fileio.*;

class Publisher_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Publisher_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Publisher_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("Publisher_Rec_Pf_Publisher_Num", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("Publisher_Rec_Pf_Publisher_Name", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("Publisher_Rec_Pf_Publisher_Address", 6, 0, 0, "X(40)");
        fld_1.addchild(fld_1_3);
        Publisher_Filerecord.addField(fld_1);
        addRecord(Publisher_Filerecord);
        super.init();
    }
}
