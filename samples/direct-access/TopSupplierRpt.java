import java.io.*;
import fileio.*;

class TopSupplierRpt extends Object{
    DspFileObject VIDEO_DETAILS_FILE_FO;
    DspFileObject VIDEO_FILE_FO;
    DspFileObject SUPPLIER_FILE_FO;
    DspFileObject REPORT_FILE_FO;
    VIDEO_DETAILS_FILEDataItem VIDEO_DETAILS_FILE_DI;
    DspFieldData VDF_RECORD;
    DspFieldData VDF_RECORD_VDF_VIDEO_NUM;
    DspFieldData VDF_RECORD_VDF_VIDEO_CODE;
    DspFieldData VDF_RECORD_VDF_RENTAL_EARNINGS;
    DspFieldData VDF_RECORD_VDF_PURCHASE_PRICE;
    VIDEO_FILEDataItem VIDEO_FILE_DI;
    DspFieldData VIDEO_RECORD;
    DspFieldData VIDEO_RECORD_VIDEO_CODE;
    DspFieldData VIDEO_RECORD_VIDEO_TITLE;
    DspFieldData VIDEO_RECORD_VIDEO_SUPPLIER_CODE;
    SUPPLIER_FILEDataItem SUPPLIER_FILE_DI;
    DspFieldData SUPPLIER_RECORD;
    DspFieldData SUPPLIER_RECORD_SUPPLIER_CODE;
    DspFieldData SUPPLIER_RECORD_SUPPLIER_NAME;
    DspFieldData SUPPLIER_RECORD_SUPPLIER_ADDRESS;
    REPORT_FILEDataItem REPORT_FILE_DI;
    DspFieldData PRINT_LINE;
    DspFieldData FILE_STATUS_IDENTIFIERS;
    DspFieldData FILE_STATUS_IDENTIFIERS_VDF_STATUS;
    DspFieldData FILE_STATUS_IDENTIFIERS_VIDEO_STATUS;
    DspFieldData FILE_STATUS_IDENTIFIERS_SUPPLIER_STATUS;
    DspFieldData END_OF_FILE_FLAGS;
    DspFieldData END_OF_FILE_FLAGS_FILLER;
    DspFieldData END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END;
    DspFieldData END_OF_FILE_FLAGS_FILLER;
    DspFieldData END_OF_FILE_FLAGS_FILLER_VDF_FILE_END;
    DspFieldData END_OF_FILE_FLAGS_FILLER_NOT_VDF_END;
    DspFieldData REPORT_HEADING;
    DspFieldData REPORT_HEADING_FILLER;
    DspFieldData REPORT_HEADING_FILLER;
    DspFieldData UNDER_LINE;
    DspFieldData UNDER_LINE_FILLER;
    DspFieldData UNDER_LINE_FILLER;
    DspFieldData ITEM_HEADING1;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING1_FILLER;
    DspFieldData ITEM_HEADING2;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData ITEM_HEADING2_FILLER;
    DspFieldData SUPPLIER_LINE;
    DspFieldData SUPPLIER_LINE_PRN_SUPPLIER_NAME;
    DspFieldData SUPPLIER_LINE_PRN_SUPPLIER_EARNINGS;
    DspFieldData SUPPLIER_LINE_PRN_VIDEO_TITLE;
    DspFieldData SUPPLIER_LINE_PRN_AVERAGE_EARNINGS;
    DspFieldData REPORT_FOOTING;
    DspFieldData REPORT_FOOTING_FILLER;
    DspFieldData REPORT_FOOTING_FILLER;
    DspFieldData TOP_SUPPLIERS;
    DspFieldData TOP_SUPPLIERS_TOP_SUPPLIER;
    DspFieldData TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_CODE;
    DspFieldData TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_EARNINGS;
    DspFieldData TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_CODE;
    DspFieldData TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_TITLE;
    DspFieldData TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_EARNINGS;
    DspFieldData HOLD_SUPP_REC;
    DspFieldData HOLD_SUPP_REC_HOLD_SUPP_CODE;
    DspFieldData HOLD_SUPP_REC_HOLD_SUPP_EARNINGS;
    DspFieldData HOLD_SUPP_REC_HOLD_VIDEO_CODE;
    DspFieldData HOLD_SUPP_REC_HOLD_VIDEO_TITLE;
    DspFieldData HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS;
    DspFieldData COUNTERS;
    DspFieldData COUNTERS_TOTAL_VIDEO_EARNINGS;
    DspFieldData COUNTERS_AVERAGE_VIDEO_EARNINGS;
    DspFieldData COUNTERS_VIDEO_COUNT;
    DspFieldData COUNTERS_SUPP_RANK;
    DspFieldData COUNTERS_SUPPLIER_KEY;
    DspFieldData COUNTERS_FILLER;
    DspFieldData COUNTERS_FILLER_CONTINUE_CHECKING;
    DspFieldData COUNTERS_FILLER_STOP_CHECKING;

