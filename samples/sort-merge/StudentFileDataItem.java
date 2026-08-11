import fileio.*;

class StudentFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord StudentFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("StudentRec", 6, 0, 0, "X(30)");
        DspFieldData fld_1_1 = new DspFieldData("StudentRec_EndOfFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        StudentFilerecord.addField(fld_1);
        addRecord(StudentFilerecord);
        super.init();
    }
}
