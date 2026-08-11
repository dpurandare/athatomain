import java.io.*;

class MergeFiles extends Object{
    DspFileObject StudentFile_FO;
    DspFileObject InsertionsFile_FO;
    DspFileObject NewStudentFile_FO;
    DspFileObject WorkFile_FO;
    StudentFileDataItem StudentFile_DI;
    DspFieldData StudentRec;
    InsertionsFileDataItem InsertionsFile_DI;
    DspFieldData InsertionRec;
    NewStudentFileDataItem NewStudentFile_DI;
    DspFieldData NewStudentRec;

    MergeFiles(){
        StudentFile_FO = new DspFileObject("STUDENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        InsertionsFile_FO = new DspFileObject("TRANSINS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        NewStudentFile_FO = new DspFileObject("STUDENTS.NEW", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WorkFile_FO = new DspFileObject("WORK.TMP", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        StudentRec= new DspFieldData("StudentRec", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        InsertionRec= new DspFieldData("InsertionRec", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        NewStudentRec= new DspFieldData("NewStudentRec", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Merge statement
        Merger mrg0 = CobUtil.getMerger();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WorkRec_WStudentId));
        mrg0.addKeys(keys0);
        Vector <String> infiles0 = new Vector();
        infiles0.add(new String(InsertionsFile);
        infiles0.add(new String(StudentFile);
        mrg0.addInputFiles(infiles0);
        mrg0.sort();
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
