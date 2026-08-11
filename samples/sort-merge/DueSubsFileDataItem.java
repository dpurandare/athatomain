import fileio.*;

class DueSubsFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord DueSubsFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("DueSubsRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("DueSubsRec_EndOfDueSubsFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("DueSubsRec_CustomerNameDS", 6, 0, 0, "X(22)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("DueSubsRec_PayMethodDS", 2, 0, 0, "9");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("DueSubsRec_PayFreqDS", 2, 0, 0, "9");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("filler", 6, 0, 0, "X(24)");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("DueSubsRec_CountryCodeDS", 6, 0, 0, "XX");
        fld_1.addchild(fld_1_6);
        DueSubsFilerecord.addField(fld_1);
        addRecord(DueSubsFilerecord);
        super.init();
    }
}
