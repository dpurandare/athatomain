import fileio.*;

class NewStudentRecordsDataItem extends DspDataItem {

    void Init() {
        DspDataRecord NewStudentRecordsrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("NewStudentRecord", 6, 0, 0, "X(30)");
        NewStudentRecordsrecord.addField(fld_1);
        addRecord(NewStudentRecordsrecord);
        super.init();
    }
}
