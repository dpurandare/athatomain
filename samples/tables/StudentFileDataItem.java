import fileio.*;

class StudentFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord StudentFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("StudentDetails", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("StudentDetails_EndOfStudentFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("StudentDetails_StudentId", 2, 0, 0, "9(7)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("StudentDetails_StudentName", 0, 0, 0, " ");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_3_1 = new DspFieldData("StudentDetails_StudentName_Surname", 6, 0, 0, "X(8)");
        fld_1_3.addchild(fld_1_3_1);
        DspFieldData fld_1_3_2 = new DspFieldData("StudentDetails_StudentName_Initials", 6, 0, 0, "XX");
        fld_1_3.addchild(fld_1_3_2);
        DspFieldData fld_1_4 = new DspFieldData("StudentDetails_DateOfBirth", 0, 0, 0, " ");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_4_1 = new DspFieldData("StudentDetails_DateOfBirth_YOBirth", 2, 0, 0, "9(4)");
        fld_1_4.addchild(fld_1_4_1);
        DspFieldData fld_1_4_2 = new DspFieldData("StudentDetails_DateOfBirth_MOBirth", 2, 0, 0, "9(2)");
        fld_1_4.addchild(fld_1_4_2);
        DspFieldData fld_1_4_3 = new DspFieldData("StudentDetails_DateOfBirth_DOBirth", 2, 0, 0, "9(2)");
        fld_1_4.addchild(fld_1_4_3);
        DspFieldData fld_1_5 = new DspFieldData("StudentDetails_CourseCode", 6, 0, 0, "X(4)");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("StudentDetails_Gender", 6, 0, 0, "X");
        fld_1.addchild(fld_1_6);
        StudentFilerecord.addField(fld_1);
        addRecord(StudentFilerecord);
        super.init();
    }
}
