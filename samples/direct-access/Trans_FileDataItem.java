import fileio.*;

class Trans_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Trans_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Trans_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("Trans_Rec_End_Of_Trans", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("Trans_Rec_Type_Code", 2, 0, 0, "9");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_2_1 = new DspFieldData("Trans_Rec_Type_Code_Add_To_Stock", 1, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_1);
        DspFieldData fld_1_2_2 = new DspFieldData("Trans_Rec_Type_Code_Remove_From_Stock", 1, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_2);
        DspFieldData fld_1_3 = new DspFieldData("Trans_Rec_Oil_Num", 0, 0, 0, " ");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_3_1 = new DspFieldData("Trans_Rec_Oil_Num_Rel_Rec_Num", 2, 0, 0, "9(3)");
        fld_1_3.addchild(fld_1_3_1);
        DspFieldData fld_1_3_2 = new DspFieldData("filler", 2, 0, 0, "9");
        fld_1_3.addchild(fld_1_3_2);
        DspFieldData fld_1_4 = new DspFieldData("Trans_Rec_Qty", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_4);
        Trans_Filerecord.addField(fld_1);
        addRecord(Trans_Filerecord);
        super.init();
    }
}
