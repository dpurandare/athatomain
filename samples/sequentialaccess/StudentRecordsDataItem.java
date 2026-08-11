import fileio.*;

class StudentRecordsDataItem extends DspDataItem {

    void Init() {
        DspDataRecord StudentRecordsrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("StudentRecord", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("StudentRecord_EndOfStudentFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("StudentRecord_StudentID", 6, 0, 0, "X(7)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("filler", 6, 0, 0, "X(23)");
        fld_1.addchild(fld_1_3);
        StudentRecordsrecord.addField(fld_1);
        addRecord(StudentRecordsrecord);
        super.init();
    }
}
