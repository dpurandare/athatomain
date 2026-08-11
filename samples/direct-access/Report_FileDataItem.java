import fileio.*;

class Report_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord REPORT_FILErecord = new DspDataRecord();
        addRecord(REPORT_FILErecord);
        super.init();
    }
}
