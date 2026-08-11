import java.io.*;
import fileio.*;

class ACME99 extends Object{
    DspFileObject ORDER_FILE_FO;
    DspFileObject STOCK_FILE_FO;
    DspFileObject MANF_FILE_FO;
    ORDER_FILEDataItem ORDER_FILE_DI;
    DspFieldData ORDER_REC_FA;
    DspFieldData ORDER_REC_FA_ITEM_DESC_FA;
    DspFieldData ORDER_REC_FA_MANF_NAME_FA;
    DspFieldData ORDER_REC_FA_QTY_REQUIRED_FA;
    DspFieldData ORDER_REC_FA_COST_OF_ITEMS_FA;
    DspFieldData ORDER_REC_FA_POSTAGE_FA;
    STOCK_FILEDataItem STOCK_FILE_DI;
    DspFieldData STOCK_REC_FB;
    DspFieldData STOCK_REC_FB_STOCK_NUM_FB;
    DspFieldData STOCK_REC_FB_MANF_CODE_FB;
    DspFieldData STOCK_REC_FB_ITEM_DESC_FB;
    DspFieldData STOCK_REC_FB_QTY_IN_STOCK_FB;
    DspFieldData STOCK_REC_FB_REORDER_LEVEL_FB;
    DspFieldData STOCK_REC_FB_REORDER_QTY_FB;
    DspFieldData STOCK_REC_FB_ITEM_COST_FB;
    DspFieldData STOCK_REC_FB_ITEM_WEIGHT_FB;
    DspFieldData STOCK_REC_FB_ON_ORDER_FB;
    DspFieldData STOCK_REC_FB_ON_ORDER_FB_NOT_ON_ORDER;
    DspFieldData STOCK_REC_FB_ON_ORDER_FB_ON_ORDER;
    MANF_FILEDataItem MANF_FILE_DI;
    DspFieldData MANF_REC_FC;
    DspFieldData MANF_REC_FC_MANF_CODE_FC;
    DspFieldData MANF_REC_FC_MANF_NAME_FC;
    DspFieldData MANF_REC_FC_MANF_ADDRESS_FC;
    DspFieldData CALL_ITEMS_WA;
    DspFieldData CALL_ITEMS_WA_POST_CHARGE_WA;
    DspFieldData CALL_ITEMS_WA_POST_NUM_WA;
    DspFieldData FILE_DATA_WB;
    DspFieldData FILE_DATA_WB_STOCK_REC_POINTER_WB;
    DspFieldData FILE_DATA_WB_STOCK_STATUS_WB;
    DspFieldData FILE_DATA_WB_MANF_STATUS_WB;
    DspFieldData FILE_DATA_WB_FILLER;
    DspFieldData FILE_DATA_WB_FILLER_END_OF_FILE;
    DspFieldData UNSTRING_DATA_WC;
    DspFieldData UNSTRING_DATA_WC_UNSTRING_POINTER_WC;
    DspFieldData UNSTRING_DATA_WC_UNSTRING_POINTER_WC_END_OF_ADDRESS;
    DspFieldData UNSTRING_DATA_WC_HOLD_STRING_WC;
    DspFieldData UNSTRING_DATA_WC_COUNTY_WC;
    DspFieldData UNSTRING_DATA_WC_COUNTY_WC_NORTHERN_COUNTY;
    DspFieldData UNSTRING_DATA_WC_COUNTRY_WC;
    DspFieldData UNSTRING_DATA_WC_COUNTRY_WC_EEC_COUNTRY;
    DspFieldData UNSTRING_DATA_WC_COUNTRY_WC_IRELAND;
    DspFieldData UNSTRING_DATA_WC_COUNTRY_FLAGS_WC;
    DspFieldData UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC;
    DspFieldData UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC;
    DspFieldData POSTAGE_DATA_WD;
    DspFieldData POSTAGE_DATA_WD_TOTAL_WEIGHT_WD;
    DspFieldData POSTAGE_DATA_WD_TOTAL_WEIGHT_WD_OVER_WEIGHT;

