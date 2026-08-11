import fileio.*;

class STOCK_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord STOCK_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("STOCK_REC_FB", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("STOCK_REC_FB_STOCK_NUM_FB", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("STOCK_REC_FB_MANF_CODE_FB", 6, 0, 0, "X(4)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("STOCK_REC_FB_ITEM_DESC_FB", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("STOCK_REC_FB_QTY_IN_STOCK_FB", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("STOCK_REC_FB_REORDER_LEVEL_FB", 2, 0, 0, "999");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("STOCK_REC_FB_REORDER_QTY_FB", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_6);
        DspFieldData fld_1_7 = new DspFieldData("STOCK_REC_FB_ITEM_COST_FB", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_7);
        DspFieldData fld_1_8 = new DspFieldData("STOCK_REC_FB_ITEM_WEIGHT_FB", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_8);
        DspFieldData fld_1_9 = new DspFieldData("STOCK_REC_FB_ON_ORDER_FB", 6, 0, 0, "X");
        fld_1.addchild(fld_1_9);
        STOCK_FILErecord.addField(fld_1);
        addRecord(STOCK_FILErecord);
        super.init();
    }
}
