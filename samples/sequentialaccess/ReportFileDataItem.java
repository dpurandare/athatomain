import fileio.*;

class ReportFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord ReportFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("PrintLine", 6, 0, 0, "X(40)");
        ReportFilerecord.addField(fld_1);
        addRecord(ReportFilerecord);
        super.init();
    }
}
