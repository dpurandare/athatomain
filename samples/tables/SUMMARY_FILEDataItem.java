import fileio.*;

class SUMMARY_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SUMMARY_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SUMMARY_RECORD_FD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SUMMARY_RECORD_FD_DEST_NAME_FD", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SUMMARY_RECORD_FD_TOTAL_RECEIPTS_FD", 2, 15, 2, "9");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SUMMARY_RECORD_FD_TOTAL_MALES_FD", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("SUMMARY_RECORD_FD_TOTAL_FEMALES_FD", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("SUMMARY_RECORD_FD_TOTAL_CHILDREN_FD", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_5);
        SUMMARY_FILErecord.addField(fld_1);
        addRecord(SUMMARY_FILErecord);
        super.init();
    }
}
