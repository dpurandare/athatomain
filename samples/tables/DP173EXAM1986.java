import java.io.*;
import fileio.*;

class DP173EXAM1986 extends Object{
    DspFileObject BOOKING_FILE_FO;
    DspFileObject WORK_FILE_FO;
    DspFileObject SORTED_FILE_FO;
    DspFileObject SUMMARY_FILE_FO;
    BOOKING_FILEDataItem BOOKING_FILE_DI;
    DspFieldData CUSTOMER_RECORD_FA;
    DspFieldData CUSTOMER_RECORD_FA_CUST_NAME_FA;
    DspFieldData CUSTOMER_RECORD_FA_DEST_NAME_FA;
    DspFieldData CUSTOMER_RECORD_FA_BOOKING_CHARGE_FA;
    DspFieldData CUSTOMER_RECORD_FA_NUM_OF_MALES_FA;
    DspFieldData CUSTOMER_RECORD_FA_NUM_OF_FEMALES_FA;
    DspFieldData CUSTOMER_RECORD_FA_NUM_OF_CHILDREN_FA;
    DspFieldData CUSTOMER_RECORD_FA_CATEGORY_FA;
    DspFieldData CUSTOMER_RECORD_FA_CATEGORY_FA_TOURIST;
    SORTED_FILEDataItem SORTED_FILE_DI;
    DspFieldData CUSTOMER_RECORD_FC;
    DspFieldData CUSTOMER_RECORD_FC_CUST_NAME_FC;
    DspFieldData CUSTOMER_RECORD_FC_DEST_NAME_FC;
    DspFieldData CUSTOMER_RECORD_FC_BOOKING_CHARGE_FC;
    DspFieldData CUSTOMER_RECORD_FC_NUM_OF_MALES_FC;
    DspFieldData CUSTOMER_RECORD_FC_NUM_OF_FEMALES_FC;
    DspFieldData CUSTOMER_RECORD_FC_NUM_OF_CHILDREN_FC;
    DspFieldData CUSTOMER_RECORD_FC_CATEGORY_FC;
    SUMMARY_FILEDataItem SUMMARY_FILE_DI;
    DspFieldData SUMMARY_RECORD_FD;
    DspFieldData SUMMARY_RECORD_FD_DEST_NAME_FD;
    DspFieldData SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD;
    DspFieldData SUMMARY_RECORD_FD_TOTAL_MALES_FD;
    DspFieldData SUMMARY_RECORD_FD_TOTAL_FEMALES_FD;
    DspFieldData SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD;
    DspFieldData FLAGS_WA;
    DspFieldData FLAGS_WA_IS_IT_END_OF_FILE;
    DspFieldData FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE;
    DspFieldData FLAGS_WA_IS_IT_END_OF_FILE_NOT_END_OF_FILE;
    DspFieldData LOC_SURCHARGE_VALUES_WB;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData LOC_SURCHARGE_TABLE_WB;
    DspFieldData LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB;
    DspFieldData LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_LOCATION_WB;
    DspFieldData LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_SURCHARGE_WB;
    DspFieldData MISC_VARIABLES_WC;
    DspFieldData MISC_VARIABLES_WC_SURCHARGE_WC;
    DspFieldData MISC_VARIABLES_WC_HOLD_DEST_WC;

