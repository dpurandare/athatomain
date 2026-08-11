import fileio.*;

class UPDATED_POPULATION_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord UPDATED_POPULATION_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("UPDATED_SOURCE_OUT_2400", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("UPDATED_SOURCE_OUT_2400_UD_SOURCE_OUT", 6, 0, 0, "X(80)");
        fld_1.addchild(fld_1_1);
        UPDATED_POPULATION_FILErecord.addField(fld_1);
        addRecord(UPDATED_POPULATION_FILErecord);
        super.init();
    }
}
