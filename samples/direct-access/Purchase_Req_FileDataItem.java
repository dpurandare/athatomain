import fileio.*;

class Purchase_Req_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Purchase_Req_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Pr_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("Pr_Rec_Pr_Number", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("Pr_Rec_Pr_Lecturer_Name", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("Pr_Rec_Pr_Book_Num", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("Pr_Rec_Pr_Module_Code", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("Pr_Rec_Pr_Copies_Required", 2, 0, 0, "9(3)");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("Pr_Rec_Pr_Semester", 2, 0, 0, "9");
        fld_1.addchild(fld_1_6);
        Purchase_Req_Filerecord.addField(fld_1);
        addRecord(Purchase_Req_Filerecord);
        super.init();
    }
}