    ACME99(){
        ORDER_FILE_FO = new DspFileObject("ORDERS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        STOCK_FILE_FO = new DspFileObject("STOCK.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        MANF_FILE_FO = new DspFileObject("MANF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        ORDER_REC_FA= new DspFieldData("ORDER_REC_FA", DspDataTypes.CB_NULL, 0, 0, " ");
        ORDER_REC_FA_ITEM_DESC_FA= new DspFieldData("ORDER_REC_FA_ITEM_DESC_FA", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        ORDER_REC_FA.addchild(ORDER_REC_FA_ITEM_DESC_FA);
        ORDER_REC_FA_MANF_NAME_FA= new DspFieldData("ORDER_REC_FA_MANF_NAME_FA", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        ORDER_REC_FA.addchild(ORDER_REC_FA_MANF_NAME_FA);
        ORDER_REC_FA_QTY_REQUIRED_FA= new DspFieldData("ORDER_REC_FA_QTY_REQUIRED_FA", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        ORDER_REC_FA.addchild(ORDER_REC_FA_QTY_REQUIRED_FA);
        ORDER_REC_FA_COST_OF_ITEMS_FA= new DspFieldData("ORDER_REC_FA_COST_OF_ITEMS_FA", DspDataTypes.CB_FLOAT, 15, 2, "9");
        ORDER_REC_FA.addchild(ORDER_REC_FA_COST_OF_ITEMS_FA);
        ORDER_REC_FA_POSTAGE_FA= new DspFieldData("ORDER_REC_FA_POSTAGE_FA", DspDataTypes.CB_FLOAT, 15, 2, "9");
        ORDER_REC_FA.addchild(ORDER_REC_FA_POSTAGE_FA);
        STOCK_REC_FB= new DspFieldData("STOCK_REC_FB", DspDataTypes.CB_NULL, 0, 0, " ");
        STOCK_REC_FB_STOCK_NUM_FB= new DspFieldData("STOCK_REC_FB_STOCK_NUM_FB", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_STOCK_NUM_FB);
        STOCK_REC_FB_MANF_CODE_FB= new DspFieldData("STOCK_REC_FB_MANF_CODE_FB", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_MANF_CODE_FB);
        STOCK_REC_FB_ITEM_DESC_FB= new DspFieldData("STOCK_REC_FB_ITEM_DESC_FB", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_ITEM_DESC_FB);
        STOCK_REC_FB_QTY_IN_STOCK_FB= new DspFieldData("STOCK_REC_FB_QTY_IN_STOCK_FB", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_QTY_IN_STOCK_FB);
        STOCK_REC_FB_REORDER_LEVEL_FB= new DspFieldData("STOCK_REC_FB_REORDER_LEVEL_FB", DspDataTypes.CB_FLOAT, 3, 0, "999");
        STOCK_REC_FB.addchild(STOCK_REC_FB_REORDER_LEVEL_FB);
        STOCK_REC_FB_REORDER_QTY_FB= new DspFieldData("STOCK_REC_FB_REORDER_QTY_FB", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_REORDER_QTY_FB);
        STOCK_REC_FB_ITEM_COST_FB= new DspFieldData("STOCK_REC_FB_ITEM_COST_FB", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_ITEM_COST_FB);
        STOCK_REC_FB_ITEM_WEIGHT_FB= new DspFieldData("STOCK_REC_FB_ITEM_WEIGHT_FB", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        STOCK_REC_FB.addchild(STOCK_REC_FB_ITEM_WEIGHT_FB);
        STOCK_REC_FB_ON_ORDER_FB= new DspFieldData("STOCK_REC_FB_ON_ORDER_FB", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        STOCK_REC_FB.addchild(STOCK_REC_FB_ON_ORDER_FB);
        STOCK_REC_FB_ON_ORDER_FB_NOT_ON_ORDER= new DspFieldData("STOCK_REC_FB_ON_ORDER_FB_NOT_ON_ORDER", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        STOCK_REC_FB_ON_ORDER_FB.addchild(STOCK_REC_FB_ON_ORDER_FB_NOT_ON_ORDER);
        STOCK_REC_FB_ON_ORDER_FB_ON_ORDER= new DspFieldData("STOCK_REC_FB_ON_ORDER_FB_ON_ORDER", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        STOCK_REC_FB_ON_ORDER_FB.addchild(STOCK_REC_FB_ON_ORDER_FB_ON_ORDER);
        MANF_REC_FC= new DspFieldData("MANF_REC_FC", DspDataTypes.CB_NULL, 0, 0, " ");
        MANF_REC_FC_MANF_CODE_FC= new DspFieldData("MANF_REC_FC_MANF_CODE_FC", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        MANF_REC_FC.addchild(MANF_REC_FC_MANF_CODE_FC);
        MANF_REC_FC_MANF_NAME_FC= new DspFieldData("MANF_REC_FC_MANF_NAME_FC", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        MANF_REC_FC.addchild(MANF_REC_FC_MANF_NAME_FC);
        MANF_REC_FC_MANF_ADDRESS_FC= new DspFieldData("MANF_REC_FC_MANF_ADDRESS_FC", DspDataTypes.CB_CHRPTR, 70, 0, "X(70)");
        MANF_REC_FC.addchild(MANF_REC_FC_MANF_ADDRESS_FC);
        CALL_ITEMS_WA= new DspFieldData("CALL_ITEMS_WA", DspDataTypes.CB_NULL, 0, 0, " ");
        CALL_ITEMS_WA_POST_CHARGE_WA= new DspFieldData("CALL_ITEMS_WA_POST_CHARGE_WA", DspDataTypes.CB_FLOAT, 15, 2, "9");
        CALL_ITEMS_WA.addchild(CALL_ITEMS_WA_POST_CHARGE_WA);
        CALL_ITEMS_WA_POST_NUM_WA= new DspFieldData("CALL_ITEMS_WA_POST_NUM_WA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CALL_ITEMS_WA.addchild(CALL_ITEMS_WA_POST_NUM_WA);
        FILE_DATA_WB= new DspFieldData("FILE_DATA_WB", DspDataTypes.CB_NULL, 0, 0, " ");
        FILE_DATA_WB_STOCK_REC_POINTER_WB= new DspFieldData("FILE_DATA_WB_STOCK_REC_POINTER_WB", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        FILE_DATA_WB.addchild(FILE_DATA_WB_STOCK_REC_POINTER_WB);
        FILE_DATA_WB_STOCK_STATUS_WB= new DspFieldData("FILE_DATA_WB_STOCK_STATUS_WB", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        FILE_DATA_WB.addchild(FILE_DATA_WB_STOCK_STATUS_WB);
        FILE_DATA_WB_MANF_STATUS_WB= new DspFieldData("FILE_DATA_WB_MANF_STATUS_WB", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        FILE_DATA_WB.addchild(FILE_DATA_WB_MANF_STATUS_WB);
        FILE_DATA_WB_FILLER= new DspFieldData("FILE_DATA_WB_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FILE_DATA_WB.addchild(FILE_DATA_WB_FILLER);
        FILE_DATA_WB_FILLER_END_OF_FILE= new DspFieldData("FILE_DATA_WB_FILLER_END_OF_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        FILE_DATA_WB_FILLER.addchild(FILE_DATA_WB_FILLER_END_OF_FILE);
        UNSTRING_DATA_WC= new DspFieldData("UNSTRING_DATA_WC", DspDataTypes.CB_NULL, 0, 0, " ");
        UNSTRING_DATA_WC_UNSTRING_POINTER_WC= new DspFieldData("UNSTRING_DATA_WC_UNSTRING_POINTER_WC", DspDataTypes.CB_FLOAT, 2, 0, "99");
        UNSTRING_DATA_WC.addchild(UNSTRING_DATA_WC_UNSTRING_POINTER_WC);
        UNSTRING_DATA_WC_UNSTRING_POINTER_WC_END_OF_ADDRESS= new DspFieldData("UNSTRING_DATA_WC_UNSTRING_POINTER_WC_END_OF_ADDRESS", DspDataTypes.CB_INT, 0, 0, " ");
        UNSTRING_DATA_WC_UNSTRING_POINTER_WC.addchild(UNSTRING_DATA_WC_UNSTRING_POINTER_WC_END_OF_ADDRESS);
        UNSTRING_DATA_WC_HOLD_STRING_WC= new DspFieldData("UNSTRING_DATA_WC_HOLD_STRING_WC", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        UNSTRING_DATA_WC.addchild(UNSTRING_DATA_WC_HOLD_STRING_WC);
        UNSTRING_DATA_WC_COUNTY_WC= new DspFieldData("UNSTRING_DATA_WC_COUNTY_WC", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        UNSTRING_DATA_WC.addchild(UNSTRING_DATA_WC_COUNTY_WC);
        UNSTRING_DATA_WC_COUNTY_WC_NORTHERN_COUNTY= new DspFieldData("UNSTRING_DATA_WC_COUNTY_WC_NORTHERN_COUNTY", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        UNSTRING_DATA_WC_COUNTY_WC.addchild(UNSTRING_DATA_WC_COUNTY_WC_NORTHERN_COUNTY);
        UNSTRING_DATA_WC_COUNTRY_WC= new DspFieldData("UNSTRING_DATA_WC_COUNTRY_WC", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        UNSTRING_DATA_WC.addchild(UNSTRING_DATA_WC_COUNTRY_WC);
        UNSTRING_DATA_WC_COUNTRY_WC_EEC_COUNTRY= new DspFieldData("UNSTRING_DATA_WC_COUNTRY_WC_EEC_COUNTRY", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        UNSTRING_DATA_WC_COUNTRY_WC.addchild(UNSTRING_DATA_WC_COUNTRY_WC_EEC_COUNTRY);
        UNSTRING_DATA_WC_COUNTRY_WC_IRELAND= new DspFieldData("UNSTRING_DATA_WC_COUNTRY_WC_IRELAND", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        UNSTRING_DATA_WC_COUNTRY_WC.addchild(UNSTRING_DATA_WC_COUNTRY_WC_IRELAND);
        UNSTRING_DATA_WC_COUNTRY_FLAGS_WC= new DspFieldData("UNSTRING_DATA_WC_COUNTRY_FLAGS_WC", DspDataTypes.CB_FLOAT, 1, 0, "9");
        UNSTRING_DATA_WC.addchild(UNSTRING_DATA_WC_COUNTRY_FLAGS_WC);
        UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC= new DspFieldData("UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC", DspDataTypes.CB_INT, 0, 0, " ");
        UNSTRING_DATA_WC_COUNTRY_FLAGS_WC.addchild(UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC);
        UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC= new DspFieldData("UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC", DspDataTypes.CB_INT, 0, 0, " ");
        UNSTRING_DATA_WC_COUNTRY_FLAGS_WC.addchild(UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC);
        POSTAGE_DATA_WD= new DspFieldData("POSTAGE_DATA_WD", DspDataTypes.CB_NULL, 0, 0, " ");
        POSTAGE_DATA_WD_TOTAL_WEIGHT_WD= new DspFieldData("POSTAGE_DATA_WD_TOTAL_WEIGHT_WD", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        POSTAGE_DATA_WD.addchild(POSTAGE_DATA_WD_TOTAL_WEIGHT_WD);
        POSTAGE_DATA_WD_TOTAL_WEIGHT_WD_OVER_WEIGHT= new DspFieldData("POSTAGE_DATA_WD_TOTAL_WEIGHT_WD_OVER_WEIGHT", DspDataTypes.CB_INT, 0, 0, " ");
        POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.addchild(POSTAGE_DATA_WD_TOTAL_WEIGHT_WD_OVER_WEIGHT);
    }

    void perform() {
        CREATE_REORDER_FILE();
        CREATE_REORDER_RECORD();
        GET_POSTAGE();
        UPDATE_STOCK_RECORD();
        EXTRACT_ADDRESS_ITEMS();
    }
    public void CREATE_REORDER_FILE() {
        BufferedReader STOCK_FILEbr = STOCK_FILE_FO.getReader();
        STOCK_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
        MANF_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        ORDER_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = STOCK_FILE_DI.read(STOCK_FILEbr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FILE_DATA_WB_FILLER_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((FILE_DATA_WB_FILLER == FILE_DATA_WB_FILLER_END_OF_FILE))) {
            // If-Else statement
            if((STOCK_REC_FB_QTY_IN_STOCK_FB.doubleValue <= STOCK_REC_FB_REORDER_LEVEL_FB.doubleValue) && ((STOCK_REC_FB_ON_ORDER_FB == STOCK_REC_FB_ON_ORDER_FB_NOT_ON_ORDER))) {
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                CREATE_REORDER_RECORD();
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                UPDATE_STOCK_RECORD();
            } 
            // Read statement
            int i1 = STOCK_FILE_DI.read(STOCK_FILEbr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                FILE_DATA_WB_FILLER_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        STOCK_FILE_FO.close();
        MANF_FILE_FO.close();
        ORDER_FILE_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void CREATE_REORDER_RECORD() {
        try {
            // Move statement
            MANF_REC_FC_MANF_CODE_FC.valueStr = STOCK_REC_FB_MANF_CODE_FB.valueStr;
            // Read statement
            MANF_FILE_DI.readRandom((DspDataItem)MANF_FILE_DI, "MANF_FILE", "MANF_REC_FC_MANF_CODE_FC", 0, 0);
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            EXTRACT_ADDRESS_ITEMS();
            // Move statement
            ORDER_REC_FA_POSTAGE_FA.doubleValue = DspConstants.ZEROS;
            ORDER_REC_FA_COST_OF_ITEMS_FA.doubleValue = DspConstants.ZEROS;
            // If-Else statement
            if((UNSTRING_DATA_WC_COUNTRY_WC == UNSTRING_DATA_WC_COUNTRY_WC_EEC_COUNTRY)) {
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                GET_POSTAGE();
                // Multiply statement
                ORDER_REC_FA_COST_OF_ITEMS_FA.doubleValue = STOCK_REC_FB_ITEM_COST_FB.doubleValue * STOCK_REC_FB_REORDER_QTY_FB.doubleValue;
                // Move statement
                ORDER_REC_FA_POSTAGE_FA.doubleValue = CALL_ITEMS_WA_POST_CHARGE_WA.doubleValue;
            } 
            // Move statement
            ORDER_REC_FA_ITEM_DESC_FA.valueStr = STOCK_REC_FB_ITEM_DESC_FB.valueStr;
            // Move statement
            ORDER_REC_FA_MANF_NAME_FA.valueStr = MANF_REC_FC_MANF_NAME_FC.valueStr;
            // Move statement
            ORDER_REC_FA_QTY_REQUIRED_FA.doubleValue = STOCK_REC_FB_REORDER_QTY_FB.doubleValue;
            // Write statement
            BufferedWriter ORDER_FILEbw = ORDER_FILE_FO.getWriter();
            ORDER_REC_FA.write(ORDER_FILEbw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GET_POSTAGE() {
        // If-Else statement
        if((UNSTRING_DATA_WC_COUNTRY_WC == UNSTRING_DATA_WC_COUNTRY_WC_IRELAND) && (!(UNSTRING_DATA_WC_COUNTY_WC == UNSTRING_DATA_WC_COUNTY_WC_NORTHERN_COUNTY))) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        } 
        else {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        } 
        // Multiply statement
        POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue = STOCK_REC_FB_ITEM_WEIGHT_FB.doubleValue * STOCK_REC_FB_REORDER_QTY_FB.doubleValue;
        // Evaluate statement
        if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 1) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 500))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.TRUE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.FALSE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 1;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 1) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 500))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.FALSE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.TRUE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 2;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 501) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 1000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.TRUE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.FALSE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 3;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 501) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 1000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.FALSE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.TRUE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 4;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 1001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 3000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.TRUE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.FALSE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 5;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 1001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 3000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.FALSE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.TRUE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 6;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 3001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 5000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.TRUE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.FALSE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 7;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 3001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 5000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.FALSE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.TRUE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 8;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 5001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 10000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.TRUE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.FALSE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 9;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 5001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 10000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.FALSE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.TRUE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 10;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 10001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 50000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.TRUE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.FALSE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 11;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 10001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 50000))
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_REPUBLIC.intValue == DspConstants.FALSE)
             && (UNSTRING_DATA_WC_COUNTRY_FLAGS_WC_OTHER_EEC.intValue == DspConstants.TRUE)
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_NUM_WA.doubleValue = 12;
            }
        else if(
            (( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue >= 50001) && ( POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue <= 99999))
             &&  true /* ANY : (XXX: 119-YTI): may be ignored */
             &&  true /* ANY : (XXX: 119-YTI): may be ignored */
            ) {
                // Move statement
                CALL_ITEMS_WA_POST_CHARGE_WA.doubleValue = DspConstants.ZEROS;
            }
        else {
            // Display statement
            System.out.printf("%s%s%s%s\n", "EVALUATE WRONG:- WEIGHT =  ", POSTAGE_DATA_WD_TOTAL_WEIGHT_WD.doubleValue, " COUNTRY FLAG = ", UNSTRING_DATA_WC_COUNTRY_FLAGS_WC.doubleValue);
        }
        // If-Else statement
        if(!(POSTAGE_DATA_WD_TOTAL_WEIGHT_WD == POSTAGE_DATA_WD_TOTAL_WEIGHT_WD_OVER_WEIGHT)) {
            // Call statement
            POSTAGE_RATE prg0 = new POSTAGE_RATE();
            CallParam p0 = new CallParam(CALL_ITEMS_WA_POST_NUM_WA, true);
            prg0.addParam(p0);
            CallParam p1 = new CallParam(CALL_ITEMS_WA_POST_CHARGE_WA, false);
            prg0.addParam(p1);
            prg0.run();
        } 
    }
    public void UPDATE_STOCK_RECORD() {
        // Move statement
        STOCK_REC_FB_ON_ORDER_FB.valueStr = "Y";
        // Rewrite statement
        CobUtil.rewrite(ORDER_FILE_FO, STOCK_REC_FB, null);
    }
    public void EXTRACT_ADDRESS_ITEMS() {
        // Move statement
        UNSTRING_DATA_WC_UNSTRING_POINTER_WC.doubleValue = 1;
        // Perform statement
        while ( !((UNSTRING_DATA_WC_UNSTRING_POINTER_WC == UNSTRING_DATA_WC_UNSTRING_POINTER_WC_END_OF_ADDRESS))) {
            // Move statement
            UNSTRING_DATA_WC_COUNTY_WC.valueStr = UNSTRING_DATA_WC_HOLD_STRING_WC.valueStr;
            // UNSTRING statement. 
            java.util.Vector <Object> fields0 = new java.util.Vector <Object>();
            fields0.add(UNSTRING_DATA_WC_HOLD_STRING_WC);
            java.util.Vector<String> delims0 = new java.util.Vector<String>();
            delims0.add(new String(","));
            CobUtil.unString(MANF_REC_FC_MANF_ADDRESS_FC.valueStr, fields0, delims0, UNSTRING_DATA_WC_UNSTRING_POINTER_WC.intValue);
        }
        // Move statement
        UNSTRING_DATA_WC_COUNTRY_WC.valueStr = UNSTRING_DATA_WC_HOLD_STRING_WC.valueStr;
        // Display statement
        System.out.printf("%s%s\n", "COUNTY = ", UNSTRING_DATA_WC_COUNTY_WC.valueStr);
        // Display statement
        System.out.printf("%s%s\n", "COUNTRY = ", UNSTRING_DATA_WC_COUNTRY_WC.valueStr);
    }
}
