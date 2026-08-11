import java.io.*;
import fileio.*;

class BookshopRpt91 extends Object{
    DspFileObject Purchase_Req_File_FO;
    DspFileObject Book_File_FO;
    DspFileObject Publisher_File_FO;
    DspFileObject REPORT_FILE_FO;
    Purchase_Req_FileDataItem Purchase_Req_File_DI;
    DspFieldData Pr_Rec;
    DspFieldData Pr_Rec_Pr_Number;
    DspFieldData Pr_Rec_Pr_Lecturer_Name;
    DspFieldData Pr_Rec_Pr_Book_Num;
    DspFieldData Pr_Rec_Pr_Module_Code;
    DspFieldData Pr_Rec_Pr_Copies_Required;
    DspFieldData Pr_Rec_Pr_Semester;
    Book_FileDataItem Book_File_DI;
    DspFieldData Book_Rec;
    DspFieldData Book_Rec_Bf_Book_Num;
    DspFieldData Book_Rec_Bf_Publisher_Num;
    DspFieldData Book_Rec_Bf_Book_Title;
    Publisher_FileDataItem Publisher_File_DI;
    DspFieldData Publisher_Rec;
    DspFieldData Publisher_Rec_Pf_Publisher_Num;
    DspFieldData Publisher_Rec_Pf_Publisher_Name;
    DspFieldData Publisher_Rec_Pf_Publisher_Address;
    REPORT_FILEDataItem REPORT_FILE_DI;
    DspFieldData File_Stati;
    DspFieldData File_Stati_Pr_Status;
    DspFieldData File_Stati_Pr_Status_Pr_Rec_Not_Found;
    DspFieldData File_Stati_Bf_Status;
    DspFieldData File_Stati_Bf_Status_Bf_Rec_Not_Found;
    DspFieldData File_Stati_Pf_Status;
    DspFieldData Current_Semester;
    DspFieldData Eof_Names;
    DspFieldData Eof_Names_FILLER;
    DspFieldData Eof_Names_FILLER_End_Of_Pr_File;
    DspFieldData Eof_Names_FILLER_Not_End_Of_Pr_File;
    DspFieldData Eof_Names_FILLER;
    DspFieldData Eof_Names_FILLER_End_Of_Books;
    DspFieldData Eof_Names_FILLER_Not_ENd_Of_Books;
    DspFieldData Eof_Names_FILLER;
    DspFieldData Eof_Names_FILLER_End_Of_Publishers;

