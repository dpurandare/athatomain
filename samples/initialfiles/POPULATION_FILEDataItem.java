import fileio.*;

class POPULATION_FILEDataItem extends DspDataItem {

    void Init() {
        DspDataRecord POPULATION_FILErecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SOURCE_IN_2400", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SOURCE_IN_2400_SOURCE_IN", 6, 0, 0, "X(80)");
        fld_1.addchild(fld_1_1);
        POPULATION_FILErecord.addField(fld_1);
        addRecord(POPULATION_FILErecord);
        super.init();
    }
}
