import java.io.*;

class InputSort extends Object{
    DspFileObject StudentFile_FO;
    DspFileObject WorkFile_FO;
    StudentFileDataItem StudentFile_DI;
    DspFieldData StudentDetails;

    InputSort(){
        StudentFile_FO = new DspFileObject("SORTSTUD.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WorkFile_FO = new DspFileObject("WORK.TMP", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        StudentDetails= new DspFieldData("StudentDetails", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
    }

    void perform() {
        Begin();
        GetStudentDetails();
    }
    public void Begin() {
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WorkRec_WStudentId));
        srt0.addKeys(keys0);
        Vector <String> outfiles0 = new Vector();
        outfiles0.add(new String(StudentFile);
        srt0.addOutputFiles(outfiles0);
        GetStudentDetails();
        srt0.sort();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void GetStudentDetails() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "Enter student details using template below.");
            // Display statement
            System.out.printf("%s\n", "Enter no data to end.");
            // Display statement
            System.out.printf("%s\n", "Enter - StudId, Surname, Initials, YOB, MOB, DOB, Course, Gender");
            // Display statement
            System.out.printf("%s\n", "NNNNNNNSSSSSSSSIIYYYYMMDDCCCCG");
            // Accept statement
            consoleIn.read(cbuf, 0,WorkRec.length);
            WorkRec.setVal(new String(cbuf, 0, WorkRec.length));
            consoleIn.readLine();
            // Perform statement
            while ( !(WorkRec.valueStr == DspConstants.SPACES)) {
                // Release statement : (XXX: 822 : CHECK)
                CobUtil.addSortRecord(WorkRec, null);
                // Accept statement
                consoleIn.read(cbuf, 0,WorkRec.length);
                WorkRec.setVal(new String(cbuf, 0, WorkRec.length));
                consoleIn.readLine();
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
