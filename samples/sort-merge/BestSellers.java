import java.io.*;
import fileio.*;

class BestSellers extends Object{
    DspFileObject BookMasterFile_FO;
    DspFileObject BookSalesFile_FO;
    DspFileObject WorkFile_FO;
    DspFileObject ReportFile_FO;
    BookMasterFileDataItem BookMasterFile_DI;
    DspFieldData BMF_Record;
    DspFieldData BMF_Record_BMF_BookNum;
    DspFieldData BMF_Record_BMF_BookTitle;
    DspFieldData BMF_Record_BMF_AuthorName;
    BookSalesFileDataItem BookSalesFile_DI;
    DspFieldData BSF_Record;
    DspFieldData BSF_Record_EndOfBSF;
    DspFieldData BSF_Record_BSF_BookNum;
    DspFieldData BSF_Record_BSF_Copies;
    DspFieldData BSF_Record_BSF_SaleStatus;
    DspFieldData BSF_Record_BSF_SaleStatus_NormalSale;
    ReportFileDataItem ReportFile_DI;
    DspFieldData PrintLine;
    DspFieldData Heading1;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData Heading2;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData Heading3;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData Footing_Line;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData Book_Rank_Line;
    DspFieldData Book_Rank_Line_PrnRank;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData Book_Rank_Line_PrnBookNum;
    DspFieldData Book_Rank_Line_PrnBookTitle;
    DspFieldData Book_Rank_Line_PrnAuthorName;
    DspFieldData Book_Rank_Line_PrnSales;
    DspFieldData Book_Rank_TABLE;
    DspFieldData Book_Rank_TABLE_BookDetails;
    DspFieldData Book_Rank_TABLE_BookDetails_BookNum;
    DspFieldData Book_Rank_TABLE_BookDetails_BookTitle;
    DspFieldData Book_Rank_TABLE_BookDetails_AuthorName;
    DspFieldData Book_Rank_TABLE_BookDetails_BookSales;
    DspFieldData Rank;
    DspFieldData PrevBookNum;
    DspFieldData BookSalesTotal;

