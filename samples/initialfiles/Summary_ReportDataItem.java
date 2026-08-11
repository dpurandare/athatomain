import fileio.*;

class Summary_ReportDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Summary_Reportrecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Print_Line", 6, 0, 0, "X(64)");
        Summary_Reportrecord.addField(fld_1);
        addRecord(Summary_Reportrecord);
        super.init();
    }
}
