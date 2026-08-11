import java.io.*;
import fileio.*;

class Seq2Direct extends Object{
    DspFileObject STOCK_IN_FO;
    DspFileObject MANF_IN_FO;
    DspFileObject STOCK_FILE_FO;
    DspFileObject MANF_FILE_FO;
    STOCK_INDataItem STOCK_IN_DI;
    DspFieldData IN_STOCK_REC;
    DspFieldData IN_STOCK_REC_STOCK_NUM;
    DspFieldData IN_STOCK_REC_FILLER;
    MANF_INDataItem MANF_IN_DI;
    DspFieldData IN_MANF_REC;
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
    MANF_FILEDataItem MANF_FILE_DI;
    DspFieldData MANF_REC_FC;
    DspFieldData MANF_REC_FC_MANF_CODE_FC;
    DspFieldData MANF_REC_FC_MANF_NAME_FC;
    DspFieldData MANF_REC_FC_MANF_ADDRESS_FC;
    DspFieldData FILE_DATA_WB;
    DspFieldData FILE_DATA_WB_STOCK_REC_POINTER_WB;
    DspFieldData FILE_DATA_WB_STOCK_STATUS_WB;
    DspFieldData FILE_DATA_WB_MANF_STATUS_WB;
    DspFieldData FILE_DATA_WB_FILLER;
    DspFieldData FILE_DATA_WB_FILLER_END_OF_STOCK;
    DspFieldData FILE_DATA_WB_FILLER_END_OF_MANF;

    Seq2Direct(){
        STOCK_IN_FO = new DspFileObject("INSTK.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        MANF_IN_FO = new DspFileObject("INMANF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        STOCK_FILE_FO = new DspFileObject("STOCK.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        MANF_FILE_FO = new DspFileObject("MANF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        IN_STOCK_REC= new DspFieldData("IN_STOCK_REC", DspDataTypes.CB_NULL, 0, 0, " ");
        IN_STOCK_REC_STOCK_NUM= new DspFieldData("IN_STOCK_REC_STOCK_NUM", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        IN_STOCK_REC.addchild(IN_STOCK_REC_STOCK_NUM);
        IN_STOCK_REC_FILLER= new DspFieldData("IN_STOCK_REC_FILLER", DspDataTypes.CB_CHRPTR, 60, 0, "X(60)");
        IN_STOCK_REC.addchild(IN_STOCK_REC_FILLER);
        IN_MANF_REC= new DspFieldData("IN_MANF_REC", DspDataTypes.CB_CHRPTR, 104, 0, "X(104)");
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
        MANF_REC_FC= new DspFieldData("MANF_REC_FC", DspDataTypes.CB_NULL, 0, 0, " ");
        MANF_REC_FC_MANF_CODE_FC= new DspFieldData("MANF_REC_FC_MANF_CODE_FC", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        MANF_REC_FC.addchild(MANF_REC_FC_MANF_CODE_FC);
        MANF_REC_FC_MANF_NAME_FC= new DspFieldData("MANF_REC_FC_MANF_NAME_FC", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        MANF_REC_FC.addchild(MANF_REC_FC_MANF_NAME_FC);
        MANF_REC_FC_MANF_ADDRESS_FC= new DspFieldData("MANF_REC_FC_MANF_ADDRESS_FC", DspDataTypes.CB_CHRPTR, 70, 0, "X(70)");
        MANF_REC_FC.addchild(MANF_REC_FC_MANF_ADDRESS_FC);
        FILE_DATA_WB= new DspFieldData("FILE_DATA_WB", DspDataTypes.CB_NULL, 0, 0, " ");
        FILE_DATA_WB_STOCK_REC_POINTER_WB= new DspFieldData("FILE_DATA_WB_STOCK_REC_POINTER_WB", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        FILE_DATA_WB.addchild(FILE_DATA_WB_STOCK_REC_POINTER_WB);
        FILE_DATA_WB_STOCK_STATUS_WB= new DspFieldData("FILE_DATA_WB_STOCK_STATUS_WB", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        FILE_DATA_WB.addchild(FILE_DATA_WB_STOCK_STATUS_WB);
        FILE_DATA_WB_MANF_STATUS_WB= new DspFieldData("FILE_DATA_WB_MANF_STATUS_WB", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        FILE_DATA_WB.addchild(FILE_DATA_WB_MANF_STATUS_WB);
        FILE_DATA_WB_FILLER= new DspFieldData("FILE_DATA_WB_FILLER", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FILE_DATA_WB.addchild(FILE_DATA_WB_FILLER);
        FILE_DATA_WB_FILLER_END_OF_STOCK= new DspFieldData("FILE_DATA_WB_FILLER_END_OF_STOCK", DspDataTypes.CB_INT, 0, 0, " ");
        FILE_DATA_WB_FILLER.addchild(FILE_DATA_WB_FILLER_END_OF_STOCK);
        FILE_DATA_WB_FILLER_END_OF_MANF= new DspFieldData("FILE_DATA_WB_FILLER_END_OF_MANF", DspDataTypes.CB_INT, 0, 0, " ");
        FILE_DATA_WB_FILLER.addchild(FILE_DATA_WB_FILLER_END_OF_MANF);
    }

    void perform() {
        CREATE_REORDER_FILE();
    }
    public void CREATE_REORDER_FILE() {
        BufferedReader MANF_INbr = MANF_IN_FO.getReader();
        BufferedReader STOCK_INbr = STOCK_IN_FO.getReader();
        STOCK_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
        MANF_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
        STOCK_IN_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        MANF_IN_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = STOCK_IN_DI.read(STOCK_INbr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FILE_DATA_WB_FILLER_END_OF_STOCK.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((FILE_DATA_WB_FILLER == FILE_DATA_WB_FILLER_END_OF_STOCK))) {
            // Subtract statement
            FILE_DATA_WB_STOCK_REC_POINTER_WB.doubleValue = IN_STOCK_REC_STOCK_NUM.doubleValue - 10000;
            // Write statement
            bool i = CobUtil.write(STOCK_IN_FO, STOCK_REC_FB, IN_STOCK_REC.valueStr);
            // (XXX:802 - This is yet to be checked. if error found, report.)
            if(i == false) {
                // Display statement
                System.out.printf("%s%s\n", "STCK ERR STATUS = ", FILE_DATA_WB_STOCK_STATUS_WB.valueStr);
            }
            // Read statement
            int i1 = STOCK_IN_DI.read(STOCK_INbr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                FILE_DATA_WB_FILLER_END_OF_STOCK.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        // Read statement
        int i2 = MANF_IN_DI.read(MANF_INbr);
        if(i2 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FILE_DATA_WB_FILLER_END_OF_MANF.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((FILE_DATA_WB_FILLER == FILE_DATA_WB_FILLER_END_OF_MANF))) {
            // Display statement
            // Write statement
            bool i = CobUtil.write(STOCK_IN_FO, MANF_REC_FC, null);
            // (XXX:802 - This is yet to be checked. if error found, report.)
            if(i == false) {
                // Display statement
                System.out.printf("%s%s\n", "MANF ERR STAT = ", FILE_DATA_WB_MANF_STATUS_WB.valueStr);
            }
            // Read statement
            int i3 = MANF_IN_DI.read(MANF_INbr);
            if(i3 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                FILE_DATA_WB_FILLER_END_OF_MANF.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        STOCK_FILE_FO.close();
        MANF_FILE_FO.close();
        MANF_IN_FO.close();
        STOCK_IN_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
