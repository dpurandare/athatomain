import fileio.*;

class MaleStudentFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord MaleStudentFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("MaleStudentRec", 6, 0, 0, "X(30)");
        MaleStudentFilerecord.addField(fld_1);
        addRecord(MaleStudentFilerecord);
        super.init();
    }
}