    BestSellers(){
        BookMasterFile_FO = new DspFileObject("BOOKMF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        BookSalesFile_FO = new DspFileObject("BOOKSALES.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WorkFile_FO = new DspFileObject("TEMP.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        ReportFile_FO = new DspFileObject("BSLIST.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        BMF_Record= new DspFieldData("BMF_Record", DspDataTypes.CB_NULL, 0, 0, " ");
        BMF_Record_BMF_BookNum= new DspFieldData("BMF_Record_BMF_BookNum", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        BMF_Record.addchild(BMF_Record_BMF_BookNum);
        BMF_Record_BMF_BookTitle= new DspFieldData("BMF_Record_BMF_BookTitle", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        BMF_Record.addchild(BMF_Record_BMF_BookTitle);
        BMF_Record_BMF_AuthorName= new DspFieldData("BMF_Record_BMF_AuthorName", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        BMF_Record.addchild(BMF_Record_BMF_AuthorName);
        BSF_Record= new DspFieldData("BSF_Record", DspDataTypes.CB_NULL, 0, 0, " ");
        BSF_Record_EndOfBSF= new DspFieldData("BSF_Record_EndOfBSF", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        BSF_Record.addchild(BSF_Record_EndOfBSF);
        BSF_Record_BSF_BookNum= new DspFieldData("BSF_Record_BSF_BookNum", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        BSF_Record.addchild(BSF_Record_BSF_BookNum);
        BSF_Record_BSF_Copies= new DspFieldData("BSF_Record_BSF_Copies", DspDataTypes.CB_FLOAT, 2, 0, "99");
        BSF_Record.addchild(BSF_Record_BSF_Copies);
        BSF_Record_BSF_SaleStatus= new DspFieldData("BSF_Record_BSF_SaleStatus", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        BSF_Record.addchild(BSF_Record_BSF_SaleStatus);
        BSF_Record_BSF_SaleStatus_NormalSale= new DspFieldData("BSF_Record_BSF_SaleStatus_NormalSale", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        BSF_Record_BSF_SaleStatus.addchild(BSF_Record_BSF_SaleStatus_NormalSale);
        PrintLine= new DspFieldData("PrintLine", DspDataTypes.CB_CHRPTR, 75, 0, "X(75)");
        Heading1= new DspFieldData("Heading1", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Heading1.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 31, 0, "X(31)");
        Heading1.addchild(filler);
        Heading2= new DspFieldData("Heading2", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        Heading2.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 33, 0, "X(33)");
        Heading2.addchild(filler);
        Heading3= new DspFieldData("Heading3", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        Heading3.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        Heading3.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        Heading3.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        Heading3.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        Heading3.addchild(filler);
        Footing_Line= new DspFieldData("Footing_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        Footing_Line.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 21, 0, "X(21)");
        Footing_Line.addchild(filler);
        Book_Rank_Line= new DspFieldData("Book_Rank_Line", DspDataTypes.CB_NULL, 0, 0, " ");
        Book_Rank_Line_PrnRank= new DspFieldData("Book_Rank_Line_PrnRank", DspDataTypes.CB_FLOAT, 10, 0, "Z");
        Book_Rank_Line.addchild(Book_Rank_Line_PrnRank);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        Book_Rank_Line.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        Book_Rank_Line.addchild(filler);
        Book_Rank_Line_PrnBookNum= new DspFieldData("Book_Rank_Line_PrnBookNum", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        Book_Rank_Line.addchild(Book_Rank_Line_PrnBookNum);
        Book_Rank_Line_PrnBookTitle= new DspFieldData("Book_Rank_Line_PrnBookTitle", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        Book_Rank_Line.addchild(Book_Rank_Line_PrnBookTitle);
        Book_Rank_Line_PrnAuthorName= new DspFieldData("Book_Rank_Line_PrnAuthorName", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        Book_Rank_Line.addchild(Book_Rank_Line_PrnAuthorName);
        Book_Rank_Line_PrnSales= new DspFieldData("Book_Rank_Line_PrnSales", DspDataTypes.CB_FLOAT, 25, 0, "B");
        Book_Rank_Line.addchild(Book_Rank_Line_PrnSales);
        Book_Rank_TABLE= new DspFieldData("Book_Rank_TABLE", DspDataTypes.CB_NULL, 0, 0, " ");
        Book_Rank_TABLE_BookDetails= new DspFieldData("Book_Rank_TABLE_BookDetails", DspDataTypes.CB_NULL, 0, 0, " ");
        Book_Rank_TABLE.addchild(Book_Rank_TABLE_BookDetails);
        Book_Rank_TABLE_BookDetails_BookNum= new DspFieldData("Book_Rank_TABLE_BookDetails_BookNum", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        Book_Rank_TABLE_BookDetails.addchild(Book_Rank_TABLE_BookDetails_BookNum);
        Book_Rank_TABLE_BookDetails_BookTitle= new DspFieldData("Book_Rank_TABLE_BookDetails_BookTitle", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        Book_Rank_TABLE_BookDetails.addchild(Book_Rank_TABLE_BookDetails_BookTitle);
        Book_Rank_TABLE_BookDetails_AuthorName= new DspFieldData("Book_Rank_TABLE_BookDetails_AuthorName", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        Book_Rank_TABLE_BookDetails.addchild(Book_Rank_TABLE_BookDetails_AuthorName);
        Book_Rank_TABLE_BookDetails_BookSales= new DspFieldData("Book_Rank_TABLE_BookDetails_BookSales", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        Book_Rank_TABLE_BookDetails.addchild(Book_Rank_TABLE_BookDetails_BookSales);
        Rank= new DspFieldData("Rank", DspDataTypes.CB_FLOAT, 2, 0, "99");
        PrevBookNum= new DspFieldData("PrevBookNum", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        BookSalesTotal= new DspFieldData("BookSalesTotal", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
    }

    void perform() {
        BEGIN();
        Select_NormalSales();
        PrintBestSellersList();
        PrintBookRankings();
        GetBookRankings();
        CheckBookRank();
    }
    public void BEGIN() {
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WorkRec_W_BookNum));
        srt0.addKeys(keys0);
        Select-NormalSales();
        srt0.sort();
        PrintBestSellersList();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void Select_NormalSales() {
        BufferedReader BookSalesFilebr = BookSalesFile_FO.getReader();
        BookSalesFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = BookSalesFile_DI.read(BookSalesFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            BSF_Record_EndOfBSF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((BSF_Record == BSF_Record_EndOfBSF))) {
            // If-Else statement
            if((BSF_Record_BSF_SaleStatus == BSF_Record_BSF_SaleStatus_NormalSale)) {
                // Release statement : (XXX: 822 : CHECK)
                CobUtil.addSortRecord(WorkRec, BSF_Record);
            } 
            // Read statement
            int i1 = BookSalesFile_DI.read(BookSalesFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                BSF_Record_EndOfBSF.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        BookSalesFile_FO.close();
    }
    public void PrintBestSellersList() {
        try {
            BookMasterFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            ReportFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Write statement
            BufferedWriter BookMasterFilebw = BookMasterFile_FO.getWriter();
            PrintLine.write(BookMasterFilebw);
            // Write statement
            BufferedWriter BookMasterFilebw = BookMasterFile_FO.getWriter();
            PrintLine.write(BookMasterFilebw);
            // Write statement
            BufferedWriter BookMasterFilebw = BookMasterFile_FO.getWriter();
            PrintLine.write(BookMasterFilebw);
            // Return statement
            CobUtil.returnRecord(WorkFile, null);
            if(i == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                WorkRec_EndOfWorkFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((WorkRec == WorkRec_EndOfWorkFile))) {
                // from para to para. : (XXX: 301-YTI)
                GetBookRankings();
            }
            // Perform statement
            for(Rank.doublevalue = 1; !(Rank.doublevalue > 10); Rank.doublevalue = Rank.doublevalue + 1) {
                // from para to para. : (XXX: 301-YTI)
                PrintBookRankings();
            }
            // Write statement
            BufferedWriter BookMasterFilebw = BookMasterFile_FO.getWriter();
            PrintLine.write(BookMasterFilebw);
            ReportFile_FO.close();
            BookMasterFile_FO.close();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void PrintBookRankings() {
        try {
            // Move statement
            Book_Rank_Line_PrnRank.doublevalue = Rank.doublevalue;
            // Move statement
            Book_Rank_Line_PrnBookNum.doublevalue = Book_Rank_TABLE_BookDetails_BookNum(Rank).doublevalue;
            // Move statement
            Book_Rank_Line_PrnBookTitle.valueStr = Book_Rank_TABLE_BookDetails_BookTitle(Rank).valueStr;
            // Move statement
            Book_Rank_Line_PrnAuthorName.valueStr = Book_Rank_TABLE_BookDetails_AuthorName(Rank).valueStr;
            // Move statement
            Book_Rank_Line_PrnSales.doublevalue = Book_Rank_TABLE_BookDetails_BookSales(Rank).doublevalue;
            // Write statement
            BufferedWriter BookMasterFilebw = BookMasterFile_FO.getWriter();
            PrintLine.write(BookMasterFilebw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GetBookRankings() {
            BufferedReader BookMasterFilebr = BookMasterFile_FO.getReader();
        // Move statement
        PrevBookNum.valueStr = WorkRec_W_BookNum.valueStr;
        // Move statement
        BookSalesTotal.doublevalue = DspConstants.ZEROS;
        // Perform statement
        while ( !(WorkRec_W_BookNum.valueStr != PrevBookNum.valueStr || ((WorkRec == WorkRec_EndOfWorkFile)))) {
            // Add statement
            BookSalesTotal.doublevalue = BookSalesTotal.doublevalue + WorkRec_W_Copies.doublevalue;
            // Return statement
            CobUtil.returnRecord(WorkFile, null);
            if(i == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                WorkRec_EndOfWorkFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        // Perform statement
        while ( !(BMF_Record_BMF_BookNum.valueStr == PrevBookNum.valueStr)) {
            // Read statement
            int i2 = BookMasterFile_DI.read(BookMasterFilebr);
            if(i2 == 1) {
                // Display statement
                System.out.printf("%s\n", "IN C-B-R END-OF-BMF ENCOUNTERED");
            }
        }
        // Perform statement
        for(Rank.doublevalue = 10; !(Rank.doublevalue < 1); Rank.doublevalue = Rank.doublevalue + (-1)) {
            // from para to para. : (XXX: 301-YTI)
            CheckBookRank();
        }
    }
    public void CheckBookRank() {
        // If-Else statement
        if(BookSalesTotal.doublevalue >= Book_Rank_TABLE_BookDetails_BookSales(Rank).doublevalue) {
            // Move statement
            Book_Rank_TABLE_BookDetails((Rank)).valueStr = Book_Rank_TABLE_BookDetails(Rank).valueStr;
            // Move statement
            Book_Rank_TABLE_BookDetails_BookNum(Rank).doublevalue = BMF_Record_BMF_BookNum.valueStr;
            // Move statement
            Book_Rank_TABLE_BookDetails_BookTitle(Rank).valueStr = BMF_Record_BMF_BookTitle.valueStr;
            // Move statement
            Book_Rank_TABLE_BookDetails_AuthorName(Rank).valueStr = BMF_Record_BMF_AuthorName.valueStr;
            // Move statement
            Book_Rank_TABLE_BookDetails_BookSales(Rank).doublevalue = BookSalesTotal.doublevalue;
        } 
    }
}
