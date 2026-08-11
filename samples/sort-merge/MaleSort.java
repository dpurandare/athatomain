import java.io.*;

class MaleSort extends Object{
    DspFileObject StudentFile_FO;
    DspFileObject MaleStudentFile_FO;
    DspFileObject WorkFile_FO;
    StudentFileDataItem StudentFile_DI;
    DspFieldData StudentRec;
    DspFieldData StudentRec_EndOfFile;
    MaleStudentFileDataItem MaleStudentFile_DI;
    DspFieldData MaleStudentRec;

    MaleSort(){
        StudentFile_FO = new DspFileObject("STUDENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        MaleStudentFile_FO = new DspFileObject("MALESTUDS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WorkFile_FO = new DspFileObject("WORK.TMP", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        StudentRec= new DspFieldData("StudentRec", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        StudentRec_EndOfFile= new DspFieldData("StudentRec_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        StudentRec.addchild(StudentRec_EndOfFile);
        MaleStudentRec= new DspFieldData("MaleStudentRec", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
    }

    void perform() {
        Begin();
        GetMaleStudents();
    }
    public void Begin() {
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WorkRec_WStudentName));
        srt0.addKeys(keys0);
        Vector <String> outfiles0 = new Vector();
        outfiles0.add(new String(MaleStudentFile);
        srt0.addOutputFiles(outfiles0);
        GetMaleStudents();
        srt0.sort();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void GetMaleStudents() {
        BufferedReader StudentFilebr = StudentFile_FO.getReader();
        StudentFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = StudentFile_DI.read(StudentFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            StudentRec_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((StudentRec == StudentRec_EndOfFile))) {
            // Move statement
            WorkRec.valueStr = StudentRec.valueStr;
            // If-Else statement
            if((WorkRec_WGender == WorkRec_WGender_MaleStudent)) {
                // Release statement : (XXX: 822 : CHECK)
                CobUtil.addSortRecord(WorkRec, null);
            } 
            // Read statement
            int i1 = StudentFile_DI.read(StudentFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                StudentRec_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        StudentFile_FO.close();
    }
}
