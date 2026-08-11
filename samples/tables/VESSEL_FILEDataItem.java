import fileio.*;

class VESSEL_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord VESSEL_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("FA_VESSEL_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("FA_VESSEL_RECORD_FA_VESSEL_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("FA_VESSEL_RECORD_FA_VESSEL_TYPE", 2, 0, 0, "99");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_2_1 = new DspFieldData("FA_VESSEL_RECORD_FA_VESSEL_TYPE_SUBMARINE", 1, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_1);
        DspFieldData fld_1_3 = new DspFieldData("FA_VESSEL_RECORD_FA_TONNAGE", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_3_1 = new DspFieldData("FA_VESSEL_RECORD_FA_TONNAGE_MAJOR_VESSEL", 1, 0, 0, " ");
        fld_1_3.addchild(fld_1_3_1);
        DspFieldData fld_1_4 = new DspFieldData("FA_VESSEL_RECORD_FA_CREW", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("FA_VESSEL_RECORD_FA_LOCATION_CODE", 6, 0, 0, "X");
        fld_1.addchild(fld_1_5);
        VESSEL_FILErecord.addField(fld_1);
        addRecord(VESSEL_FILErecord);
        super.init();
    }
}
