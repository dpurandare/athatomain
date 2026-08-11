import fileio.*;

class NewStudentFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord NewStudentFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("NewStudentRec", 6, 0, 0, "X(30)");
        NewStudentFilerecord.addField(fld_1);
        addRecord(NewStudentFilerecord);
        super.init();
    }
}
