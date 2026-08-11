import fileio.*;

class STOCK_INDataItem extends DspDataItem {

    void Init() {
        DspDataRecord STOCK_INrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("IN_STOCK_REC", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("IN_STOCK_REC_STOCK_NUM", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("filler", 6, 0, 0, "X(60)");
        fld_1.addchild(fld_1_2);
        STOCK_INrecord.addField(fld_1);
        addRecord(STOCK_INrecord);
        super.init();
    }
}
