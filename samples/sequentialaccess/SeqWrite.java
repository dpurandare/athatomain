import java.io.*;
import fileio.*;

class SeqWrite extends Object{
    DspFileObject StudentFile_FO;
    StudentFileDataItem StudentFile_DI;
    DspFieldData StudentDetails;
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

    SeqWrite(){
        StudentFile_FO = new DspFileObject("STUDENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        StudentDetails= new DspFieldData("StudentDetails", DspDataTypes.CB_NULL, 0, 0, " ");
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
        GetStudentDetails();
    }
    public void Begin() {
        try {
            StudentFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Display statement
            System.out.printf("%s\n", "Enter student details using template below.  Enter no data to end.");
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            GetStudentDetails();
            // Perform statement
            while ( !(StudentDetails.valueStr == DspConstants.SPACES)) {
                // Write statement
                BufferedWriter StudentFilebw = StudentFile_FO.getWriter();
                StudentDetails.write(StudentFilebw);
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                GetStudentDetails();
            }
            StudentFile_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GetStudentDetails() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "Enter - StudId, Surname, Initials, YOB, MOB, DOB, Course, Gender");
            // Display statement
            System.out.printf("%s\n", "NNNNNNNSSSSSSSSIIYYYYMMDDCCCCG");
            // Accept statement
            consoleIn.read(cbuf, 0,StudentDetails.length);
            StudentDetails.setVal(new String(cbuf, 0, StudentDetails.length));
            consoleIn.readLine();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
