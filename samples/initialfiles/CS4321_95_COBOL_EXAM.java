import java.io.*;
import fileio.*;

class CS4321_95_COBOL_EXAM extends Object{
    DspFileObject Sales_File_FO;
    DspFileObject Work_File_FO;
    DspFileObject Summary_Report_FO;
    DspFileObject Sorted_File_FO;
    Sales_FileDataItem Sales_File_DI;
    DspFieldData Sales_Rec;
    DspFieldData Sales_Rec_End_Of_Sales_File;
    DspFieldData Sales_Rec_SF_Cust_Id;
    DspFieldData Sales_Rec_SF_Cust_Name;
    DspFieldData Sales_Rec_SF_Oil_Id;
    DspFieldData Sales_Rec_SF_Oil_Id_FILLER;
    DspFieldData Sales_Rec_SF_Oil_Id_FILLER_Essential_Oil;
    DspFieldData Sales_Rec_SF_Oil_Id_SF_Oil_Name;
    DspFieldData Sales_Rec_SF_Unit_Size;
    DspFieldData Sales_Rec_SF_Units_Sold;
    Summary_ReportDataItem Summary_Report_DI;
    DspFieldData Print_Line;
    Sorted_FileDataItem Sorted_File_DI;
    DspFieldData Sorted_Rec;
    DspFieldData Oils_Table;
    DspFieldData Oils_Table_Oil_Cost_Values;
    DspFieldData Oils_Table_Oil_Cost_Values_FILLER;
    DspFieldData Oils_Table_Oil_Cost_Values_FILLER;
    DspFieldData Oils_Table_Oil_Cost_Values_FILLER;
    DspFieldData Oils_Table_FILLER;
    DspFieldData Oils_Table_FILLER_OIL_COST;
    DspFieldData Report_Heading_Line;
    DspFieldData Report_Heading_Underline;
    DspFieldData Report_Heading_Underline_FILLER;
    DspFieldData Report_Heading_Underline_FILLER;
    DspFieldData Topic_Heading_Line;
    DspFieldData Topic_Heading_Line_FILLER;
    DspFieldData Topic_Heading_Line_FILLER;
    DspFieldData Topic_Heading_Line_FILLER;
    DspFieldData Topic_Heading_Line_FILLER;
    DspFieldData Topic_Heading_Line_FILLER;
    DspFieldData Topic_Heading_Line_FILLER;
    DspFieldData Cust_Sales_Line;
    DspFieldData Cust_Sales_Line_Prn_Cust_Name;
    DspFieldData Cust_Sales_Line_Prn_Cust_Id;
    DspFieldData Cust_Sales_Line_Prn_Cust_Sales;
    DspFieldData Cust_Sales_Line_Prn_Qty_Sold;
    DspFieldData Cust_Sales_Line_Prn_Sales_Value;
    DspFieldData Total_Sales_Line;
    DspFieldData Total_Sales_Line_FILLER;
    DspFieldData Total_Sales_Line_FILLER;
    DspFieldData Total_Sales_Line_Prn_Total_Sales;
    DspFieldData Total_Qty_Sold_Line;
    DspFieldData Total_Qty_Sold_Line_FILLER;
    DspFieldData Total_Qty_Sold_Line_FILLER;
    DspFieldData Total_Qty_Sold_Line_Prn_Total_Qty_Sold;
    DspFieldData Total_Sales_Value_Line;
    DspFieldData Total_Sales_Value_Line_FILLER;
    DspFieldData Total_Sales_Value_Line_FILLER;
    DspFieldData Total_Sales_Value_Line_Prn_Total_Sales_Value;
    DspFieldData Cust_Totals;
    DspFieldData Cust_Totals_Cust_Sales;
    DspFieldData Cust_Totals_Cust_Qty_Sold;
    DspFieldData Cust_Totals_Cust_Sales_Value;
    DspFieldData Final_Totals;
    DspFieldData Final_Totals_Total_Sales;
    DspFieldData Final_Totals_Total_Qty_Sold;
    DspFieldData Final_Totals_Total_Sales_Value;
    DspFieldData Temp_Variables;
    DspFieldData Temp_Variables_Sale_Qty_Sold;
    DspFieldData Temp_Variables_Value_Of_Sale;
    DspFieldData Temp_Variables_Prev_Cust_Id;