    TopSupplierRpt(){
        VIDEO_DETAILS_FILE_FO = new DspFileObject("VDF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        VIDEO_FILE_FO = new DspFileObject("VIDEO.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SUPPLIER_FILE_FO = new DspFileObject("SUPPLIER.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        REPORT_FILE_FO = new DspFileObject("TopSuppliers.Rpt", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        VDF_RECORD= new DspFieldData("VDF_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        VDF_RECORD_VDF_VIDEO_NUM= new DspFieldData("VDF_RECORD_VDF_VIDEO_NUM", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        VDF_RECORD.addchild(VDF_RECORD_VDF_VIDEO_NUM);
        VDF_RECORD_VDF_VIDEO_CODE= new DspFieldData("VDF_RECORD_VDF_VIDEO_CODE", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        VDF_RECORD.addchild(VDF_RECORD_VDF_VIDEO_CODE);
        VDF_RECORD_VDF_RENTAL_EARNINGS= new DspFieldData("VDF_RECORD_VDF_RENTAL_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        VDF_RECORD.addchild(VDF_RECORD_VDF_RENTAL_EARNINGS);
        VDF_RECORD_VDF_PURCHASE_PRICE= new DspFieldData("VDF_RECORD_VDF_PURCHASE_PRICE", DspDataTypes.CB_FLOAT, 15, 2, "9");
        VDF_RECORD.addchild(VDF_RECORD_VDF_PURCHASE_PRICE);
        VIDEO_RECORD= new DspFieldData("VIDEO_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        VIDEO_RECORD_VIDEO_CODE= new DspFieldData("VIDEO_RECORD_VIDEO_CODE", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        VIDEO_RECORD.addchild(VIDEO_RECORD_VIDEO_CODE);
        VIDEO_RECORD_VIDEO_TITLE= new DspFieldData("VIDEO_RECORD_VIDEO_TITLE", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        VIDEO_RECORD.addchild(VIDEO_RECORD_VIDEO_TITLE);
        VIDEO_RECORD_VIDEO_SUPPLIER_CODE= new DspFieldData("VIDEO_RECORD_VIDEO_SUPPLIER_CODE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        VIDEO_RECORD.addchild(VIDEO_RECORD_VIDEO_SUPPLIER_CODE);
        SUPPLIER_RECORD= new DspFieldData("SUPPLIER_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        SUPPLIER_RECORD_SUPPLIER_CODE= new DspFieldData("SUPPLIER_RECORD_SUPPLIER_CODE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        SUPPLIER_RECORD.addchild(SUPPLIER_RECORD_SUPPLIER_CODE);
        SUPPLIER_RECORD_SUPPLIER_NAME= new DspFieldData("SUPPLIER_RECORD_SUPPLIER_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        SUPPLIER_RECORD.addchild(SUPPLIER_RECORD_SUPPLIER_NAME);
        SUPPLIER_RECORD_SUPPLIER_ADDRESS= new DspFieldData("SUPPLIER_RECORD_SUPPLIER_ADDRESS", DspDataTypes.CB_CHRPTR, 60, 0, "X(60)");
        SUPPLIER_RECORD.addchild(SUPPLIER_RECORD_SUPPLIER_ADDRESS);
        PRINT_LINE= new DspFieldData("PRINT_LINE", DspDataTypes.CB_CHRPTR, 74, 0, "X(74)");
        FILE_STATUS_IDENTIFIERS= new DspFieldData("FILE_STATUS_IDENTIFIERS", DspDataTypes.CB_NULL, 0, 0, " ");
        FILE_STATUS_IDENTIFIERS_VDF_STATUS= new DspFieldData("FILE_STATUS_IDENTIFIERS_VDF_STATUS", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        FILE_STATUS_IDENTIFIERS.addchild(FILE_STATUS_IDENTIFIERS_VDF_STATUS);
        FILE_STATUS_IDENTIFIERS_VIDEO_STATUS= new DspFieldData("FILE_STATUS_IDENTIFIERS_VIDEO_STATUS", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        FILE_STATUS_IDENTIFIERS.addchild(FILE_STATUS_IDENTIFIERS_VIDEO_STATUS);
        FILE_STATUS_IDENTIFIERS_SUPPLIER_STATUS= new DspFieldData("FILE_STATUS_IDENTIFIERS_SUPPLIER_STATUS", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        FILE_STATUS_IDENTIFIERS.addchild(FILE_STATUS_IDENTIFIERS_SUPPLIER_STATUS);
        END_OF_FILE_FLAGS= new DspFieldData("END_OF_FILE_FLAGS", DspDataTypes.CB_NULL, 0, 0, " ");
        END_OF_FILE_FLAGS_FILLER= new DspFieldData("END_OF_FILE_FLAGS_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        END_OF_FILE_FLAGS.addchild(END_OF_FILE_FLAGS_FILLER);
        END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END= new DspFieldData("END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END", DspDataTypes.CB_INT, 0, 0, " ");
        END_OF_FILE_FLAGS_FILLER.addchild(END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END);
        END_OF_FILE_FLAGS_FILLER= new DspFieldData("END_OF_FILE_FLAGS_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        END_OF_FILE_FLAGS.addchild(END_OF_FILE_FLAGS_FILLER);
        END_OF_FILE_FLAGS_FILLER_VDF_FILE_END= new DspFieldData("END_OF_FILE_FLAGS_FILLER_VDF_FILE_END", DspDataTypes.CB_INT, 0, 0, " ");
        END_OF_FILE_FLAGS_FILLER.addchild(END_OF_FILE_FLAGS_FILLER_VDF_FILE_END);
        END_OF_FILE_FLAGS_FILLER_NOT_VDF_END= new DspFieldData("END_OF_FILE_FLAGS_FILLER_NOT_VDF_END", DspDataTypes.CB_INT, 0, 0, " ");
        END_OF_FILE_FLAGS_FILLER.addchild(END_OF_FILE_FLAGS_FILLER_NOT_VDF_END);
        REPORT_HEADING= new DspFieldData("REPORT_HEADING", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_HEADING_FILLER= new DspFieldData("REPORT_HEADING_FILLER", DspDataTypes.CB_CHRPTR, 31, 0, "X(31)");
        REPORT_HEADING.addchild(REPORT_HEADING_FILLER);
        REPORT_HEADING_FILLER= new DspFieldData("REPORT_HEADING_FILLER", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        REPORT_HEADING.addchild(REPORT_HEADING_FILLER);
        UNDER_LINE= new DspFieldData("UNDER_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        UNDER_LINE_FILLER= new DspFieldData("UNDER_LINE_FILLER", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        UNDER_LINE.addchild(UNDER_LINE_FILLER);
        UNDER_LINE_FILLER= new DspFieldData("UNDER_LINE_FILLER", DspDataTypes.CB_CHRPTR, 24, 0, "X(24)");
        UNDER_LINE.addchild(UNDER_LINE_FILLER);
        ITEM_HEADING1= new DspFieldData("ITEM_HEADING1", DspDataTypes.CB_NULL, 0, 0, " ");
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 14, 0, "X(14)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING1_FILLER= new DspFieldData("ITEM_HEADING1_FILLER", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        ITEM_HEADING1.addchild(ITEM_HEADING1_FILLER);
        ITEM_HEADING2= new DspFieldData("ITEM_HEADING2", DspDataTypes.CB_NULL, 0, 0, " ");
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 13, 0, "X(13)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 12, 0, "X(12)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        ITEM_HEADING2_FILLER= new DspFieldData("ITEM_HEADING2_FILLER", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        ITEM_HEADING2.addchild(ITEM_HEADING2_FILLER);
        SUPPLIER_LINE= new DspFieldData("SUPPLIER_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        SUPPLIER_LINE_PRN_SUPPLIER_NAME= new DspFieldData("SUPPLIER_LINE_PRN_SUPPLIER_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        SUPPLIER_LINE.addchild(SUPPLIER_LINE_PRN_SUPPLIER_NAME);
        SUPPLIER_LINE_PRN_SUPPLIER_EARNINGS= new DspFieldData("SUPPLIER_LINE_PRN_SUPPLIER_EARNINGS", DspDataTypes.CB_FLOAT, 35, 0, "B");
        SUPPLIER_LINE.addchild(SUPPLIER_LINE_PRN_SUPPLIER_EARNINGS);
        SUPPLIER_LINE_PRN_VIDEO_TITLE= new DspFieldData("SUPPLIER_LINE_PRN_VIDEO_TITLE", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        SUPPLIER_LINE.addchild(SUPPLIER_LINE_PRN_VIDEO_TITLE);
        SUPPLIER_LINE_PRN_AVERAGE_EARNINGS= new DspFieldData("SUPPLIER_LINE_PRN_AVERAGE_EARNINGS", DspDataTypes.CB_FLOAT, 35, 0, "B");
        SUPPLIER_LINE.addchild(SUPPLIER_LINE_PRN_AVERAGE_EARNINGS);
        REPORT_FOOTING= new DspFieldData("REPORT_FOOTING", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_FOOTING_FILLER= new DspFieldData("REPORT_FOOTING_FILLER", DspDataTypes.CB_CHRPTR, 24, 0, "X(24)");
        REPORT_FOOTING.addchild(REPORT_FOOTING_FILLER);
        REPORT_FOOTING_FILLER= new DspFieldData("REPORT_FOOTING_FILLER", DspDataTypes.CB_CHRPTR, 27, 0, "X(27)");
        REPORT_FOOTING.addchild(REPORT_FOOTING_FILLER);
        TOP_SUPPLIERS= new DspFieldData("TOP_SUPPLIERS", DspDataTypes.CB_NULL, 0, 0, " ");
        TOP_SUPPLIERS_TOP_SUPPLIER= new DspFieldData("TOP_SUPPLIERS_TOP_SUPPLIER", DspDataTypes.CB_NULL, 0, 0, " ");
        TOP_SUPPLIERS.addchild(TOP_SUPPLIERS_TOP_SUPPLIER);
        TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_CODE= new DspFieldData("TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_CODE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        TOP_SUPPLIERS_TOP_SUPPLIER.addchild(TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_CODE);
        TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_EARNINGS= new DspFieldData("TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        TOP_SUPPLIERS_TOP_SUPPLIER.addchild(TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_EARNINGS);
        TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_CODE= new DspFieldData("TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_CODE", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        TOP_SUPPLIERS_TOP_SUPPLIER.addchild(TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_CODE);
        TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_TITLE= new DspFieldData("TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_TITLE", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        TOP_SUPPLIERS_TOP_SUPPLIER.addchild(TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_TITLE);
        TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_EARNINGS= new DspFieldData("TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        TOP_SUPPLIERS_TOP_SUPPLIER.addchild(TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_EARNINGS);
        HOLD_SUPP_REC= new DspFieldData("HOLD_SUPP_REC", DspDataTypes.CB_NULL, 0, 0, " ");
        HOLD_SUPP_REC_HOLD_SUPP_CODE= new DspFieldData("HOLD_SUPP_REC_HOLD_SUPP_CODE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        HOLD_SUPP_REC.addchild(HOLD_SUPP_REC_HOLD_SUPP_CODE);
        HOLD_SUPP_REC_HOLD_SUPP_EARNINGS= new DspFieldData("HOLD_SUPP_REC_HOLD_SUPP_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        HOLD_SUPP_REC.addchild(HOLD_SUPP_REC_HOLD_SUPP_EARNINGS);
        HOLD_SUPP_REC_HOLD_VIDEO_CODE= new DspFieldData("HOLD_SUPP_REC_HOLD_VIDEO_CODE", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        HOLD_SUPP_REC.addchild(HOLD_SUPP_REC_HOLD_VIDEO_CODE);
        HOLD_SUPP_REC_HOLD_VIDEO_TITLE= new DspFieldData("HOLD_SUPP_REC_HOLD_VIDEO_TITLE", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        HOLD_SUPP_REC.addchild(HOLD_SUPP_REC_HOLD_VIDEO_TITLE);
        HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS= new DspFieldData("HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        HOLD_SUPP_REC.addchild(HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS);
        COUNTERS= new DspFieldData("COUNTERS", DspDataTypes.CB_NULL, 0, 0, " ");
        COUNTERS_TOTAL_VIDEO_EARNINGS= new DspFieldData("COUNTERS_TOTAL_VIDEO_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        COUNTERS.addchild(COUNTERS_TOTAL_VIDEO_EARNINGS);
        COUNTERS_AVERAGE_VIDEO_EARNINGS= new DspFieldData("COUNTERS_AVERAGE_VIDEO_EARNINGS", DspDataTypes.CB_FLOAT, 15, 2, "9");
        COUNTERS.addchild(COUNTERS_AVERAGE_VIDEO_EARNINGS);
        COUNTERS_VIDEO_COUNT= new DspFieldData("COUNTERS_VIDEO_COUNT", DspDataTypes.CB_FLOAT, 2, 0, "99");
        COUNTERS.addchild(COUNTERS_VIDEO_COUNT);
        COUNTERS_SUPP_RANK= new DspFieldData("COUNTERS_SUPP_RANK", DspDataTypes.CB_FLOAT, 1, 0, "9");
        COUNTERS.addchild(COUNTERS_SUPP_RANK);
        COUNTERS_SUPPLIER_KEY= new DspFieldData("COUNTERS_SUPPLIER_KEY", DspDataTypes.CB_FLOAT, 2, 0, "99");
        COUNTERS.addchild(COUNTERS_SUPPLIER_KEY);
        COUNTERS_FILLER= new DspFieldData("COUNTERS_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        COUNTERS.addchild(COUNTERS_FILLER);
        COUNTERS_FILLER_CONTINUE_CHECKING= new DspFieldData("COUNTERS_FILLER_CONTINUE_CHECKING", DspDataTypes.CB_INT, 0, 0, " ");
        COUNTERS_FILLER.addchild(COUNTERS_FILLER_CONTINUE_CHECKING);
        COUNTERS_FILLER_STOP_CHECKING= new DspFieldData("COUNTERS_FILLER_STOP_CHECKING", DspDataTypes.CB_INT, 0, 0, " ");
        COUNTERS_FILLER.addchild(COUNTERS_FILLER_STOP_CHECKING);
    }

    void perform() {
        BEGIN();
        PRINT_HEADINGS();
        PRINT_TOP_SUPPLIER_DETAILS();
        FIND_TOP_SUPPLIERS();
        SUM_SUPPLIER_EARNINGS();
        SUM_TITLE_EARNINGS();
    }
    public void BEGIN() {
        try {
            BufferedReader VIDEO_FILEbr = VIDEO_FILE_FO.getReader();
            VIDEO_DETAILS_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            VIDEO_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            SUPPLIER_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            REPORT_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PRINT_HEADINGS();
            // Move statement
            TOP_SUPPLIERS.valueStr = DspConstants.ZEROS;
            // Move statement
            VIDEO_RECORD_VIDEO_SUPPLIER_CODE.doubleValue = DspConstants.ZEROS;
            // Start statement
            StartOptions startopts0 = new StartOptions();
            startopts0.type = 1;
            startopts0.op = 1;
            startopts0.keyValue = VIDEO_RECORD_VIDEO_SUPPLIER_CODE.doubleValue;
            startopts0.withsize = 1;
            startopts0.withValue = NULL;
            startopts0.isreverse = 0;
            VIDEO_FILE_FO.setStartOptions(startopts0);
            // Read statement
            int i0 = VIDEO_FILE_DI.read(VIDEO_FILEbr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((END_OF_FILE_FLAGS_FILLER == END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END))) {
                // from para to para. : (XXX: 301-YTI)
                FIND_TOP_SUPPLIERS();
            }
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PRINT_TOP_SUPPLIER_DETAILS();
            // Write statement
            BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
            PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
            VIDEO_DETAILS_FILE_FO.close();
            VIDEO_FILE_FO.close();
            SUPPLIER_FILE_FO.close();
            REPORT_FILE_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void PRINT_HEADINGS() {
        try {
            // Move statement
            PRINT_LINE.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
            PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
            // Write statement
            BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
            PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
            // Write statement
            BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
            PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
            // Write statement
            BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
            PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
            // Write statement
            BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
            PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void PRINT_TOP_SUPPLIER_DETAILS() {
        try {
            // Perform statement
            for(COUNTERS_SUPP_RANK.doubleValue = 1; !(COUNTERS_SUPP_RANK.doubleValue > 3); COUNTERS_SUPP_RANK.doubleValue = COUNTERS_SUPP_RANK.doubleValue + 1) {
                // Move statement
                COUNTERS_SUPPLIER_KEY.doubleValue = TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_CODE(SUPP_RANK).doubleValue;
                // Read statement
                SUPPLIER_FILE_DI.readRandom((DspDataItem)SUPPLIER_FILE_DI, "SUPPLIER_FILE", null, 0, 0);
                // Move statement
                SUPPLIER_LINE_PRN_SUPPLIER_NAME.valueStr = SUPPLIER_RECORD_SUPPLIER_NAME.valueStr;
                // Move statement
                SUPPLIER_LINE_PRN_SUPPLIER_EARNINGS.doubleValue = TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_EARNINGS(SUPP_RANK).doubleValue;
                // Move statement
                SUPPLIER_LINE_PRN_VIDEO_TITLE.valueStr = TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_TITLE(SUPP_RANK).valueStr;
                // Move statement
                SUPPLIER_LINE_PRN_AVERAGE_EARNINGS.doubleValue = TOP_SUPPLIERS_TOP_SUPPLIER_TOP_VIDEO_EARNINGS(SUPP_RANK).doubleValue;
                // Write statement
                BufferedWriter VIDEO_DETAILS_FILEbw = VIDEO_DETAILS_FILE_FO.getWriter();
                PRINT_LINE.write(VIDEO_DETAILS_FILEbw);
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void FIND_TOP_SUPPLIERS() {
        // Move statement
        HOLD_SUPP_REC_HOLD_SUPP_CODE.doubleValue = VIDEO_RECORD_VIDEO_SUPPLIER_CODE.doubleValue;
        // Move statement
        HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS.doubleValue = DspConstants.ZEROS;
        HOLD_SUPP_REC_HOLD_SUPP_EARNINGS.doubleValue = DspConstants.ZEROS;
        // Perform statement
        while ( !(VIDEO_RECORD_VIDEO_SUPPLIER_CODE.doubleValue != HOLD_SUPP_REC_HOLD_SUPP_CODE.doubleValue || ((END_OF_FILE_FLAGS_FILLER == END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END)))) {
            // from para to para. : (XXX: 301-YTI)
            SUM_SUPPLIER_EARNINGS();
        }
        // Display statement
        System.out.printf("%s%s%s\n", HOLD_SUPP_REC_HOLD_SUPP_CODE.doubleValue, " SUPPLIER EARNINGS = ", HOLD_SUPP_REC_HOLD_SUPP_EARNINGS.doubleValue);
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        COUNTERS_FILLER_CONTINUE_CHECKING.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        // Perform statement
        for(COUNTERS_SUPP_RANK.doubleValue = 3; !(COUNTERS_SUPP_RANK.doubleValue < 1 || ((COUNTERS_FILLER == COUNTERS_FILLER_STOP_CHECKING))); COUNTERS_SUPP_RANK.doubleValue = COUNTERS_SUPP_RANK.doubleValue + (-1)) {
            // If-Else statement
            if(HOLD_SUPP_REC_HOLD_SUPP_EARNINGS.doubleValue > TOP_SUPPLIERS_TOP_SUPPLIER_TOP_SUPP_EARNINGS(SUPP_RANK).doubleValue) {
                // Move statement
                TOP_SUPPLIERS_TOP_SUPPLIER((SUPP_RANK)).valueStr = TOP_SUPPLIERS_TOP_SUPPLIER(SUPP_RANK).valueStr;
                // Move statement
                TOP_SUPPLIERS_TOP_SUPPLIER(SUPP_RANK).valueStr = HOLD_SUPP_REC.valueStr;
            } 
            else {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                COUNTERS_FILLER_STOP_CHECKING.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            } 
        }
    }
    public void SUM_SUPPLIER_EARNINGS() {
        BufferedReader VIDEO_FILEbr = VIDEO_FILE_FO.getReader();
        // Move statement
        VDF_RECORD_VDF_VIDEO_CODE.doubleValue = VIDEO_RECORD_VIDEO_CODE.doubleValue;
        // Read statement
        VIDEO_DETAILS_FILE_DI.readRandom((DspDataItem)VIDEO_DETAILS_FILE_DI, "VIDEO_DETAILS_FILE", "VDF_RECORD_VDF_VIDEO_CODE", 0, 0);
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        END_OF_FILE_FLAGS_FILLER_NOT_VDF_END.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        // Move statement
        COUNTERS_TOTAL_VIDEO_EARNINGS.doubleValue = DspConstants.ZEROS;
        COUNTERS_VIDEO_COUNT.doubleValue = DspConstants.ZEROS;
        // Perform statement
        while ( !(VDF_RECORD_VDF_VIDEO_CODE.doubleValue != VIDEO_RECORD_VIDEO_CODE.doubleValue || ((END_OF_FILE_FLAGS_FILLER == END_OF_FILE_FLAGS_FILLER_VDF_FILE_END)))) {
            // from para to para. : (XXX: 301-YTI)
            SUM_TITLE_EARNINGS();
        }
        // Divide statement
        COUNTERS_AVERAGE_VIDEO_EARNINGS.doubleValue = COUNTERS_TOTAL_VIDEO_EARNINGS.doubleValue / COUNTERS_VIDEO_COUNT.doubleValue;
        // Display statement
        System.out.printf("%s%s%s\n", VIDEO_RECORD_VIDEO_TITLE.valueStr, " TOTAL EARNINGS = ", COUNTERS_TOTAL_VIDEO_EARNINGS.doubleValue);
        // Display statement
        System.out.printf("%s%s%s\n", VIDEO_RECORD_VIDEO_TITLE.valueStr, " AVERAGE EARNINGS = ", COUNTERS_AVERAGE_VIDEO_EARNINGS.doubleValue);
        // If-Else statement
        if(COUNTERS_AVERAGE_VIDEO_EARNINGS.doubleValue > HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS.doubleValue) {
            // Move statement
            HOLD_SUPP_REC_HOLD_VIDEO_EARNINGS.doubleValue = COUNTERS_AVERAGE_VIDEO_EARNINGS.doubleValue;
            // Move statement
            HOLD_SUPP_REC_HOLD_VIDEO_TITLE.valueStr = VIDEO_RECORD_VIDEO_TITLE.valueStr;
            // Move statement
            HOLD_SUPP_REC_HOLD_VIDEO_CODE.doubleValue = VIDEO_RECORD_VIDEO_CODE.doubleValue;
        } 
        // Read statement
        int i3 = VIDEO_FILE_DI.read(VIDEO_FILEbr);
        if(i3 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            END_OF_FILE_FLAGS_FILLER_VIDEO_FILE_END.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
    public void SUM_TITLE_EARNINGS() {
        BufferedReader VIDEO_DETAILS_FILEbr = VIDEO_DETAILS_FILE_FO.getReader();
        // Add statement
        COUNTERS_VIDEO_COUNT.doubleValue = COUNTERS_VIDEO_COUNT.doubleValue + 1;
        // Add statement
        COUNTERS_TOTAL_VIDEO_EARNINGS.doubleValue = COUNTERS_TOTAL_VIDEO_EARNINGS.doubleValue + VDF_RECORD_VDF_RENTAL_EARNINGS.doubleValue;
        HOLD_SUPP_REC_HOLD_SUPP_EARNINGS.doubleValue = HOLD_SUPP_REC_HOLD_SUPP_EARNINGS.doubleValue + VDF_RECORD_VDF_RENTAL_EARNINGS.doubleValue;
        // Read statement
        int i4 = VIDEO_DETAILS_FILE_DI.read(VIDEO_DETAILS_FILEbr);
        if(i4 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            END_OF_FILE_FLAGS_FILLER_VDF_FILE_END.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
}