    DP173EXAM1986(){
        BOOKING_FILE_FO = new DspFileObject("BOOKING.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WORK_FILE_FO = new DspFileObject("WORK.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SORTED_FILE_FO = new DspFileObject("BOOKSORT.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SUMMARY_FILE_FO = new DspFileObject("SUMMARY.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        CUSTOMER_RECORD_FA= new DspFieldData("CUSTOMER_RECORD_FA", DspDataTypes.CB_NULL, 0, 0, " ");
        CUSTOMER_RECORD_FA_CUST_NAME_FA= new DspFieldData("CUSTOMER_RECORD_FA_CUST_NAME_FA", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_CUST_NAME_FA);
        CUSTOMER_RECORD_FA_DEST_NAME_FA= new DspFieldData("CUSTOMER_RECORD_FA_DEST_NAME_FA", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_DEST_NAME_FA);
        CUSTOMER_RECORD_FA_BOOKING_CHARGE_FA= new DspFieldData("CUSTOMER_RECORD_FA_BOOKING_CHARGE_FA", DspDataTypes.CB_FLOAT, 15, 2, "9");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_BOOKING_CHARGE_FA);
        CUSTOMER_RECORD_FA_NUM_OF_MALES_FA= new DspFieldData("CUSTOMER_RECORD_FA_NUM_OF_MALES_FA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_NUM_OF_MALES_FA);
        CUSTOMER_RECORD_FA_NUM_OF_FEMALES_FA= new DspFieldData("CUSTOMER_RECORD_FA_NUM_OF_FEMALES_FA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_NUM_OF_FEMALES_FA);
        CUSTOMER_RECORD_FA_NUM_OF_CHILDREN_FA= new DspFieldData("CUSTOMER_RECORD_FA_NUM_OF_CHILDREN_FA", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_NUM_OF_CHILDREN_FA);
        CUSTOMER_RECORD_FA_CATEGORY_FA= new DspFieldData("CUSTOMER_RECORD_FA_CATEGORY_FA", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        CUSTOMER_RECORD_FA.addchild(CUSTOMER_RECORD_FA_CATEGORY_FA);
        CUSTOMER_RECORD_FA_CATEGORY_FA_TOURIST= new DspFieldData("CUSTOMER_RECORD_FA_CATEGORY_FA_TOURIST", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        CUSTOMER_RECORD_FA_CATEGORY_FA.addchild(CUSTOMER_RECORD_FA_CATEGORY_FA_TOURIST);
        CUSTOMER_RECORD_FC= new DspFieldData("CUSTOMER_RECORD_FC", DspDataTypes.CB_NULL, 0, 0, " ");
        CUSTOMER_RECORD_FC_CUST_NAME_FC= new DspFieldData("CUSTOMER_RECORD_FC_CUST_NAME_FC", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_CUST_NAME_FC);
        CUSTOMER_RECORD_FC_DEST_NAME_FC= new DspFieldData("CUSTOMER_RECORD_FC_DEST_NAME_FC", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_DEST_NAME_FC);
        CUSTOMER_RECORD_FC_BOOKING_CHARGE_FC= new DspFieldData("CUSTOMER_RECORD_FC_BOOKING_CHARGE_FC", DspDataTypes.CB_FLOAT, 15, 2, "9");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_BOOKING_CHARGE_FC);
        CUSTOMER_RECORD_FC_NUM_OF_MALES_FC= new DspFieldData("CUSTOMER_RECORD_FC_NUM_OF_MALES_FC", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_NUM_OF_MALES_FC);
        CUSTOMER_RECORD_FC_NUM_OF_FEMALES_FC= new DspFieldData("CUSTOMER_RECORD_FC_NUM_OF_FEMALES_FC", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_NUM_OF_FEMALES_FC);
        CUSTOMER_RECORD_FC_NUM_OF_CHILDREN_FC= new DspFieldData("CUSTOMER_RECORD_FC_NUM_OF_CHILDREN_FC", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_NUM_OF_CHILDREN_FC);
        CUSTOMER_RECORD_FC_CATEGORY_FC= new DspFieldData("CUSTOMER_RECORD_FC_CATEGORY_FC", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        CUSTOMER_RECORD_FC.addchild(CUSTOMER_RECORD_FC_CATEGORY_FC);
        SUMMARY_RECORD_FD= new DspFieldData("SUMMARY_RECORD_FD", DspDataTypes.CB_NULL, 0, 0, " ");
        SUMMARY_RECORD_FD_DEST_NAME_FD= new DspFieldData("SUMMARY_RECORD_FD_DEST_NAME_FD", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        SUMMARY_RECORD_FD.addchild(SUMMARY_RECORD_FD_DEST_NAME_FD);
        SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD= new DspFieldData("SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD", DspDataTypes.CB_FLOAT, 15, 2, "9");
        SUMMARY_RECORD_FD.addchild(SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD);
        SUMMARY_RECORD_FD_TOTAL_MALES_FD= new DspFieldData("SUMMARY_RECORD_FD_TOTAL_MALES_FD", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        SUMMARY_RECORD_FD.addchild(SUMMARY_RECORD_FD_TOTAL_MALES_FD);
        SUMMARY_RECORD_FD_TOTAL_FEMALES_FD= new DspFieldData("SUMMARY_RECORD_FD_TOTAL_FEMALES_FD", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        SUMMARY_RECORD_FD.addchild(SUMMARY_RECORD_FD_TOTAL_FEMALES_FD);
        SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD= new DspFieldData("SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        SUMMARY_RECORD_FD.addchild(SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD);
        FLAGS_WA= new DspFieldData("FLAGS_WA", DspDataTypes.CB_NULL, 0, 0, " ");
        FLAGS_WA_IS_IT_END_OF_FILE= new DspFieldData("FLAGS_WA_IS_IT_END_OF_FILE", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FLAGS_WA.addchild(FLAGS_WA_IS_IT_END_OF_FILE);
        FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE= new DspFieldData("FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        FLAGS_WA_IS_IT_END_OF_FILE.addchild(FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE);
        FLAGS_WA_IS_IT_END_OF_FILE_NOT_END_OF_FILE= new DspFieldData("FLAGS_WA_IS_IT_END_OF_FILE_NOT_END_OF_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        FLAGS_WA_IS_IT_END_OF_FILE.addchild(FLAGS_WA_IS_IT_END_OF_FILE_NOT_END_OF_FILE);
        LOC_SURCHARGE_VALUES_WB= new DspFieldData("LOC_SURCHARGE_VALUES_WB", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 39, 0, "X(39)");
        LOC_SURCHARGE_VALUES_WB.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 39, 0, "X(39)");
        LOC_SURCHARGE_VALUES_WB.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 39, 0, "X(39)");
        LOC_SURCHARGE_VALUES_WB.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 39, 0, "X(39)");
        LOC_SURCHARGE_VALUES_WB.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 39, 0, "X(39)");
        LOC_SURCHARGE_VALUES_WB.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        LOC_SURCHARGE_VALUES_WB.addchild(filler);
        LOC_SURCHARGE_TABLE_WB= new DspFieldData("LOC_SURCHARGE_TABLE_WB", DspDataTypes.CB_NULL, 0, 0, " ");
        LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB= new DspFieldData("LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB", DspDataTypes.CB_NULL, 0, 0, " ");
        LOC_SURCHARGE_TABLE_WB.addchild(LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB);
        LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_LOCATION_WB= new DspFieldData("LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_LOCATION_WB", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB.addchild(LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_LOCATION_WB);
        LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_SURCHARGE_WB= new DspFieldData("LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_SURCHARGE_WB", DspDataTypes.CB_FLOAT, 2, 0, "99");
        LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB.addchild(LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_SURCHARGE_WB);
        MISC_VARIABLES_WC= new DspFieldData("MISC_VARIABLES_WC", DspDataTypes.CB_NULL, 0, 0, " ");
        MISC_VARIABLES_WC_SURCHARGE_WC= new DspFieldData("MISC_VARIABLES_WC_SURCHARGE_WC", DspDataTypes.CB_FLOAT, 15, 2, "9");
        MISC_VARIABLES_WC.addchild(MISC_VARIABLES_WC_SURCHARGE_WC);
        MISC_VARIABLES_WC_HOLD_DEST_WC= new DspFieldData("MISC_VARIABLES_WC_HOLD_DEST_WC", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        MISC_VARIABLES_WC.addchild(MISC_VARIABLES_WC_HOLD_DEST_WC);
    }

    void perform() {
        MAIN();
        SELECT-TOURISTS();
    }
    void MAIN() {
        CJ10_START();
        CJ20_CREATE_SUMMARY_FILE();
        CJ30_PROCESS_DESTINATION_RECS();
    }
    public void CJ10_START() {
        BufferedReader SORTED_FILEbr = SORTED_FILE_FO.getReader();
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WORK_RECORD_FB_DEST_NAME_FB));
        srt0.addKeys(keys0);
        Vector <String> outfiles0 = new Vector();
        outfiles0.add(new String(SORTED_FILE);
        srt0.addOutputFiles(outfiles0);
        SELECT-TOURISTS();
        srt0.sort();
        SORTED_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        SUMMARY_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = SORTED_FILE_DI.read(SORTED_FILEbr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((FLAGS_WA_IS_IT_END_OF_FILE == FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE))) {
            // from para to para. : (XXX: 301-YTI)
            CJ20_CREATE_SUMMARY_FILE();
        }
        SORTED_FILE_FO.close();
        SUMMARY_FILE_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void CJ20_CREATE_SUMMARY_FILE() {
        try {
            // Move statement
            SUMMARY_RECORD_FD.valueStr = DspConstants.ZEROS;
            // Move statement
            SUMMARY_RECORD_FD_DEST_NAME_FD.valueStr = CUSTOMER_RECORD_FC_DEST_NAME_FC.valueStr;
            // Perform statement
            while ( !(CUSTOMER_RECORD_FC_DEST_NAME_FC.valueStr != SUMMARY_RECORD_FD_DEST_NAME_FD.valueStr || ((FLAGS_WA_IS_IT_END_OF_FILE == FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE)))) {
                // from para to para. : (XXX: 301-YTI)
                CJ30_PROCESS_DESTINATION_RECS();
            }
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            LOC_PTR.valueStr = 1
            // Search statement
            bool found = false;
            bool endoftable = false;
            do {
                endoftable = CobUtil.fetchNext(LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB);
                if(LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_LOCATION_WB(LOC_PTR).valueStr == SUMMARY_RECORD_FD_DEST_NAME_FD.valueStr) {
            found = true;
                    // Compute statement
                    MISC_VARIABLES_WC_SURCHARGE_WC.doublevalue = (SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD.doublevalue / 100) * LOC_SURCHARGE_TABLE_WB_LOCATION_GROUP_WB_SURCHARGE_WB(LOC_PTR).doublevalue;
                    // Add statement
                    SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD.doublevalue = SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD.doublevalue + MISC_VARIABLES_WC_SURCHARGE_WC.doublevalue;
                }
            } while (!found || !endoftable);
            if(endoftable && !found) {
                // Display statement
                System.out.printf("%s%s\n", SUMMARY_RECORD_FD_DEST_NAME_FD.valueStr, " NOT HOSTILE");
            }
            // Write statement
            BufferedWriter BOOKING_FILEbw = BOOKING_FILE_FO.getWriter();
            SUMMARY_RECORD_FD.write(BOOKING_FILEbw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void CJ30_PROCESS_DESTINATION_RECS() {
        BufferedReader SORTED_FILEbr = SORTED_FILE_FO.getReader();
        // Add statement
        SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD.doublevalue = SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD.doublevalue + CUSTOMER_RECORD_FC_BOOKING_CHARGE_FC.doublevalue;
        // Add statement
        SUMMARY_RECORD_FD_TOTAL_MALES_FD.doublevalue = SUMMARY_RECORD_FD_TOTAL_MALES_FD.doublevalue + CUSTOMER_RECORD_FC_NUM_OF_MALES_FC.doublevalue;
        // Add statement
        SUMMARY_RECORD_FD_TOTAL_FEMALES_FD.doublevalue = SUMMARY_RECORD_FD_TOTAL_FEMALES_FD.doublevalue + CUSTOMER_RECORD_FC_NUM_OF_FEMALES_FC.doublevalue;
        // Add statement
        SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD.doublevalue = SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD.doublevalue + CUSTOMER_RECORD_FC_NUM_OF_CHILDREN_FC.doublevalue;
        // Read statement
        int i1 = SORTED_FILE_DI.read(SORTED_FILEbr);
        if(i1 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
    void SELECT_TOURISTS() {
        BEGIN();
    }
    public void BEGIN() {
        BufferedReader BOOKING_FILEbr = BOOKING_FILE_FO.getReader();
        BOOKING_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i2 = BOOKING_FILE_DI.read(BOOKING_FILEbr);
        if(i2 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((FLAGS_WA_IS_IT_END_OF_FILE == FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE))) {
            // If-Else statement
            if((CUSTOMER_RECORD_FA_CATEGORY_FA == CUSTOMER_RECORD_FA_CATEGORY_FA_TOURIST)) {
                // Inspect statement
                StringInstector strinsp0 = new StringInspector(CUSTOMER_RECORD_FA_DEST_NAME_FA.valueStr);
                ConvertingItem citem0 = new ConvertingItem("abcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZ");
                strinsp0.addConvertingItem(citem0);
                // Release statement : (XXX: 822 : CHECK)
                CobUtil.addSortRecord(WORK_RECORD_FB, CUSTOMER_RECORD_FA);
            } 
            // Read statement
            int i3 = BOOKING_FILE_DI.read(BOOKING_FILEbr);
            if(i3 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                FLAGS_WA_IS_IT_END_OF_FILE_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
        // in some cases it could be safely commented.
        FLAGS_WA_IS_IT_END_OF_FILE_NOT_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        BOOKING_FILE_FO.close();
    }
}
