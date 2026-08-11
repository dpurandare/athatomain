import fileio.*;

class PrintFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord PrintFilerecord = new DspDataRecord();
        addRecord(PrintFilerecord);
        super.init();
    }
}
