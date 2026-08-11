import java.io.*;
import fileio.*;

class DP196_93_Repeat_Exam extends Object{
    DspFileObject Student_Payment_File_FO;
    DspFileObject Print_File_FO;
    DspFileObject Student_Master_File_FO;
    Student_Payment_FileDataItem Student_Payment_File_DI;
    DspFieldData SP_Rec;
    DspFieldData SP_Rec_End_Of_SPF;
    DspFieldData SP_Rec_SP_Student_Number;
    DspFieldData SP_Rec_SP_Payment;
    Print_FileDataItem Print_File_DI;
    DspFieldData Print_Line;
    Student_Master_FileDataItem Student_Master_File_DI;
    DspFieldData SM_Rec;
    DspFieldData SM_Rec_End_Of_SMF;
    DspFieldData SM_Rec_SM_Student_Number;
    DspFieldData SM_Rec_SM_Student_Name;
    DspFieldData SM_Rec_FILLER;
    DspFieldData SM_Rec_SM_Fees_Owed;
    DspFieldData SM_Rec_SM_Amount_Paid;
    DspFieldData Heading1;
    DspFieldData Heading1_FILLER;
    DspFieldData Heading1_FILLER;
    DspFieldData Heading2;
    DspFieldData Heading2_FILLER;
    DspFieldData Heading2_FILLER;
    DspFieldData Heading3;
    DspFieldData Heading3_FILLER;
    DspFieldData Heading3_FILLER;
    DspFieldData Heading3_FILLER;
    DspFieldData Heading3_FILLER;
    DspFieldData Heading3_FILLER;
    DspFieldData Detail_Line;
    DspFieldData Detail_Line_Prn_Student_Name;
    DspFieldData Detail_Line_Prn_Student_Number;
    DspFieldData Detail_Line_Prn_Fees;
    DspFieldData Detail_Line_Prn_Amt_Paid;
    DspFieldData Detail_Line_Prn_Amt_Outstnd;
    DspFieldData Final_Total_Line;
    DspFieldData Final_Total_Line_FILLER;
    DspFieldData Final_Total_Line_FILLER;
    DspFieldData Final_Total_Line_Prn_Total_Outstnd;
    DspFieldData Miscellaneous_Items;
    DspFieldData Miscellaneous_Items_Total_Outstanding;
    DspFieldData Miscellaneous_Items_SM_File_Status;
    DspFieldData Miscellaneous_Items_Amount_Outstanding;

