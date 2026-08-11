import fileio.*;

class TransRecordsDataItem extends DspDataItem {

    void Init() {
        DspDataRecord TransRecordsrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("TransRecord", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("TransRecord_EndOfTransFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("TransRecord_TransStudentID", 6, 0, 0, "X(7)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("filler", 6, 0, 0, "X(23)");
        fld_1.addchild(fld_1_3);
        TransRecordsrecord.addField(fld_1);
        addRecord(TransRecordsrecord);
        super.init();
    }
}
