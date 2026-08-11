import fileio.*;

class VIDEO_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord VIDEO_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("VIDEO_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("VIDEO_RECORD_VIDEO_CODE", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("VIDEO_RECORD_VIDEO_TITLE", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("VIDEO_RECORD_VIDEO_SUPPLIER_CODE", 2, 0, 0, "99");
        fld_1.addchild(fld_1_3);
        VIDEO_FILErecord.addField(fld_1);
        addRecord(VIDEO_FILErecord);
        super.init();
    }
}
