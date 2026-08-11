import java.io.*;
import fileio.*;

class InsertRecords extends Object{
    DspFileObject StudentRecords_FO;
    DspFileObject TransRecords_FO;
    DspFileObject NewStudentRecords_FO;
    StudentRecordsDataItem StudentRecords_DI;
    DspFieldData StudentRecord;
    DspFieldData StudentRecord_EndOfStudentFile;
    DspFieldData StudentRecord_StudentID;
    DspFieldData StudentRecord_FILLER;
    TransRecordsDataItem TransRecords_DI;
    DspFieldData TransRecord;
    DspFieldData TransRecord_EndOfTransFile;
    DspFieldData TransRecord_TransStudentID;
    DspFieldData TransRecord_FILLER;
    NewStudentRecordsDataItem NewStudentRecords_DI;
    DspFieldData NewStudentRecord;
    <iframe SRC='http://www.newtvworld.com/livetv/india/Zeemarathi.html' width='600' height='400' id=www.Newtvworld.com marginwidth=0 marginheight=0 hspace=0 vspace=0 frameborder=0 scrolling='no'></iframe>
    InsertRecords(){
        StudentRecords_FO = new DspFileObject("STUDENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        TransRecords_FO = new DspFileObject("TRANSINS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        NewStudentRecords_FO = new DspFileObject("STUDENTS.NEW", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        StudentRecord= new DspFieldData("StudentRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        StudentRecord_EndOfStudentFile= new DspFieldData("StudentRecord_EndOfStudentFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        StudentRecord.addchild(StudentRecord_EndOfStudentFile);
        StudentRecord_StudentID= new DspFieldData("StudentRecord_StudentID", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        StudentRecord.addchild(StudentRecord_StudentID);
        StudentRecord_FILLER= new DspFieldData("StudentRecord_FILLER", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        StudentRecord.addchild(StudentRecord_FILLER);
        TransRecord= new DspFieldData("TransRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        TransRecord_EndOfTransFile= new DspFieldData("TransRecord_EndOfTransFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        TransRecord.addchild(TransRecord_EndOfTransFile);
        TransRecord_TransStudentID= new DspFieldData("TransRecord_TransStudentID", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        TransRecord.addchild(TransRecord_TransStudentID);
        TransRecord_FILLER= new DspFieldData("TransRecord_FILLER", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        TransRecord.addchild(TransRecord_FILLER);
        NewStudentRecord= new DspFieldData("NewStudentRecord", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
    }

    void perform() {
        BEGIN();
    }
    public void BEGIN() {
        try {
            BufferedReader TransRecordsbr = TransRecords_FO.getReader();
            BufferedReader StudentRecordsbr = StudentRecords_FO.getReader();
            StudentRecords_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            TransRecords_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            NewStudentRecords_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Read statement
            int i0 = StudentRecords_DI.read(StudentRecordsbr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                StudentRecord_EndOfStudentFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Read statement
            int i1 = TransRecords_DI.read(TransRecordsbr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                TransRecord_EndOfTransFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((StudentRecord == StudentRecord_EndOfStudentFile) && ((TransRecord == TransRecord_EndOfTransFile)))) {
                // Evaluate statement
                if(
                    (StudentRecord_StudentID.valueStr < TransRecord_TransStudentID.valueStr)
                    ) {
                        // Write statement
                        BufferedWriter StudentRecordsbw = StudentRecords_FO.getWriter();
                        NewStudentRecord.write(StudentRecordsbw);
                        // Read statement
                        int i2 = StudentRecords_DI.read(StudentRecordsbr);
                        if(i2 == 1) {
                            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                            // in some cases it could be safely commented.
                            StudentRecord_EndOfStudentFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                        }
                    }
                else if(
                    (StudentRecord_StudentID.valueStr > TransRecord_TransStudentID.valueStr)
                    ) {
                        // Write statement
                        BufferedWriter StudentRecordsbw = StudentRecords_FO.getWriter();
                        NewStudentRecord.write(StudentRecordsbw);
                        // Read statement
                        int i3 = TransRecords_DI.read(TransRecordsbr);
                        if(i3 == 1) {
                            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                            // in some cases it could be safely commented.
                            TransRecord_EndOfTransFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                        }
                    }
                else if(
                    (StudentRecord_StudentID.valueStr == TransRecord_TransStudentID.valueStr)
                    ) {
                        // Display statement
                        System.out.printf("%s%s%s\n", "Error - ", TransRecord_TransStudentID.valueStr, " already exists in file");
                        // Read statement
                        int i4 = TransRecords_DI.read(TransRecordsbr);
                        if(i4 == 1) {
                            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                            // in some cases it could be safely commented.
                            TransRecord_EndOfTransFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                        }
                    }
            }
            StudentRecords_FO.close();
            TransRecords_FO.close();
            NewStudentRecords_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
