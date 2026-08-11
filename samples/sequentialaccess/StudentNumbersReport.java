import java.io.*;
import fileio.*;

class StudentNumbersReport extends Object{
    DspFileObject StudentFile_FO;
    DspFileObject ReportFile_FO;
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
    DspFieldData StudentDetails_Gender_Male;
    ReportFileDataItem ReportFile_DI;
    DspFieldData PrintLine;
    DspFieldData HeadingLine;
    DspFieldData StudentTotalLine;
    DspFieldData StudentTotalLine_FILLER;
    DspFieldData StudentTotalLine_PrnStudentCount;
    DspFieldData MaleTotalLine;
    DspFieldData MaleTotalLine_FILLER;
    DspFieldData MaleTotalLine_PrnMaleCount;
    DspFieldData FemaleTotalLine;
    DspFieldData FemaleTotalLine_FILLER;
    DspFieldData FemaleTotalLine_PrnFemaleCount;
    DspFieldData WorkTotals;
    DspFieldData WorkTotals_StudentCount;
    DspFieldData WorkTotals_MaleCount;
    DspFieldData WorkTotals_FemaleCount;

    StudentNumbersReport(){
        StudentFile_FO = new DspFileObject("STUDENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        ReportFile_FO = new DspFileObject("STUDENTS.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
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
        StudentDetails_Gender_Male= new DspFieldData("StudentDetails_Gender_Male", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        StudentDetails_Gender.addchild(StudentDetails_Gender_Male);
        PrintLine= new DspFieldData("PrintLine", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        HeadingLine= new DspFieldData("HeadingLine", DspDataTypes.CB_CHRPTR, 21, 0, "X(21)");
        StudentTotalLine= new DspFieldData("StudentTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentTotalLine_FILLER= new DspFieldData("StudentTotalLine_FILLER", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        StudentTotalLine.addchild(StudentTotalLine_FILLER);
        StudentTotalLine_PrnStudentCount= new DspFieldData("StudentTotalLine_PrnStudentCount", DspDataTypes.CB_FLOAT, 20, 0, "Z");
        StudentTotalLine.addchild(StudentTotalLine_PrnStudentCount);
        MaleTotalLine= new DspFieldData("MaleTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        MaleTotalLine_FILLER= new DspFieldData("MaleTotalLine_FILLER", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        MaleTotalLine.addchild(MaleTotalLine_FILLER);
        MaleTotalLine_PrnMaleCount= new DspFieldData("MaleTotalLine_PrnMaleCount", DspDataTypes.CB_FLOAT, 20, 0, "Z");
        MaleTotalLine.addchild(MaleTotalLine_PrnMaleCount);
        FemaleTotalLine= new DspFieldData("FemaleTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        FemaleTotalLine_FILLER= new DspFieldData("FemaleTotalLine_FILLER", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        FemaleTotalLine.addchild(FemaleTotalLine_FILLER);
        FemaleTotalLine_PrnFemaleCount= new DspFieldData("FemaleTotalLine_PrnFemaleCount", DspDataTypes.CB_FLOAT, 20, 0, "Z");
        FemaleTotalLine.addchild(FemaleTotalLine_PrnFemaleCount);
        WorkTotals= new DspFieldData("WorkTotals", DspDataTypes.CB_NULL, 0, 0, " ");
        WorkTotals_StudentCount= new DspFieldData("WorkTotals_StudentCount", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        WorkTotals.addchild(WorkTotals_StudentCount);
        WorkTotals_MaleCount= new DspFieldData("WorkTotals_MaleCount", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        WorkTotals.addchild(WorkTotals_MaleCount);
        WorkTotals_FemaleCount= new DspFieldData("WorkTotals_FemaleCount", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        WorkTotals.addchild(WorkTotals_FemaleCount);
    }

    void perform() {
        Begin();
        PrintReportLines();
    }
    public void Begin() {
        BufferedReader StudentFilebr = StudentFile_FO.getReader();
        StudentFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        ReportFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = StudentFile_DI.read(StudentFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            StudentDetails_EndOfStudentFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((StudentDetails == StudentDetails_EndOfStudentFile))) {
            // Add statement
            WorkTotals_StudentCount.doubleValue = WorkTotals_StudentCount.doubleValue + 1;
            // If-Else statement
            if((StudentDetails_Gender == StudentDetails_Gender_Male)) {
                // Add statement
                WorkTotals_MaleCount.doubleValue = WorkTotals_MaleCount.doubleValue + 1;
            } 
            else {
                // Add statement
                WorkTotals_FemaleCount.doubleValue = WorkTotals_FemaleCount.doubleValue + 1;
            } 
            // Read statement
            int i1 = StudentFile_DI.read(StudentFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                StudentDetails_EndOfStudentFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PrintReportLines();
        StudentFile_FO.close();
        ReportFile_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void PrintReportLines() {
        try {
            // Move statement
            StudentTotalLine_PrnStudentCount.doubleValue = WorkTotals_StudentCount.doubleValue;
            // Move statement
            MaleTotalLine_PrnMaleCount.doubleValue = WorkTotals_MaleCount.doubleValue;
            // Move statement
            FemaleTotalLine_PrnFemaleCount.doubleValue = WorkTotals_FemaleCount.doubleValue;
            // Write statement
            BufferedWriter StudentFilebw = StudentFile_FO.getWriter();
            PrintLine.write(StudentFilebw);
            // Write statement
            BufferedWriter StudentFilebw = StudentFile_FO.getWriter();
            PrintLine.write(StudentFilebw);
            // Write statement
            BufferedWriter StudentFilebw = StudentFile_FO.getWriter();
            PrintLine.write(StudentFilebw);
            // Write statement
            BufferedWriter StudentFilebw = StudentFile_FO.getWriter();
            PrintLine.write(StudentFilebw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
