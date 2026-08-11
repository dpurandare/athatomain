import java.io.*;
import fileio.*;

class LibRoyaltyRpt extends Object{
    DspFileObject BOOK_FILE_FO;
    DspFileObject AUTHOR_FILE_FO;
    DspFileObject PRINT_FILE_FO;
    BOOK_FILEDataItem BOOK_FILE_DI;
    DspFieldData BOOK_REC_FA;
    DspFieldData BOOK_REC_FA_BOOK_NUMBER_FA;
    DspFieldData BOOK_REC_FA_BOOK_NAME_FA;
    DspFieldData BOOK_REC_FA_AUTHOR_NUMBER_FA;
    DspFieldData BOOK_REC_FA_ROYALTY_RATE_FA;
    DspFieldData BOOK_REC_FA_QTR_BORROWINGS_FA;
    AUTHOR_FILEDataItem AUTHOR_FILE_DI;
    DspFieldData AUTHOR_REC_FB;
    DspFieldData AUTHOR_REC_FB_AUTHOR_NUM_FB;
    DspFieldData AUTHOR_REC_FB_AUTHOR_NAME_FB;
    DspFieldData AUTHOR_REC_FB_AGENT_NAME_FB;
    PRINT_FILEDataItem PRINT_FILE_DI;
    DspFieldData PRINT_LINE_FC;
    DspFieldData ERROR_STATES;
    DspFieldData ERROR_STATES_BOOK_ERROR_STATUS;
    DspFieldData ERROR_STATES_BOOK_ERROR_STATUS_RECORD_ALREADY_EXISTS;
    DspFieldData ERROR_STATES_BOOK_ERROR_STATUS_RECORD_DOES_NOT_EXIST;
    DspFieldData ERROR_STATES_AUTHOR_ERROR_STATUS;
    DspFieldData ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_ALREADY_EXISTS;
    DspFieldData ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_DOES_NOT_EXIST;
    DspFieldData INTERMEDIATE_VARIABLES;
    DspFieldData INTERMEDIATE_VARIABLES_BOOK_ROYALTY;
    DspFieldData INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS;
    DspFieldData INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES;
    DspFieldData INTERMEDIATE_VARIABLES_AGENT_PAYMENT;
    DspFieldData INTERMEDIATE_VARIABLES_PREV_AUTHOR;
    DspFieldData INTERMEDIATE_VARIABLES_PREV_AGENT;
    DspFieldData EOF_FLAGS;
    DspFieldData EOF_FLAGS_FILLER;
    DspFieldData EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE;
    DspFieldData EOF_FLAGS_FILLER;
    DspFieldData EOF_FLAGS_FILLER_END_OF_BOOK_FILE;
    DspFieldData EOF_FLAGS_FILLER_NOT_END_OF_BOOK_FILE;
    DspFieldData REPORT_LINES;
    DspFieldData REPORT_LINES_REPORT_HEADER;
    DspFieldData REPORT_LINES_REPORT_HEADER_FILLER;
    DspFieldData REPORT_LINES_REPORT_HEADER_FILLER;
    DspFieldData REPORT_LINES_UNDER_LINE;
    DspFieldData REPORT_LINES_UNDER_LINE_FILLER;
    DspFieldData REPORT_LINES_UNDER_LINE_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_FIELD_HEADERS_FILLER;
    DspFieldData REPORT_LINES_BOOK_LINE;
    DspFieldData REPORT_LINES_BOOK_LINE_AGENT_NAME_PRN;
    DspFieldData REPORT_LINES_BOOK_LINE_AUTHOR_NAME_PRN;
    DspFieldData REPORT_LINES_BOOK_LINE_BOOK_NAME_PRN;
    DspFieldData REPORT_LINES_BOOK_LINE_BOOK_QTR_BORROWS_PRN;
    DspFieldData REPORT_LINES_BOOK_LINE_BOOK_ROYALTY_PRN;
    DspFieldData REPORT_LINES_AUTHOR_LINES;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_QTR_BORROWS_PRN;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER;
    DspFieldData REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_QTR_ROYALTIES_PRN;
    DspFieldData REPORT_LINES_AGENT_LINE;
    DspFieldData REPORT_LINES_AGENT_LINE_FILLER;
    DspFieldData REPORT_LINES_AGENT_LINE_FILLER;
    DspFieldData REPORT_LINES_AGENT_LINE_AGENT_ROYALTIES_PRN;