    BookshopRpt91(){
        Purchase_Req_File_FO = new DspFileObject("PRFILE.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Book_File_FO = new DspFileObject("BOOKFILE.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Publisher_File_FO = new DspFileObject("PUBFILE.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        REPORT_FILE_FO = new DspFileObject("BOOKSHOP.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Pr_Rec= new DspFieldData("Pr_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        Pr_Rec_Pr_Number= new DspFieldData("Pr_Rec_Pr_Number", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Pr_Rec.addchild(Pr_Rec_Pr_Number);
        Pr_Rec_Pr_Lecturer_Name= new DspFieldData("Pr_Rec_Pr_Lecturer_Name", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Pr_Rec.addchild(Pr_Rec_Pr_Lecturer_Name);
        Pr_Rec_Pr_Book_Num= new DspFieldData("Pr_Rec_Pr_Book_Num", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Pr_Rec.addchild(Pr_Rec_Pr_Book_Num);
        Pr_Rec_Pr_Module_Code= new DspFieldData("Pr_Rec_Pr_Module_Code", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        Pr_Rec.addchild(Pr_Rec_Pr_Module_Code);
        Pr_Rec_Pr_Copies_Required= new DspFieldData("Pr_Rec_Pr_Copies_Required", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        Pr_Rec.addchild(Pr_Rec_Pr_Copies_Required);
        Pr_Rec_Pr_Semester= new DspFieldData("Pr_Rec_Pr_Semester", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Pr_Rec.addchild(Pr_Rec_Pr_Semester);
        Book_Rec= new DspFieldData("Book_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        Book_Rec_Bf_Book_Num= new DspFieldData("Book_Rec_Bf_Book_Num", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Book_Rec.addchild(Book_Rec_Bf_Book_Num);
        Book_Rec_Bf_Publisher_Num= new DspFieldData("Book_Rec_Bf_Publisher_Num", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Book_Rec.addchild(Book_Rec_Bf_Publisher_Num);
        Book_Rec_Bf_Book_Title= new DspFieldData("Book_Rec_Bf_Book_Title", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        Book_Rec.addchild(Book_Rec_Bf_Book_Title);
        Publisher_Rec= new DspFieldData("Publisher_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        Publisher_Rec_Pf_Publisher_Num= new DspFieldData("Publisher_Rec_Pf_Publisher_Num", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Publisher_Rec.addchild(Publisher_Rec_Pf_Publisher_Num);
        Publisher_Rec_Pf_Publisher_Name= new DspFieldData("Publisher_Rec_Pf_Publisher_Name", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Publisher_Rec.addchild(Publisher_Rec_Pf_Publisher_Name);
        Publisher_Rec_Pf_Publisher_Address= new DspFieldData("Publisher_Rec_Pf_Publisher_Address", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        Publisher_Rec.addchild(Publisher_Rec_Pf_Publisher_Address);
        File_Stati= new DspFieldData("File_Stati", DspDataTypes.CB_NULL, 0, 0, " ");
        File_Stati_Pr_Status= new DspFieldData("File_Stati_Pr_Status", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        File_Stati.addchild(File_Stati_Pr_Status);
        File_Stati_Pr_Status_Pr_Rec_Not_Found= new DspFieldData("File_Stati_Pr_Status_Pr_Rec_Not_Found", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        File_Stati_Pr_Status.addchild(File_Stati_Pr_Status_Pr_Rec_Not_Found);
        File_Stati_Bf_Status= new DspFieldData("File_Stati_Bf_Status", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        File_Stati.addchild(File_Stati_Bf_Status);
        File_Stati_Bf_Status_Bf_Rec_Not_Found= new DspFieldData("File_Stati_Bf_Status_Bf_Rec_Not_Found", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        File_Stati_Bf_Status.addchild(File_Stati_Bf_Status_Bf_Rec_Not_Found);
        File_Stati_Pf_Status= new DspFieldData("File_Stati_Pf_Status", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        File_Stati.addchild(File_Stati_Pf_Status);
        Current_Semester= new DspFieldData("Current_Semester", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Eof_Names= new DspFieldData("Eof_Names", DspDataTypes.CB_NULL, 0, 0, " ");
        Eof_Names_FILLER= new DspFieldData("Eof_Names_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Eof_Names.addchild(Eof_Names_FILLER);
        Eof_Names_FILLER_End_Of_Pr_File= new DspFieldData("Eof_Names_FILLER_End_Of_Pr_File", DspDataTypes.CB_INT, 0, 0, " ");
        Eof_Names_FILLER.addchild(Eof_Names_FILLER_End_Of_Pr_File);
        Eof_Names_FILLER_Not_End_Of_Pr_File= new DspFieldData("Eof_Names_FILLER_Not_End_Of_Pr_File", DspDataTypes.CB_INT, 0, 0, " ");
        Eof_Names_FILLER.addchild(Eof_Names_FILLER_Not_End_Of_Pr_File);
        Eof_Names_FILLER= new DspFieldData("Eof_Names_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Eof_Names.addchild(Eof_Names_FILLER);
        Eof_Names_FILLER_End_Of_Books= new DspFieldData("Eof_Names_FILLER_End_Of_Books", DspDataTypes.CB_INT, 0, 0, " ");
        Eof_Names_FILLER.addchild(Eof_Names_FILLER_End_Of_Books);
        Eof_Names_FILLER_Not_ENd_Of_Books= new DspFieldData("Eof_Names_FILLER_Not_ENd_Of_Books", DspDataTypes.CB_INT, 0, 0, " ");
        Eof_Names_FILLER.addchild(Eof_Names_FILLER_Not_ENd_Of_Books);
        Eof_Names_FILLER= new DspFieldData("Eof_Names_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        Eof_Names.addchild(Eof_Names_FILLER);
        Eof_Names_FILLER_End_Of_Publishers= new DspFieldData("Eof_Names_FILLER_End_Of_Publishers", DspDataTypes.CB_INT, 0, 0, " ");
        Eof_Names_FILLER.addchild(Eof_Names_FILLER_End_Of_Publishers);
    }

    void perform() {
        BEGIN();
        Print_Requirements_Report();
        Process_Publisher();
    }
    public void BEGIN() {
        try {
            BufferedReader Publisher_Filebr = Publisher_File_FO.getReader();
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "Enter the semester number.");
            // Display statement
            System.out.printf("%s", "First or second -> ");
            // Accept statement
            consoleIn.read(cbuf, 0,Current_Semester.length);
            Current_Semester.setVal(new String(cbuf, 0, Current_Semester.length));
            consoleIn.readLine();
            Purchase_Req_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            Book_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            Publisher_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            Report_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Initiate statement: (XXX: 921-NTI)
            // Move statement
            Publisher_Rec_Pf_Publisher_Name.valueStr = DspConstants.LOWVALUES;
            // Start statement
            StartOptions startopts0 = new StartOptions();
            startopts0.type = 1;
            startopts0.op = 1;
            startopts0.keyValue = Publisher_Rec_Pf_Publisher_Name.valueStr;
            startopts0.withsize = 1;
            startopts0.withValue = NULL;
            startopts0.isreverse = 0;
            Publisher_File_FO.setStartOptions(startopts0);
            // Read statement
            int i0 = Publisher_File_DI.read(Publisher_Filebr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                Eof_Names_FILLER_End_Of_Publishers.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((Eof_Names_FILLER == Eof_Names_FILLER_End_Of_Publishers))) {
                // from para to para. : (XXX: 301-YTI)
                Print_Requirements_Report();
            }
            // Terminate statement: (XXX: 922-NTI)
            Purchase_Req_File_FO.close();
            Book_File_FO.close();
            Publisher_File_FO.close();
            Report_File_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void Print_Requirements_Report() {
        BufferedReader Publisher_Filebr = Publisher_File_FO.getReader();
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        Eof_Names_FILLER_Not_ENd_Of_Books.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        // Move statement
        Book_Rec_Bf_Publisher_Num.doubleValue = Publisher_Rec_Pf_Publisher_Num.doubleValue;
        // Read statement
        Book_File_DI.readRandom((DspDataItem)Book_File_DI, "Book_File", "Book_Rec_Bf_Publisher_Num", 0, 0);
        // Display statement
        System.out.printf("%s%s\n", "bfstatus = ", File_Stati_Bf_Status.valueStr);
        // Perform statement
        while ( !(Publisher_Rec_Pf_Publisher_Num.doubleValue != Book_Rec_Bf_Publisher_Num.doubleValue || ((Eof_Names_FILLER == Eof_Names_FILLER_End_Of_Books)))) {
            // from para to para. : (XXX: 301-YTI)
            Process_Publisher();
        }
        // Read statement
        int i2 = Publisher_File_DI.read(Publisher_Filebr);
        if(i2 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            Eof_Names_FILLER_End_Of_Publishers.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Display statement
        System.out.printf("%s%s\n", "Pub Rec", Publisher_Rec.valueStr);
    }
    public void Process_Publisher() {
        BufferedReader Book_Filebr = Book_File_FO.getReader();
            BufferedReader Purchase_Req_Filebr = Purchase_Req_File_FO.getReader();
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        Eof_Names_FILLER_Not_End_Of_Pr_File.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        // Move statement
        Pr_Rec_Pr_Book_Num.doubleValue = Book_Rec_Bf_Book_Num.doubleValue;
        // Read statement
        Purchase_Req_File_DI.readRandom((DspDataItem)Purchase_Req_File_DI, "Purchase_Req_File", "Pr_Rec_Pr_Book_Num", 0, 0);
        // Display statement
        System.out.printf("%s%s\n", "PrStatus = ", File_Stati_Pr_Status.valueStr);
        // Perform statement
        while ( !(Book_Rec_Bf_Book_Num.doubleValue != Pr_Rec_Pr_Book_Num.doubleValue || ((Eof_Names_FILLER == Eof_Names_FILLER_End_Of_Pr_File)))) {
            // If-Else statement
            if(Current_Semester.doubleValue == Pr_Rec_Pr_Semester.doubleValue) {
                // Generate statement: (XXX: 923-NTI)
            } 
            // Read statement
            int i4 = Purchase_Req_File_DI.read(Purchase_Req_Filebr);
            if(i4 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                Eof_Names_FILLER_End_Of_Pr_File.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        // Read statement
        int i5 = Book_File_DI.read(Book_Filebr);
        if(i5 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            Eof_Names_FILLER_End_Of_Books.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Display statement
        System.out.printf("%s%s\n", "book rec ", Book_Rec.valueStr);
    }
}
