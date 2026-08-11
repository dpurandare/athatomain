import fileio.*;

class Oil_Stock_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Oil_Stock_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("OSF_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("OSF_Rec_Oil_Num_OSF", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("OSF_Rec_Qty_In_Stock_OSF", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_2);
        Oil_Stock_Filerecord.addField(fld_1);
        addRecord(Oil_Stock_Filerecord);
        super.init();
    }
}
