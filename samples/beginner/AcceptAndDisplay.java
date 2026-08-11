import fileio.*;
import java.io.*;

class AcceptAndDisplay extends Object{
    DspFieldData StudentDetails;
    DspFieldData StudentDetails_StudentId;
    DspFieldData StudentDetails_StudentName;
    DspFieldData StudentDetails_StudentName_Surname;
    DspFieldData StudentDetails_StudentName_Initials;
    DspFieldData StudentDetails_CourseCode;
    DspFieldData StudentDetails_Gender;
    DspFieldData CurrentDate;
    DspFieldData CurrentDate_CurrentYear;
    DspFieldData CurrentDate_CurrentMonth;
    DspFieldData CurrentDate_CurrentDay;
    DspFieldData DayOfYear;
    DspFieldData DayOfYear_FILLER;
    DspFieldData DayOfYear_YearDay;
    DspFieldData CurrentTime;
    DspFieldData CurrentTime_CurrentHour;
    DspFieldData CurrentTime_CurrentMinute;
    DspFieldData CurrentTime_FILLER;

    AcceptAndDisplay(){
        StudentDetails= new DspFieldData("StudentDetails", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentDetails_StudentId= new DspFieldData("StudentDetails_StudentId", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        StudentDetails.addchild(StudentDetails_StudentId);
        StudentDetails_StudentName= new DspFieldData("StudentDetails_StudentName", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentDetails.addchild(StudentDetails_StudentName);
        StudentDetails_StudentName_Surname= new DspFieldData("StudentDetails_StudentName_Surname", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        StudentDetails_StudentName.addchild(StudentDetails_StudentName_Surname);
        StudentDetails_StudentName_Initials= new DspFieldData("StudentDetails_StudentName_Initials", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        StudentDetails_StudentName.addchild(StudentDetails_StudentName_Initials);
        StudentDetails_CourseCode= new DspFieldData("StudentDetails_CourseCode", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        StudentDetails.addchild(StudentDetails_CourseCode);
        StudentDetails_Gender= new DspFieldData("StudentDetails_Gender", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        StudentDetails.addchild(StudentDetails_Gender);
        CurrentDate= new DspFieldData("CurrentDate", DspDataTypes.CB_NULL, 0, 0, " ");
        CurrentDate_CurrentYear= new DspFieldData("CurrentDate_CurrentYear", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        CurrentDate.addchild(CurrentDate_CurrentYear);
        CurrentDate_CurrentMonth= new DspFieldData("CurrentDate_CurrentMonth", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CurrentDate.addchild(CurrentDate_CurrentMonth);
        CurrentDate_CurrentDay= new DspFieldData("CurrentDate_CurrentDay", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CurrentDate.addchild(CurrentDate_CurrentDay);
        DayOfYear= new DspFieldData("DayOfYear", DspDataTypes.CB_NULL, 0, 0, " ");
        DayOfYear_FILLER= new DspFieldData("DayOfYear_FILLER", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        DayOfYear.addchild(DayOfYear_FILLER);
        DayOfYear_YearDay= new DspFieldData("DayOfYear_YearDay", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        DayOfYear.addchild(DayOfYear_YearDay);
        CurrentTime= new DspFieldData("CurrentTime", DspDataTypes.CB_NULL, 0, 0, " ");
        CurrentTime_CurrentHour= new DspFieldData("CurrentTime_CurrentHour", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CurrentTime.addchild(CurrentTime_CurrentHour);
        CurrentTime_CurrentMinute= new DspFieldData("CurrentTime_CurrentMinute", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CurrentTime.addchild(CurrentTime_CurrentMinute);
        CurrentTime_FILLER= new DspFieldData("CurrentTime_FILLER", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        CurrentTime.addchild(CurrentTime_FILLER);
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "Enter student details using template below");
            // Display statement
            System.out.printf("%s\n", "Enter - ID,Surname,Initials,CourseCode,Gender");
            // Display statement
            System.out.printf("%s\n", "SSSSSSSNNNNNNNNIICCCCG");
            // Accept statement
            consoleIn.read(cbuf, 0,StudentDetails.length);
            StudentDetails.setVal(new String(cbuf, 0, StudentDetails.length));
            consoleIn.readLine();
            // Accept statement
            ImplicitFunctions.get(ImplicitFunctions.CB_ID_DATE_YYYYMMDD, CurrentDate);
            // Accept statement
            ImplicitFunctions.get(ImplicitFunctions.CB_ID_DAY_YYYYDDD, DayOfYear);
            // Accept statement
            ImplicitFunctions.get(ImplicitFunctions.CB_ID_TIME, CurrentTime);
            // Display statement
            System.out.printf("%s%s%s%s\n", "Name is ", StudentDetails_StudentName_Initials.valueStr, DspConstants.SPACES, StudentDetails_StudentName_Surname.valueStr);
            // Display statement
            System.out.printf("%s%s%s%s%s%s\n", "Date is ", CurrentDate_CurrentDay.doubleValue, DspConstants.SPACES, CurrentDate_CurrentMonth.doubleValue, DspConstants.SPACES, CurrentDate_CurrentYear.doubleValue);
            // Display statement
            System.out.printf("%s%s%s\n", "Today is day ", DayOfYear_YearDay.doubleValue, " of the year");
            // Display statement
            System.out.printf("%s%s%s%s\n", "The time is ", CurrentTime_CurrentHour.doubleValue, ":", CurrentTime_CurrentMinute.doubleValue);
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
