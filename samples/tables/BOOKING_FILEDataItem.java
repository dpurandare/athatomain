import fileio.*;

class BOOKING_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord BOOKING_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("CUSTOMER_RECORD_FA", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("CUSTOMER_RECORD_FA_CUST_NAME_FA", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("CUSTOMER_RECORD_FA_DEST_NAME_FA", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("CUSTOMER_RECORD_FA_BOOKING_CHARGE_FA", 2, 15, 2, "9");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("CUSTOMER_RECORD_FA_NUM_OF_MALES_FA", 2, 0, 0, "99");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("CUSTOMER_RECORD_FA_NUM_OF_FEMALES_FA", 2, 0, 0, "99");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("CUSTOMER_RECORD_FA_NUM_OF_CHILDREN_FA", 2, 0, 0, "99");
        fld_1.addchild(fld_1_6);
        DspFieldData fld_1_7 = new DspFieldData("CUSTOMER_RECORD_FA_CATEGORY_FA", 6, 0, 0, "X");
        fld_1.addchild(fld_1_7);
        DspFieldData fld_1_7_1 = new DspFieldData("CUSTOMER_RECORD_FA_CATEGORY_FA_TOURIST", 6, 0, 0, " ");
        fld_1_7.addchild(fld_1_7_1);
        BOOKING_FILErecord.addField(fld_1);
        addRecord(BOOKING_FILErecord);
        super.init();
    }
}
