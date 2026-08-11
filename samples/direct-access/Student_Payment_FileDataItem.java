import fileio.*;

class Student_Payment_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Student_Payment_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SP_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SP_Rec_End_Of_SPF", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SP_Rec_SP_Student_Number", 2, 0, 0, "9(7)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SP_Rec_SP_Payment", 2, 15, 2, "9");
        fld_1.addchild(fld_1_3);
        Student_Payment_Filerecord.addField(fld_1);
        addRecord(Student_Payment_Filerecord);
        super.init();
    }
}
