import fileio.*;

class MANF_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord MANF_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("MANF_REC_FC", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("MANF_REC_FC_MANF_CODE_FC", 6, 0, 0, "X(4)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("MANF_REC_FC_MANF_NAME_FC", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("MANF_REC_FC_MANF_ADDRESS_FC", 6, 0, 0, "X(70)");
        fld_1.addchild(fld_1_3);
        MANF_FILErecord.addField(fld_1);
        addRecord(MANF_FILErecord);
        super.init();
    }
}
