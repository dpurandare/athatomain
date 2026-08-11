import java.io.*;
import fileio.*;

class SeqRead extends Object{
    DspFileObject StudentFile_FO;
    StudentFileDataItem StudentFile_DI;
    DspFieldData StudentDetails;
    DspFieldData StudentDetails_EndOfStudentFile;
    DspFieldData StudentDetails_StudentId;
    DspFieldData StudentDetails_StudentName;
    DspFieldData StudentDetails_StudentName_Surname;
    DspFieldData StudentDetails_StudentName_Initials;
    DspFieldData StudentDetails_DateOfBirth;
    DspFieldData StudentDetails_DateOfBirth_YOBirth;
    DspFieldData StudentDetails_DateOfBirth_MOBirth;
    DspFieldData StudentDetails_DateOfBirth_DOBirth;
    DspFieldData StudentDetails_CourseCode;
    DspFieldData StudentDetails_Gender;

    SeqRead(){
        StudentFile_FO = new DspFileObject("STUDENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        StudentDetails= new DspFieldData("StudentDetails", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentDetails_EndOfStudentFile= new DspFieldData("StudentDetails_EndOfStudentFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        StudentDetails.addchild(StudentDetails_EndOfStudentFile);
        StudentDetails_StudentId= new DspFieldData("StudentDetails_StudentId", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        StudentDetails.addchild(StudentDetails_StudentId);
        StudentDetails_StudentName= new DspFieldData("StudentDetails_StudentName", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentDetails.addchild(StudentDetails_StudentName);
        StudentDetails_StudentName_Surname= new DspFieldData("StudentDetails_StudentName_Surname", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        StudentDetails_StudentName.addchild(StudentDetails_StudentName_Surname);
        StudentDetails_StudentName_Initials= new DspFieldData("StudentDetails_StudentName_Initials", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        StudentDetails_StudentName.addchild(StudentDetails_StudentName_Initials);
        StudentDetails_DateOfBirth= new DspFieldData("StudentDetails_DateOfBirth", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentDetails.addchild(StudentDetails_DateOfBirth);
        StudentDetails_DateOfBirth_YOBirth= new DspFieldData("StudentDetails_DateOfBirth_YOBirth", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        StudentDetails_DateOfBirth.addchild(StudentDetails_DateOfBirth_YOBirth);
        StudentDetails_DateOfBirth_MOBirth= new DspFieldData("StudentDetails_DateOfBirth_MOBirth", DspDataTypes.CB_FLOAT, 2, 0, "9(2)");
        StudentDetails_DateOfBirth.addchild(StudentDetails_DateOfBirth_MOBirth);
        StudentDetails_DateOfBirth_DOBirth= new DspFieldData("StudentDetails_DateOfBirth_DOBirth", DspDataTypes.CB_FLOAT, 2, 0, "9(2)");
        StudentDetails_DateOfBirth.addchild(StudentDetails_DateOfBirth_DOBirth);
        StudentDetails_CourseCode= new DspFieldData("StudentDetails_CourseCode", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        StudentDetails.addchild(StudentDetails_CourseCode);
        StudentDetails_Gender= new DspFieldData("StudentDetails_Gender", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        StudentDetails.addchild(StudentDetails_Gender);
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        BufferedReader StudentFilebr = StudentFile_FO.getReader();
        StudentFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = StudentFile_DI.read(StudentFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            StudentDetails_EndOfStudentFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((StudentDetails == StudentDetails_EndOfStudentFile))) {
            // Display statement
            System.out.printf("%s%s%s%s%s%s%s\n", StudentDetails_StudentId.doubleValue, DspConstants.SPACES, StudentDetails_StudentName.valueStr, DspConstants.SPACES, StudentDetails_CourseCode.valueStr, DspConstants.SPACES, StudentDetails_DateOfBirth_YOBirth.doubleValue);
            // Read statement
            int i1 = StudentFile_DI.read(StudentFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                StudentDetails_EndOfStudentFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        StudentFile_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
