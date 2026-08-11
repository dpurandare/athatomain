import fileio.*;

class Student_Master_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Student_Master_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SM_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SM_Rec_End_Of_SMF", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SM_Rec_SM_Student_Number", 2, 0, 0, "9(7)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SM_Rec_SM_Student_Name", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("filler", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("SM_Rec_SM_Fees_Owed", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("SM_Rec_SM_Amount_Paid", 2, 15, 2, "9");
        fld_1.addchild(fld_1_6);
        Student_Master_Filerecord.addField(fld_1);
        addRecord(Student_Master_Filerecord);
        super.init();
    }
}