    CS4321_95_COBOL_EXAM(){
        Sales_File_FO = new DspFileObject("SALES.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Work_File_FO = new DspFileObject("SORT.TMP", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Summary_Report_FO = new DspFileObject("AROMASALES.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Sorted_File_FO = new DspFileObject("SORTSALE.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        Sales_Rec= new DspFieldData("Sales_Rec", DspDataTypes.CB_NULL, 0, 0, " ");
        Sales_Rec_End_Of_Sales_File= new DspFieldData("Sales_Rec_End_Of_Sales_File", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        Sales_Rec.addchild(Sales_Rec_End_Of_Sales_File);
        Sales_Rec_SF_Cust_Id= new DspFieldData("Sales_Rec_SF_Cust_Id", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        Sales_Rec.addchild(Sales_Rec_SF_Cust_Id);
        Sales_Rec_SF_Cust_Name= new DspFieldData("Sales_Rec_SF_Cust_Name", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Sales_Rec.addchild(Sales_Rec_SF_Cust_Name);
        Sales_Rec_SF_Oil_Id= new DspFieldData("Sales_Rec_SF_Oil_Id", DspDataTypes.CB_NULL, 0, 0, " ");
        Sales_Rec.addchild(Sales_Rec_SF_Oil_Id);
        Sales_Rec_SF_Oil_Id_FILLER= new DspFieldData("Sales_Rec_SF_Oil_Id_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        Sales_Rec_SF_Oil_Id.addchild(Sales_Rec_SF_Oil_Id_FILLER);
        Sales_Rec_SF_Oil_Id_FILLER_Essential_Oil= new DspFieldData("Sales_Rec_SF_Oil_Id_FILLER_Essential_Oil", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Sales_Rec_SF_Oil_Id_FILLER.addchild(Sales_Rec_SF_Oil_Id_FILLER_Essential_Oil);
        Sales_Rec_SF_Oil_Id_SF_Oil_Name= new DspFieldData("Sales_Rec_SF_Oil_Id_SF_Oil_Name", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Sales_Rec_SF_Oil_Id.addchild(Sales_Rec_SF_Oil_Id_SF_Oil_Name);
        Sales_Rec_SF_Unit_Size= new DspFieldData("Sales_Rec_SF_Unit_Size", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Sales_Rec.addchild(Sales_Rec_SF_Unit_Size);
        Sales_Rec_SF_Units_Sold= new DspFieldData("Sales_Rec_SF_Units_Sold", DspDataTypes.CB_FLOAT, 3, 0, "999");
        Sales_Rec.addchild(Sales_Rec_SF_Units_Sold);
        Print_Line= new DspFieldData("Print_Line", DspDataTypes.CB_CHRPTR, 64, 0, "X(64)");
        Sorted_Rec= new DspFieldData("Sorted_Rec", DspDataTypes.CB_CHRPTR, 33, 0, "X(33)");
        Oils_Table= new DspFieldData("Oils_Table", DspDataTypes.CB_NULL, 0, 0, " ");
        Oils_Table_Oil_Cost_Values= new DspFieldData("Oils_Table_Oil_Cost_Values", DspDataTypes.CB_NULL, 0, 0, " ");
        Oils_Table.addchild(Oils_Table_Oil_Cost_Values);
        Oils_Table_Oil_Cost_Values_FILLER= new DspFieldData("Oils_Table_Oil_Cost_Values_FILLER", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        Oils_Table_Oil_Cost_Values.addchild(Oils_Table_Oil_Cost_Values_FILLER);
        Oils_Table_Oil_Cost_Values_FILLER= new DspFieldData("Oils_Table_Oil_Cost_Values_FILLER", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        Oils_Table_Oil_Cost_Values.addchild(Oils_Table_Oil_Cost_Values_FILLER);
        Oils_Table_Oil_Cost_Values_FILLER= new DspFieldData("Oils_Table_Oil_Cost_Values_FILLER", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        Oils_Table_Oil_Cost_Values.addchild(Oils_Table_Oil_Cost_Values_FILLER);
        Oils_Table_FILLER= new DspFieldData("Oils_Table_FILLER", DspDataTypes.CB_NULL, 0, 0, " ");
        Oils_Table.addchild(Oils_Table_FILLER);
        Oils_Table_FILLER_OIL_COST= new DspFieldData("Oils_Table_FILLER_OIL_COST", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Oils_Table_FILLER.addchild(Oils_Table_FILLER_OIL_COST);
        Report_Heading_Line= new DspFieldData("Report_Heading_Line", DspDataTypes.CB_CHRPTR, 44, 0, "X(44)");
        Report_Heading_Underline= new DspFieldData("Report_Heading_Underline", DspDataTypes.CB_NULL, 0, 0, " ");
        Report_Heading_Underline_FILLER= new DspFieldData("Report_Heading_Underline_FILLER", DspDataTypes.CB_CHRPTR, 13, 0, "X(13)");
        Report_Heading_Underline.addchild(Report_Heading_Underline_FILLER);
        Report_Heading_Underline_FILLER= new DspFieldData("Report_Heading_Underline_FILLER", DspDataTypes.CB_CHRPTR, 32, 0, "X(32)");
        Report_Heading_Underline.addchild(Report_Heading_Underline_FILLER);
        Topic_Heading_Line= new DspFieldData("Topic_Heading_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Topic_Heading_Line_FILLER= new DspFieldData("Topic_Heading_Line_FILLER", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        Topic_Heading_Line.addchild(Topic_Heading_Line_FILLER);
        Topic_Heading_Line_FILLER= new DspFieldData("Topic_Heading_Line_FILLER", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        Topic_Heading_Line.addchild(Topic_Heading_Line_FILLER);
        Topic_Heading_Line_FILLER= new DspFieldData("Topic_Heading_Line_FILLER", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        Topic_Heading_Line.addchild(Topic_Heading_Line_FILLER);
        Topic_Heading_Line_FILLER= new DspFieldData("Topic_Heading_Line_FILLER", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        Topic_Heading_Line.addchild(Topic_Heading_Line_FILLER);
        Topic_Heading_Line_FILLER= new DspFieldData("Topic_Heading_Line_FILLER", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        Topic_Heading_Line.addchild(Topic_Heading_Line_FILLER);
        Topic_Heading_Line_FILLER= new DspFieldData("Topic_Heading_Line_FILLER", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        Topic_Heading_Line.addchild(Topic_Heading_Line_FILLER);
        Cust_Sales_Line= new DspFieldData("Cust_Sales_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Cust_Sales_Line_Prn_Cust_Name= new DspFieldData("Cust_Sales_Line_Prn_Cust_Name", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Cust_Sales_Line.addchild(Cust_Sales_Line_Prn_Cust_Name);
        Cust_Sales_Line_Prn_Cust_Id= new DspFieldData("Cust_Sales_Line_Prn_Cust_Id", DspDataTypes.CB_FLOAT, 10, 0, "B");
        Cust_Sales_Line.addchild(Cust_Sales_Line_Prn_Cust_Id);
        Cust_Sales_Line_Prn_Cust_Sales= new DspFieldData("Cust_Sales_Line_Prn_Cust_Sales", DspDataTypes.CB_FLOAT, 15, 0, "B");
        Cust_Sales_Line.addchild(Cust_Sales_Line_Prn_Cust_Sales);
        Cust_Sales_Line_Prn_Qty_Sold= new DspFieldData("Cust_Sales_Line_Prn_Qty_Sold", DspDataTypes.CB_FLOAT, 25, 0, "B");
        Cust_Sales_Line.addchild(Cust_Sales_Line_Prn_Qty_Sold);
        Cust_Sales_Line_Prn_Sales_Value= new DspFieldData("Cust_Sales_Line_Prn_Sales_Value", DspDataTypes.CB_FLOAT, 35, 0, "B");
        Cust_Sales_Line.addchild(Cust_Sales_Line_Prn_Sales_Value);
        Total_Sales_Line= new DspFieldData("Total_Sales_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Total_Sales_Line_FILLER= new DspFieldData("Total_Sales_Line_FILLER", DspDataTypes.CB_CHRPTR, 33, 0, "X(33)");
        Total_Sales_Line.addchild(Total_Sales_Line_FILLER);
        Total_Sales_Line_FILLER= new DspFieldData("Total_Sales_Line_FILLER", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        Total_Sales_Line.addchild(Total_Sales_Line_FILLER);
        Total_Sales_Line_Prn_Total_Sales= new DspFieldData("Total_Sales_Line_Prn_Total_Sales", DspDataTypes.CB_FLOAT, 25, 0, "B");
        Total_Sales_Line.addchild(Total_Sales_Line_Prn_Total_Sales);
        Total_Qty_Sold_Line= new DspFieldData("Total_Qty_Sold_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Total_Qty_Sold_Line_FILLER= new DspFieldData("Total_Qty_Sold_Line_FILLER", DspDataTypes.CB_CHRPTR, 33, 0, "X(33)");
        Total_Qty_Sold_Line.addchild(Total_Qty_Sold_Line_FILLER);
        Total_Qty_Sold_Line_FILLER= new DspFieldData("Total_Qty_Sold_Line_FILLER", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        Total_Qty_Sold_Line.addchild(Total_Qty_Sold_Line_FILLER);
        Total_Qty_Sold_Line_Prn_Total_Qty_Sold= new DspFieldData("Total_Qty_Sold_Line_Prn_Total_Qty_Sold", DspDataTypes.CB_FLOAT, 25, 0, "B");
        Total_Qty_Sold_Line.addchild(Total_Qty_Sold_Line_Prn_Total_Qty_Sold);
        Total_Sales_Value_Line= new DspFieldData("Total_Sales_Value_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Total_Sales_Value_Line_FILLER= new DspFieldData("Total_Sales_Value_Line_FILLER", DspDataTypes.CB_CHRPTR, 33, 0, "X(33)");
        Total_Sales_Value_Line.addchild(Total_Sales_Value_Line_FILLER);
        Total_Sales_Value_Line_FILLER= new DspFieldData("Total_Sales_Value_Line_FILLER", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        Total_Sales_Value_Line.addchild(Total_Sales_Value_Line_FILLER);
        Total_Sales_Value_Line_Prn_Total_Sales_Value= new DspFieldData("Total_Sales_Value_Line_Prn_Total_Sales_Value", DspDataTypes.CB_FLOAT, 35, 0, "B");
        Total_Sales_Value_Line.addchild(Total_Sales_Value_Line_Prn_Total_Sales_Value);
        Cust_Totals= new DspFieldData("Cust_Totals", DspDataTypes.CB_NULL, 0, 0, " ");
        Cust_Totals_Cust_Sales= new DspFieldData("Cust_Totals_Cust_Sales", DspDataTypes.CB_FLOAT, 3, 0, "999");
        Cust_Totals.addchild(Cust_Totals_Cust_Sales);
        Cust_Totals_Cust_Qty_Sold= new DspFieldData("Cust_Totals_Cust_Qty_Sold", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        Cust_Totals.addchild(Cust_Totals_Cust_Qty_Sold);
        Cust_Totals_Cust_Sales_Value= new DspFieldData("Cust_Totals_Cust_Sales_Value", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Cust_Totals.addchild(Cust_Totals_Cust_Sales_Value);
        Final_Totals= new DspFieldData("Final_Totals", DspDataTypes.CB_NULL, 0, 0, " ");
        Final_Totals_Total_Sales= new DspFieldData("Final_Totals_Total_Sales", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        Final_Totals.addchild(Final_Totals_Total_Sales);
        Final_Totals_Total_Qty_Sold= new DspFieldData("Final_Totals_Total_Qty_Sold", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        Final_Totals.addchild(Final_Totals_Total_Qty_Sold);
        Final_Totals_Total_Sales_Value= new DspFieldData("Final_Totals_Total_Sales_Value", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Final_Totals.addchild(Final_Totals_Total_Sales_Value);
        Temp_Variables= new DspFieldData("Temp_Variables", DspDataTypes.CB_NULL, 0, 0, " ");
        Temp_Variables_Sale_Qty_Sold= new DspFieldData("Temp_Variables_Sale_Qty_Sold", DspDataTypes.CB_FLOAT, 5, 0, "99999");
        Temp_Variables.addchild(Temp_Variables_Sale_Qty_Sold);
        Temp_Variables_Value_Of_Sale= new DspFieldData("Temp_Variables_Value_Of_Sale", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Temp_Variables.addchild(Temp_Variables_Value_Of_Sale);
        Temp_Variables_Prev_Cust_Id= new DspFieldData("Temp_Variables_Prev_Cust_Id", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        Temp_Variables.addchild(Temp_Variables_Prev_Cust_Id);
    }

    void perform() {
        Produce_Summary_Report();
        Select_Essential_Oils();
        Print_Summary_Report();
        Print_Customer_Lines();
    }
    public void Produce_Summary_Report() {
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, Work_Rec_WF_Cust_Name));
        srt0.addKeys(keys0);
        Select-Essential-Oils();
        srt0.sort();
        Print-Summary-Report();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void Select_Essential_Oils() {
        BufferedReader Sales_Filebr = Sales_File_FO.getReader();
        Sales_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = Sales_File_DI.read(Sales_Filebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            Sales_Rec_End_Of_Sales_File.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((Sales_Rec == Sales_Rec_End_Of_Sales_File))) {
            // If-Else statement
            if((Sales_Rec_SF_Oil_Id_FILLER == Sales_Rec_SF_Oil_Id_FILLER_Essential_Oil)) {
                // Release statement : (XXX: 822 : CHECK)
                CobUtil.addSortRecord(Work_Rec, Sales_Rec);
            } 
            // Read statement
            int i1 = Sales_File_DI.read(Sales_Filebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                Sales_Rec_End_Of_Sales_File.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        Sales_File_FO.close();
    }
    public void Print_Summary_Report() {
        try {
            Summary_Report_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            Sorted_File_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
            // Return statement
            CobUtil.returnRecord(Work_File, null);
            if(i == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                Work_Rec_End_Of_Work_File.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((Work_Rec == Work_Rec_End_Of_Work_File))) {
                // from para to para. : (XXX: 301-YTI)
                Print_Customer_Lines();
            }
            // Move statement
            Total_Sales_Line_Prn_Total_Sales.doubleValue = Final_Totals_Total_Sales.doubleValue;
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
            // Move statement
            Total_Qty_Sold_Line_Prn_Total_Qty_Sold.doubleValue = Final_Totals_Total_Qty_Sold.doubleValue;
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
            // Move statement
            Total_Sales_Value_Line_Prn_Total_Sales_Value.doubleValue = Final_Totals_Total_Sales_Value.doubleValue;
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
            Summary_Report_FO.close();
            Sorted_File_FO.close();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void Print_Customer_Lines() {
        try {
            // Move statement
            Cust_Totals.valueStr = DspConstants.ZEROS;
            // Move statement
            Cust_Sales_Line_Prn_Cust_Id.doubleValue = Work_Rec_WF_Cust_Id.valueStr;
            Temp_Variables_Prev_Cust_Id.valueStr = Work_Rec_WF_Cust_Id.valueStr;
            // Move statement
            Cust_Sales_Line_Prn_Cust_Name.valueStr = Work_Rec_WF_Cust_Name.valueStr;
            // Add statement
            Cust_Totals_Cust_Qty_Sold.doubleValue = Cust_Totals_Cust_Qty_Sold.doubleValue + Temp_Variables_Sale_Qty_Sold.doubleValue;
            // Perform statement
            while ( !(Work_Rec_WF_Cust_Id.valueStr != Temp_Variables_Prev_Cust_Id.valueStr)) {
                // Add statement
                Cust_Totals_Cust_Qty_Sold.doubleValue = Cust_Totals_Cust_Qty_Sold.doubleValue + Temp_Variables_Sale_Qty_Sold.doubleValue;
                Final_Totals_Total_Qty_Sold.doubleValue = Final_Totals_Total_Qty_Sold.doubleValue + Temp_Variables_Sale_Qty_Sold.doubleValue;
                // Write statement
                BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
                Sorted_Rec.write(Sales_Filebw);
                // Add statement
                Cust_Totals_Cust_Sales.doubleValue = Cust_Totals_Cust_Sales.doubleValue + 1;
                Final_Totals_Total_Sales.doubleValue = Final_Totals_Total_Sales.doubleValue + 1;
                // Compute statement
                Temp_Variables_Sale_Qty_Sold.doubleValue = Work_Rec_WF_Unit_Size.doubleValue + Work_Rec_WF_Units_Sold.doubleValue;
                // Add statement
                Cust_Totals_Cust_Qty_Sold.doubleValue = Cust_Totals_Cust_Qty_Sold.doubleValue + Temp_Variables_Sale_Qty_Sold.doubleValue;
                Final_Totals_Total_Qty_Sold.doubleValue = Final_Totals_Total_Qty_Sold.doubleValue + Temp_Variables_Sale_Qty_Sold.doubleValue;
                // Compute statement
                Temp_Variables_Value_Of_Sale.doubleValue = Temp_Variables_Sale_Qty_Sold.doubleValue * Oils_Table_FILLER_OIL_COST(WF_Oil_Num).doubleValue;
                // Add statement
                Cust_Totals_Cust_Sales_Value.doubleValue = Cust_Totals_Cust_Sales_Value.doubleValue + Temp_Variables_Value_Of_Sale.doubleValue;
                Final_Totals_Total_Sales_Value.doubleValue = Final_Totals_Total_Sales_Value.doubleValue + Temp_Variables_Value_Of_Sale.doubleValue;
                // Return statement
                CobUtil.returnRecord(Work_File, null);
                if(i == 1) {
                    // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                    // in some cases it could be safely commented.
                    Work_Rec_End_Of_Work_File.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                }
            }
            // Move statement
            Cust_Sales_Line_Prn_Cust_Sales.doubleValue = Cust_Totals_Cust_Sales.doubleValue;
            // Move statement
            Cust_Sales_Line_Prn_Qty_Sold.doubleValue = Cust_Totals_Cust_Qty_Sold.doubleValue;
            // Move statement
            Cust_Sales_Line_Prn_Sales_Value.doubleValue = Cust_Totals_Cust_Sales_Value.doubleValue;
            // Write statement
            BufferedWriter Sales_Filebw = Sales_File_FO.getWriter();
            Print_Line.write(Sales_Filebw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