    DP196_93_Repeat_Exam(){
        Student_Payment_File_FO = new DspFileObject("STUDPAY.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Print_File_FO = new DspFileObject("FEES.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Student_Master_File_FO = new DspFileObject("STUDMAST.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SP_Rec= new DspFieldData("SP_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        SP_Rec_End_Of_SPF= new DspFieldData("SP_Rec_End_Of_SPF", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SP_Rec.addchild(SP_Rec_End_Of_SPF);
        SP_Rec_SP_Student_Number= new DspFieldData("SP_Rec_SP_Student_Number", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        SP_Rec.addchild(SP_Rec_SP_Student_Number);
        SP_Rec_SP_Payment= new DspFieldData("SP_Rec_SP_Payment", DspDataTypes.CB_FLOAT, 15, 2, "9");
        SP_Rec.addchild(SP_Rec_SP_Payment);
        Print_Line= new DspFieldData("Print_Line", DspDataTypes.CB_CHRPTR, 76, 0, "X(76)");
        SM_Rec= new DspFieldData("SM_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        SM_Rec_End_Of_SMF= new DspFieldData("SM_Rec_End_Of_SMF", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SM_Rec.addchild(SM_Rec_End_Of_SMF);
        SM_Rec_SM_Student_Number= new DspFieldData("SM_Rec_SM_Student_Number", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        SM_Rec.addchild(SM_Rec_SM_Student_Number);
        SM_Rec_SM_Student_Name= new DspFieldData("SM_Rec_SM_Student_Name", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        SM_Rec.addchild(SM_Rec_SM_Student_Name);
        SM_Rec_FILLER= new DspFieldData("SM_Rec_FILLER", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        SM_Rec.addchild(SM_Rec_FILLER);
        SM_Rec_SM_Fees_Owed= new DspFieldData("SM_Rec_SM_Fees_Owed", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        SM_Rec.addchild(SM_Rec_SM_Fees_Owed);
        SM_Rec_SM_Amount_Paid= new DspFieldData("SM_Rec_SM_Amount_Paid", DspDataTypes.CB_FLOAT, 15, 2, "9");
        SM_Rec.addchild(SM_Rec_SM_Amount_Paid);
        Heading1= new DspFieldData("Heading1", DspDataTypes.CB_NULL, 0, 0, " ");
        Heading1_FILLER= new DspFieldData("Heading1_FILLER", DspDataTypes.CB_CHRPTR, 24, 0, "X(24)");
        Heading1.addchild(Heading1_FILLER);
        Heading1_FILLER= new DspFieldData("Heading1_FILLER", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        Heading1.addchild(Heading1_FILLER);
        Heading2= new DspFieldData("Heading2", DspDataTypes.CB_NULL, 0, 0, " ");
        Heading2_FILLER= new DspFieldData("Heading2_FILLER", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        Heading2.addchild(Heading2_FILLER);
        Heading2_FILLER= new DspFieldData("Heading2_FILLER", DspDataTypes.CB_CHRPTR, 27, 0, "X(27)");
        Heading2.addchild(Heading2_FILLER);
        Heading3= new DspFieldData("Heading3", DspDataTypes.CB_NULL, 0, 0, " ");
        Heading3_FILLER= new DspFieldData("Heading3_FILLER", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        Heading3.addchild(Heading3_FILLER);
        Heading3_FILLER= new DspFieldData("Heading3_FILLER", DspDataTypes.CB_CHRPTR, 14, 0, "X(14)");
        Heading3.addchild(Heading3_FILLER);
        Heading3_FILLER= new DspFieldData("Heading3_FILLER", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        Heading3.addchild(Heading3_FILLER);
        Heading3_FILLER= new DspFieldData("Heading3_FILLER", DspDataTypes.CB_CHRPTR, 12, 0, "X(12)");
        Heading3.addchild(Heading3_FILLER);
        Heading3_FILLER= new DspFieldData("Heading3_FILLER", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        Heading3.addchild(Heading3_FILLER);
        Detail_Line= new DspFieldData("Detail_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Detail_Line_Prn_Student_Name= new DspFieldData("Detail_Line_Prn_Student_Name", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        Detail_Line.addchild(Detail_Line_Prn_Student_Name);
        Detail_Line_Prn_Student_Number= new DspFieldData("Detail_Line_Prn_Student_Number", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        Detail_Line.addchild(Detail_Line_Prn_Student_Number);
        Detail_Line_Prn_Fees= new DspFieldData("Detail_Line_Prn_Fees", DspDataTypes.CB_FLOAT, 25, 0, "B");
        Detail_Line.addchild(Detail_Line_Prn_Fees);
        Detail_Line_Prn_Amt_Paid= new DspFieldData("Detail_Line_Prn_Amt_Paid", DspDataTypes.CB_FLOAT, 35, 0, "B");
        Detail_Line.addchild(Detail_Line_Prn_Amt_Paid);
        Detail_Line_Prn_Amt_Outstnd= new DspFieldData("Detail_Line_Prn_Amt_Outstnd", DspDataTypes.CB_FLOAT, 35, 0, "B");
        Detail_Line.addchild(Detail_Line_Prn_Amt_Outstnd);
        Final_Total_Line= new DspFieldData("Final_Total_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Final_Total_Line_FILLER= new DspFieldData("Final_Total_Line_FILLER", DspDataTypes.CB_CHRPTR, 41, 0, "X(41)");
        Final_Total_Line.addchild(Final_Total_Line_FILLER);
        Final_Total_Line_FILLER= new DspFieldData("Final_Total_Line_FILLER", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Final_Total_Line.addchild(Final_Total_Line_FILLER);
        Final_Total_Line_Prn_Total_Outstnd= new DspFieldData("Final_Total_Line_Prn_Total_Outstnd", DspDataTypes.CB_FLOAT, 40, 0, "$");
        Final_Total_Line.addchild(Final_Total_Line_Prn_Total_Outstnd);
        Miscellaneous_Items= new DspFieldData("Miscellaneous_Items", DspDataTypes.CB_NULL, 0, 0, " ");
        Miscellaneous_Items_Total_Outstanding= new DspFieldData("Miscellaneous_Items_Total_Outstanding", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Miscellaneous_Items.addchild(Miscellaneous_Items_Total_Outstanding);
        Miscellaneous_Items_SM_File_Status= new DspFieldData("Miscellaneous_Items_SM_File_Status", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        Miscellaneous_Items.addchild(Miscellaneous_Items_SM_File_Status);
        Miscellaneous_Items_Amount_Outstanding= new DspFieldData("Miscellaneous_Items_Amount_Outstanding", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Miscellaneous_Items.addchild(Miscellaneous_Items_Amount_Outstanding);
    }

    void perform() {
    }
    public void Update_And_Report() {
        try {
            BufferedReader Student_Master_Filebr = Student_Master_File_FO.getReader();
            BufferedReader Student_Payment_Filebr = Student_Payment_File_FO.getReader();
            Student_Master_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
            Student_Payment_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            Print_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Read statement
            int i0 = Student_Payment_File_DI.read(Student_Payment_Filebr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SP_Rec_End_Of_SPF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((SP_Rec == SP_Rec_End_Of_SPF))) {
                // from para to para. : (XXX: 301-YTI)
                Update_Master_File();
            }
            // Move statement
            Print_Line.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
            Print_Line.write(Student_Payment_Filebw);
            // Write statement
            BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
            Print_Line.write(Student_Payment_Filebw);
            // Write statement
            BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
            Print_Line.write(Student_Payment_Filebw);
            // Write statement
            BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
            Print_Line.write(Student_Payment_Filebw);
            // Move statement
            Print_Line.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
            Print_Line.write(Student_Payment_Filebw);
            // Move statement
            SM_Rec_SM_Student_Name.valueStr = DspConstants.LOWVALUES;
            // Start statement
            StartOptions startopts0 = new StartOptions();
            startopts0.type = 1;
            startopts0.op = 1;
            startopts0.keyValue = SM_Rec_SM_Student_Name.valueStr;
            startopts0.withsize = 1;
            startopts0.withValue = NULL;
            startopts0.isreverse = 0;
            Student_Master_File_FO.setStartOptions(startopts0);
            // Read statement
            int i1 = Student_Master_File_DI.read(Student_Master_Filebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SM_Rec_End_Of_SMF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((SM_Rec == SM_Rec_End_Of_SMF))) {
                // from para to para. : (XXX: 301-YTI)
                Print_Outstanding_Fees_Rpt();
            }
            // Move statement
            Final_Total_Line_Prn_Total_Outstnd.doubleValue = Miscellaneous_Items_Total_Outstanding.doubleValue;
            // Write statement
            BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
            Print_Line.write(Student_Payment_Filebw);
            Student_Master_File_FO.close();
            Print_File_FO.close();
            Student_Payment_File_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void Update_Master_File() {
        BufferedReader Student_Payment_Filebr = Student_Payment_File_FO.getReader();
        // Move statement
        SM_Rec_SM_Student_Number.doubleValue = SP_Rec_SP_Student_Number.doubleValue;
        // Read statement
        Student_Master_File_DI.readRandom((DspDataItem)Student_Master_File_DI, "Student_Master_File", "SM_Rec_SM_Student_Number", 0, 0);
        // Add statement
        SM_Rec_SM_Amount_Paid.doubleValue = SM_Rec_SM_Amount_Paid.doubleValue + SP_Rec_SP_Payment.doubleValue;
        // Rewrite statement
        CobUtil.rewrite(Student_Payment_File_FO, SM_Rec, null);
        // Read statement
        int i3 = Student_Payment_File_DI.read(Student_Payment_Filebr);
        if(i3 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            SP_Rec_End_Of_SPF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
    public void Print_Outstanding_Fees_Rpt() {
        try {
            BufferedReader Student_Master_Filebr = Student_Master_File_FO.getReader();
            // If-Else statement
            if(SM_Rec_SM_Amount_Paid.doubleValue < SM_Rec_SM_Fees_Owed.doubleValue) {
                // Subtract statement
                Miscellaneous_Items_Amount_Outstanding.doubleValue = SM_Rec_SM_Fees_Owed.doubleValue - SM_Rec_SM_Amount_Paid.doubleValue;
                // Add statement
                Miscellaneous_Items_Total_Outstanding.doubleValue = Miscellaneous_Items_Total_Outstanding.doubleValue + Miscellaneous_Items_Amount_Outstanding.doubleValue;
                // Move statement
                Detail_Line_Prn_Student_Name.valueStr = SM_Rec_SM_Student_Name.valueStr;
                // Move statement
                Detail_Line_Prn_Student_Number.valueStr = SM_Rec_SM_Student_Number.doubleValue;
                // Move statement
                Detail_Line_Prn_Fees.doubleValue = SM_Rec_SM_Fees_Owed.doubleValue;
                // Move statement
                Detail_Line_Prn_Amt_Paid.doubleValue = SM_Rec_SM_Amount_Paid.doubleValue;
                // Move statement
                Detail_Line_Prn_Amt_Outstnd.doubleValue = Miscellaneous_Items_Amount_Outstanding.doubleValue;
                // Write statement
                BufferedWriter Student_Payment_Filebw = Student_Payment_File_FO.getWriter();
                Print_Line.write(Student_Payment_Filebw);
            } 
            // Read statement
            int i4 = Student_Master_File_DI.read(Student_Master_Filebr);
            if(i4 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SM_Rec_End_Of_SMF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
