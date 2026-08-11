import fileio.*;

class Oil_Details_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Oil_Details_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("ODF_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("ODF_Rec_End_Of_ODF", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("ODF_Rec_Oil_Num_ODF", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("ODF_Rec_Oil_Name_ODF", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("ODF_Rec_Unit_Size_ODF", 2, 0, 0, "9(2)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("ODF_Rec_Unit_Cost_ODF", 2, 15, 2, "9");
        fld_1.addchild(fld_1_5);
        Oil_Details_Filerecord.addField(fld_1);
        addRecord(Oil_Details_Filerecord);
        super.init();
    }
}
