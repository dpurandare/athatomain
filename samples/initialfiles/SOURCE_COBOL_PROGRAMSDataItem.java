import fileio.*;

class SOURCE_COBOL_PROGRAMSDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SOURCE_COBOL_PROGRAMSrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("CT_OUT", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("filler", 6, 0, 0, "X(72)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("filler", 6, 0, 0, "X(8)");
        fld_1.addchild(fld_1_2);
        SOURCE_COBOL_PROGRAMSrecord.addField(fld_1);
        addRecord(SOURCE_COBOL_PROGRAMSrecord);
        super.init();
    }
}
