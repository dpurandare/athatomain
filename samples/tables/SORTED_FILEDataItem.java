import fileio.*;

class SORTED_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SORTED_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("FC_VESSEL_RECORD", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("FC_VESSEL_RECORD_FC_VESSEL_NAME", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("FC_VESSEL_RECORD_FC_TYPE", 2, 0, 0, "99");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("FC_VESSEL_RECORD_FC_TONNAGE", 2, 0, 0, "9(6)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("FC_VESSEL_RECORD_FC_CREW", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("FC_VESSEL_RECORD_FC_LOCATION", 2, 0, 0, "9");
        fld_1.addchild(fld_1_5);
        SORTED_FILErecord.addField(fld_1);
        addRecord(SORTED_FILErecord);
        super.init();
    }
}
