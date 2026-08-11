import fileio.*;

class SortedSubsFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SortedSubsFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SortedSubsRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SortedSubsRec_EndOfSortedSubs", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SortedSubsRec_CustomerNameSS", 6, 0, 0, "X(22)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SortedSubsRec_PayMethodSS", 2, 0, 0, "9");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_3_1 = new DspFieldData("SortedSubsRec_PayMethodSS_ByVisa", 1, 0, 0, " ");
        fld_1_3.addchild(fld_1_3_1);
        DspFieldData fld_1_3_2 = new DspFieldData("SortedSubsRec_PayMethodSS_ByAccess", 1, 0, 0, " ");
        fld_1_3.addchild(fld_1_3_2);
        DspFieldData fld_1_3_3 = new DspFieldData("SortedSubsRec_PayMethodSS_ByExpress", 1, 0, 0, " ");
        fld_1_3.addchild(fld_1_3_3);
        DspFieldData fld_1_3_4 = new DspFieldData("SortedSubsRec_PayMethodSS_ByCheque", 1, 0, 0, " ");
        fld_1_3.addchild(fld_1_3_4);
        DspFieldData fld_1_4 = new DspFieldData("SortedSubsRec_PayFreqSS", 2, 0, 0, "9");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("SortedSubsRec_CountryNameSS", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("SortedSubsRec_CountryCodeSS", 6, 0, 0, "XX");
        fld_1.addchild(fld_1_6);
        SortedSubsFilerecord.addField(fld_1);
        addRecord(SortedSubsFilerecord);
        super.init();
    }
}
