import fileio.*;

class ORDER_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord ORDER_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("ORDER_REC_FA", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("ORDER_REC_FA_ITEM_DESC_FA", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("ORDER_REC_FA_MANF_NAME_FA", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("ORDER_REC_FA_QTY_REQUIRED_FA", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("ORDER_REC_FA_COST_OF_ITEMS_FA", 2, 15, 2, "9");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("ORDER_REC_FA_POSTAGE_FA", 2, 15, 2, "9");
        fld_1.addchild(fld_1_5);
        ORDER_FILErecord.addField(fld_1);
        addRecord(ORDER_FILErecord);
        super.init();
    }
}
