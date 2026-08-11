import fileio.*;

class VIDEO_DETAILS_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord VIDEO_DETAILS_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("VDF_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("VDF_RECORD_VDF_VIDEO_NUM", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("VDF_RECORD_VDF_VIDEO_CODE", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("VDF_RECORD_VDF_RENTAL_EARNINGS", 2, 15, 2, "9");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("VDF_RECORD_VDF_PURCHASE_PRICE", 2, 15, 2, "9");
        fld_1.addchild(fld_1_4);
        VIDEO_DETAILS_FILErecord.addField(fld_1);
        addRecord(VIDEO_DETAILS_FILErecord);
        super.init();
    }
}