    LibRoyaltyRpt(){
        BOOK_FILE_FO = new DspFileObject("BOOKS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        AUTHOR_FILE_FO = new DspFileObject("AUTHOR.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PRINT_FILE_FO = new DspFileObject("ROYALTIES.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        BOOK_REC_FA= new DspFieldData("BOOK_REC_FA", DspDataTypes.CB_NULL, 0, 0, " ");
        BOOK_REC_FA_BOOK_NUMBER_FA= new DspFieldData("BOOK_REC_FA_BOOK_NUMBER_FA", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        BOOK_REC_FA.addchild(BOOK_REC_FA_BOOK_NUMBER_FA);
        BOOK_REC_FA_BOOK_NAME_FA= new DspFieldData("BOOK_REC_FA_BOOK_NAME_FA", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        BOOK_REC_FA.addchild(BOOK_REC_FA_BOOK_NAME_FA);
        BOOK_REC_FA_AUTHOR_NUMBER_FA= new DspFieldData("BOOK_REC_FA_AUTHOR_NUMBER_FA", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        BOOK_REC_FA.addchild(BOOK_REC_FA_AUTHOR_NUMBER_FA);
        BOOK_REC_FA_ROYALTY_RATE_FA= new DspFieldData("BOOK_REC_FA_ROYALTY_RATE_FA", DspDataTypes.CB_FLOAT, 10, 3, "V");
        BOOK_REC_FA.addchild(BOOK_REC_FA_ROYALTY_RATE_FA);
        BOOK_REC_FA_QTR_BORROWINGS_FA= new DspFieldData("BOOK_REC_FA_QTR_BORROWINGS_FA", DspDataTypes.CB_FLOAT, 3, 0, "999");
        BOOK_REC_FA.addchild(BOOK_REC_FA_QTR_BORROWINGS_FA);
        AUTHOR_REC_FB= new DspFieldData("AUTHOR_REC_FB", DspDataTypes.CB_NULL, 0, 0, " ");
        AUTHOR_REC_FB_AUTHOR_NUM_FB= new DspFieldData("AUTHOR_REC_FB_AUTHOR_NUM_FB", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        AUTHOR_REC_FB.addchild(AUTHOR_REC_FB_AUTHOR_NUM_FB);
        AUTHOR_REC_FB_AUTHOR_NAME_FB= new DspFieldData("AUTHOR_REC_FB_AUTHOR_NAME_FB", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        AUTHOR_REC_FB.addchild(AUTHOR_REC_FB_AUTHOR_NAME_FB);
        AUTHOR_REC_FB_AGENT_NAME_FB= new DspFieldData("AUTHOR_REC_FB_AGENT_NAME_FB", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        AUTHOR_REC_FB.addchild(AUTHOR_REC_FB_AGENT_NAME_FB);
        PRINT_LINE_FC= new DspFieldData("PRINT_LINE_FC", DspDataTypes.CB_CHRPTR, 130, 0, "X(130)");
        ERROR_STATES= new DspFieldData("ERROR_STATES", DspDataTypes.CB_NULL, 0, 0, " ");
        ERROR_STATES_BOOK_ERROR_STATUS= new DspFieldData("ERROR_STATES_BOOK_ERROR_STATUS", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        ERROR_STATES.addchild(ERROR_STATES_BOOK_ERROR_STATUS);
        ERROR_STATES_BOOK_ERROR_STATUS_RECORD_ALREADY_EXISTS= new DspFieldData("ERROR_STATES_BOOK_ERROR_STATUS_RECORD_ALREADY_EXISTS", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        ERROR_STATES_BOOK_ERROR_STATUS.addchild(ERROR_STATES_BOOK_ERROR_STATUS_RECORD_ALREADY_EXISTS);
        ERROR_STATES_BOOK_ERROR_STATUS_RECORD_DOES_NOT_EXIST= new DspFieldData("ERROR_STATES_BOOK_ERROR_STATUS_RECORD_DOES_NOT_EXIST", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        ERROR_STATES_BOOK_ERROR_STATUS.addchild(ERROR_STATES_BOOK_ERROR_STATUS_RECORD_DOES_NOT_EXIST);
        ERROR_STATES_AUTHOR_ERROR_STATUS= new DspFieldData("ERROR_STATES_AUTHOR_ERROR_STATUS", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        ERROR_STATES.addchild(ERROR_STATES_AUTHOR_ERROR_STATUS);
        ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_ALREADY_EXISTS= new DspFieldData("ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_ALREADY_EXISTS", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        ERROR_STATES_AUTHOR_ERROR_STATUS.addchild(ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_ALREADY_EXISTS);
        ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_DOES_NOT_EXIST= new DspFieldData("ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_DOES_NOT_EXIST", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        ERROR_STATES_AUTHOR_ERROR_STATUS.addchild(ERROR_STATES_AUTHOR_ERROR_STATUS_RECORD_DOES_NOT_EXIST);
        INTERMEDIATE_VARIABLES= new DspFieldData("INTERMEDIATE_VARIABLES", DspDataTypes.CB_NULL, 0, 0, " ");
        INTERMEDIATE_VARIABLES_BOOK_ROYALTY= new DspFieldData("INTERMEDIATE_VARIABLES_BOOK_ROYALTY", DspDataTypes.CB_FLOAT, 15, 2, "9");
        INTERMEDIATE_VARIABLES.addchild(INTERMEDIATE_VARIABLES_BOOK_ROYALTY);
        INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS= new DspFieldData("INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        INTERMEDIATE_VARIABLES.addchild(INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS);
        INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES= new DspFieldData("INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES", DspDataTypes.CB_FLOAT, 15, 2, "9");
        INTERMEDIATE_VARIABLES.addchild(INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES);
        INTERMEDIATE_VARIABLES_AGENT_PAYMENT= new DspFieldData("INTERMEDIATE_VARIABLES_AGENT_PAYMENT", DspDataTypes.CB_FLOAT, 15, 2, "9");
        INTERMEDIATE_VARIABLES.addchild(INTERMEDIATE_VARIABLES_AGENT_PAYMENT);
        INTERMEDIATE_VARIABLES_PREV_AUTHOR= new DspFieldData("INTERMEDIATE_VARIABLES_PREV_AUTHOR", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        INTERMEDIATE_VARIABLES.addchild(INTERMEDIATE_VARIABLES_PREV_AUTHOR);
        INTERMEDIATE_VARIABLES_PREV_AGENT= new DspFieldData("INTERMEDIATE_VARIABLES_PREV_AGENT", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        INTERMEDIATE_VARIABLES.addchild(INTERMEDIATE_VARIABLES_PREV_AGENT);
        EOF_FLAGS= new DspFieldData("EOF_FLAGS", DspDataTypes.CB_NULL, 0, 0, " ");
        EOF_FLAGS_FILLER= new DspFieldData("EOF_FLAGS_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        EOF_FLAGS.addchild(EOF_FLAGS_FILLER);
        EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE= new DspFieldData("EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        EOF_FLAGS_FILLER.addchild(EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE);
        EOF_FLAGS_FILLER= new DspFieldData("EOF_FLAGS_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        EOF_FLAGS.addchild(EOF_FLAGS_FILLER);
        EOF_FLAGS_FILLER_END_OF_BOOK_FILE= new DspFieldData("EOF_FLAGS_FILLER_END_OF_BOOK_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        EOF_FLAGS_FILLER.addchild(EOF_FLAGS_FILLER_END_OF_BOOK_FILE);
        EOF_FLAGS_FILLER_NOT_END_OF_BOOK_FILE= new DspFieldData("EOF_FLAGS_FILLER_NOT_END_OF_BOOK_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        EOF_FLAGS_FILLER.addchild(EOF_FLAGS_FILLER_NOT_END_OF_BOOK_FILE);
        REPORT_LINES= new DspFieldData("REPORT_LINES", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES_REPORT_HEADER= new DspFieldData("REPORT_LINES_REPORT_HEADER", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES.addchild(REPORT_LINES_REPORT_HEADER);
        REPORT_LINES_REPORT_HEADER_FILLER= new DspFieldData("REPORT_LINES_REPORT_HEADER_FILLER", DspDataTypes.CB_CHRPTR, 37, 0, "X(37)");
        REPORT_LINES_REPORT_HEADER.addchild(REPORT_LINES_REPORT_HEADER_FILLER);
        REPORT_LINES_REPORT_HEADER_FILLER= new DspFieldData("REPORT_LINES_REPORT_HEADER_FILLER", DspDataTypes.CB_CHRPTR, 24, 0, "X(24)");
        REPORT_LINES_REPORT_HEADER.addchild(REPORT_LINES_REPORT_HEADER_FILLER);
        REPORT_LINES_UNDER_LINE= new DspFieldData("REPORT_LINES_UNDER_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES.addchild(REPORT_LINES_UNDER_LINE);
        REPORT_LINES_UNDER_LINE_FILLER= new DspFieldData("REPORT_LINES_UNDER_LINE_FILLER", DspDataTypes.CB_CHRPTR, 36, 0, "X(36)");
        REPORT_LINES_UNDER_LINE.addchild(REPORT_LINES_UNDER_LINE_FILLER);
        REPORT_LINES_UNDER_LINE_FILLER= new DspFieldData("REPORT_LINES_UNDER_LINE_FILLER", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        REPORT_LINES_UNDER_LINE.addchild(REPORT_LINES_UNDER_LINE_FILLER);
        REPORT_LINES_FIELD_HEADERS= new DspFieldData("REPORT_LINES_FIELD_HEADERS", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES.addchild(REPORT_LINES_FIELD_HEADERS);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 21, 0, "X(21)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 16, 0, "X(16)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_FIELD_HEADERS_FILLER= new DspFieldData("REPORT_LINES_FIELD_HEADERS_FILLER", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        REPORT_LINES_FIELD_HEADERS.addchild(REPORT_LINES_FIELD_HEADERS_FILLER);
        REPORT_LINES_BOOK_LINE= new DspFieldData("REPORT_LINES_BOOK_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES.addchild(REPORT_LINES_BOOK_LINE);
        REPORT_LINES_BOOK_LINE_AGENT_NAME_PRN= new DspFieldData("REPORT_LINES_BOOK_LINE_AGENT_NAME_PRN", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        REPORT_LINES_BOOK_LINE.addchild(REPORT_LINES_BOOK_LINE_AGENT_NAME_PRN);
        REPORT_LINES_BOOK_LINE_AUTHOR_NAME_PRN= new DspFieldData("REPORT_LINES_BOOK_LINE_AUTHOR_NAME_PRN", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        REPORT_LINES_BOOK_LINE.addchild(REPORT_LINES_BOOK_LINE_AUTHOR_NAME_PRN);
        REPORT_LINES_BOOK_LINE_BOOK_NAME_PRN= new DspFieldData("REPORT_LINES_BOOK_LINE_BOOK_NAME_PRN", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        REPORT_LINES_BOOK_LINE.addchild(REPORT_LINES_BOOK_LINE_BOOK_NAME_PRN);
        REPORT_LINES_BOOK_LINE_BOOK_QTR_BORROWS_PRN= new DspFieldData("REPORT_LINES_BOOK_LINE_BOOK_QTR_BORROWS_PRN", DspDataTypes.CB_FLOAT, 15, 0, "B");
        REPORT_LINES_BOOK_LINE.addchild(REPORT_LINES_BOOK_LINE_BOOK_QTR_BORROWS_PRN);
        REPORT_LINES_BOOK_LINE_BOOK_ROYALTY_PRN= new DspFieldData("REPORT_LINES_BOOK_LINE_BOOK_ROYALTY_PRN", DspDataTypes.CB_FLOAT, 25, 0, "B");
        REPORT_LINES_BOOK_LINE.addchild(REPORT_LINES_BOOK_LINE_BOOK_ROYALTY_PRN);
        REPORT_LINES_AUTHOR_LINES= new DspFieldData("REPORT_LINES_AUTHOR_LINES", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES.addchild(REPORT_LINES_AUTHOR_LINES);
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES_AUTHOR_LINES.addchild(REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE);
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER", DspDataTypes.CB_CHRPTR, 54, 0, "X(54)");
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE.addchild(REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER);
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER", DspDataTypes.CB_CHRPTR, 36, 0, "X(36)");
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE.addchild(REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_FILLER);
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_QTR_BORROWS_PRN= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_QTR_BORROWS_PRN", DspDataTypes.CB_FLOAT, 25, 0, "B");
        REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE.addchild(REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_QTR_BORROWS_PRN);
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES_AUTHOR_LINES.addchild(REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE);
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER", DspDataTypes.CB_CHRPTR, 54, 0, "X(54)");
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE.addchild(REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER);
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER", DspDataTypes.CB_CHRPTR, 36, 0, "X(36)");
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE.addchild(REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_FILLER);
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_QTR_ROYALTIES_PRN= new DspFieldData("REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_QTR_ROYALTIES_PRN", DspDataTypes.CB_FLOAT, 35, 0, "B");
        REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE.addchild(REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_QTR_ROYALTIES_PRN);
        REPORT_LINES_AGENT_LINE= new DspFieldData("REPORT_LINES_AGENT_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        REPORT_LINES.addchild(REPORT_LINES_AGENT_LINE);
        REPORT_LINES_AGENT_LINE_FILLER= new DspFieldData("REPORT_LINES_AGENT_LINE_FILLER", DspDataTypes.CB_CHRPTR, 55, 0, "X(55)");
        REPORT_LINES_AGENT_LINE.addchild(REPORT_LINES_AGENT_LINE_FILLER);
        REPORT_LINES_AGENT_LINE_FILLER= new DspFieldData("REPORT_LINES_AGENT_LINE_FILLER", DspDataTypes.CB_CHRPTR, 33, 0, "X(33)");
        REPORT_LINES_AGENT_LINE.addchild(REPORT_LINES_AGENT_LINE_FILLER);
        REPORT_LINES_AGENT_LINE_AGENT_ROYALTIES_PRN= new DspFieldData("REPORT_LINES_AGENT_LINE_AGENT_ROYALTIES_PRN", DspDataTypes.CB_FLOAT, 35, 0, "B");
        REPORT_LINES_AGENT_LINE.addchild(REPORT_LINES_AGENT_LINE_AGENT_ROYALTIES_PRN);
    }

    void perform() {
        CJ10_BEGIN();
        CJ20_PROCESS_AGENTS();
        CJ30_PROCESS_AUTHORS();
        CJ40_PROCESS_BOOKS();
        CJ50_PROCESS_ONE_BOOK();
    }
    public void CJ10_BEGIN() {
        try {
            BufferedReader AUTHOR_FILEbr = AUTHOR_FILE_FO.getReader();
            BOOK_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
            AUTHOR_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
            PRINT_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Move statement
            PRINT_LINE_FC.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Move statement
            PRINT_LINE_FC.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Move statement
            AUTHOR_REC_FB_AGENT_NAME_FB.valueStr = DspConstants.SPACES;
            // Start statement
            StartOptions startopts0 = new StartOptions();
            startopts0.type = 1;
            startopts0.op = 1;
            startopts0.keyValue = AUTHOR_REC_FB_AGENT_NAME_FB.valueStr;
            startopts0.withsize = 1;
            startopts0.withValue = NULL;
            startopts0.isreverse = 0;
            AUTHOR_FILE_FO.setStartOptions(startopts0);
            // Read statement
            int i0 = AUTHOR_FILE_DI.read(AUTHOR_FILEbr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((EOF_FLAGS_FILLER == EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE))) {
                // from para to para. : (XXX: 301-YTI)
                CJ20_PROCESS_AGENTS();
            }
            BOOK_FILE_FO.close();
            AUTHOR_FILE_FO.close();
            PRINT_FILE_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void CJ20_PROCESS_AGENTS() {
        try {
            // Move statement
            REPORT_LINES_BOOK_LINE_AGENT_NAME_PRN.valueStr = AUTHOR_REC_FB_AGENT_NAME_FB.valueStr;
            INTERMEDIATE_VARIABLES_PREV_AGENT.valueStr = AUTHOR_REC_FB_AGENT_NAME_FB.valueStr;
            // Move statement
            INTERMEDIATE_VARIABLES_AGENT_PAYMENT.doubleValue = DspConstants.ZEROS;
            // Perform statement
            while ( !((EOF_FLAGS_FILLER == EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE) || (AUTHOR_REC_FB_AGENT_NAME_FB.valueStr != INTERMEDIATE_VARIABLES_PREV_AGENT.valueStr))) {
                // from para to para. : (XXX: 301-YTI)
                CJ30_PROCESS_AUTHORS();
            }
            // Move statement
            REPORT_LINES_AGENT_LINE_AGENT_ROYALTIES_PRN.doubleValue = INTERMEDIATE_VARIABLES_AGENT_PAYMENT.doubleValue;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Move statement
            PRINT_LINE_FC.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void CJ30_PROCESS_AUTHORS() {
        try {
            BufferedReader AUTHOR_FILEbr = AUTHOR_FILE_FO.getReader();
            // Move statement
            INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS.doubleValue = DspConstants.ZEROS;
            INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES.doubleValue = DspConstants.ZEROS;
            // Move statement
            BOOK_REC_FA_AUTHOR_NUMBER_FA.doubleValue = AUTHOR_REC_FB_AUTHOR_NUM_FB.doubleValue;
            INTERMEDIATE_VARIABLES_PREV_AUTHOR.doubleValue = AUTHOR_REC_FB_AUTHOR_NUM_FB.doubleValue;
            // Display statement
            System.out.printf("%s%s\n", "AUTHOR NUMBER ", BOOK_REC_FA_AUTHOR_NUMBER_FA.doubleValue);
            // Move statement
            REPORT_LINES_BOOK_LINE_AUTHOR_NAME_PRN.valueStr = AUTHOR_REC_FB_AUTHOR_NAME_FB.valueStr;
            // Read statement
            BOOK_FILE_DI.readRandom((DspDataItem)BOOK_FILE_DI, "BOOK_FILE", "BOOK_REC_FA_AUTHOR_NUMBER_FA", 0, 0);
            // Display statement
            System.out.printf("%s%s\n", "BOOK RECORD IN 20-PROCESS-AGENTS ", BOOK_REC_FA.valueStr);
            // Perform statement
            while ( !((EOF_FLAGS_FILLER == EOF_FLAGS_FILLER_END_OF_BOOK_FILE) || (BOOK_REC_FA_AUTHOR_NUMBER_FA.doubleValue != INTERMEDIATE_VARIABLES_PREV_AUTHOR.doubleValue))) {
                // from para to para. : (XXX: 301-YTI)
                CJ40_PROCESS_BOOKS();
            }
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            EOF_FLAGS_FILLER_NOT_END_OF_BOOK_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            // Move statement
            REPORT_LINES_AUTHOR_LINES_QTR_BORROWS_LINE_QTR_BORROWS_PRN.doubleValue = INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS.doubleValue;
            // Move statement
            REPORT_LINES_AUTHOR_LINES_QTR_ROYALTIES_LINE_QTR_ROYALTIES_PRN.doubleValue = INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES.doubleValue;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Move statement
            PRINT_LINE_FC.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Read statement
            int i2 = AUTHOR_FILE_DI.read(AUTHOR_FILEbr);
            if(i2 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                EOF_FLAGS_FILLER_END_OF_AUTHOR_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void CJ40_PROCESS_BOOKS() {
        BufferedReader BOOK_FILEbr = BOOK_FILE_FO.getReader();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        CJ50_PROCESS_ONE_BOOK();
        // Read statement
        int i3 = BOOK_FILE_DI.read(BOOK_FILEbr);
        if(i3 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            EOF_FLAGS_FILLER_END_OF_BOOK_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Move statement
        REPORT_LINES_BOOK_LINE_AUTHOR_NAME_PRN.valueStr = DspConstants.SPACES;
        REPORT_LINES_BOOK_LINE_AGENT_NAME_PRN.valueStr = DspConstants.SPACES;
    }
    public void CJ50_PROCESS_ONE_BOOK() {
        try {
            // Multiply statement
            INTERMEDIATE_VARIABLES_BOOK_ROYALTY.doubleValue = BOOK_REC_FA_QTR_BORROWINGS_FA.doubleValue * BOOK_REC_FA_ROYALTY_RATE_FA.doubleValue;
            // Add statement
            INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS.doubleValue = INTERMEDIATE_VARIABLES_QTR_AUTHOR_BORROWS.doubleValue + BOOK_REC_FA_QTR_BORROWINGS_FA.doubleValue;
            // Add statement
            INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES.doubleValue = INTERMEDIATE_VARIABLES_AUTHOR_ROYALTIES.doubleValue + INTERMEDIATE_VARIABLES_BOOK_ROYALTY.doubleValue;
            INTERMEDIATE_VARIABLES_AGENT_PAYMENT.doubleValue = INTERMEDIATE_VARIABLES_AGENT_PAYMENT.doubleValue + INTERMEDIATE_VARIABLES_BOOK_ROYALTY.doubleValue;
            // Move statement
            REPORT_LINES_BOOK_LINE_BOOK_NAME_PRN.valueStr = BOOK_REC_FA_BOOK_NAME_FA.valueStr;
            // Move statement
            REPORT_LINES_BOOK_LINE_BOOK_QTR_BORROWS_PRN.doubleValue = BOOK_REC_FA_QTR_BORROWINGS_FA.doubleValue;
            // Move statement
            REPORT_LINES_BOOK_LINE_BOOK_ROYALTY_PRN.doubleValue = INTERMEDIATE_VARIABLES_BOOK_ROYALTY.doubleValue;
            // Write statement
            BufferedWriter BOOK_FILEbw = BOOK_FILE_FO.getWriter();
            PRINT_LINE_FC.write(BOOK_FILEbw);
            // Move statement
            BOOK_REC_FA_QTR_BORROWINGS_FA.doubleValue = DspConstants.ZEROS;
            // Rewrite statement
            CobUtil.rewrite(BOOK_FILE_FO, BOOK_REC_FA, null);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
