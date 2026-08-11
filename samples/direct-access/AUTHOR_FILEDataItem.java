import fileio.*;

class AUTHOR_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord AUTHOR_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("AUTHOR_REC_FB", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("AUTHOR_REC_FB_AUTHOR_NUM_FB", 2, 0, 0, "9(7)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("AUTHOR_REC_FB_AUTHOR_NAME_FB", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("AUTHOR_REC_FB_AGENT_NAME_FB", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_3);
        AUTHOR_FILErecord.addField(fld_1);
        addRecord(AUTHOR_FILErecord);
        super.init();
    }
}
