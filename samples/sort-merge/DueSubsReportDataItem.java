import fileio.*;

class DueSubsReportDataItem extends DspDataItem {

    void Init() {
        DspDataRecord DueSubsReportrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("PrintLine", 6, 0, 0, "X(77)");
        DueSubsReportrecord.addField(fld_1);
        addRecord(DueSubsReportrecord);
        super.init();
    }
}
