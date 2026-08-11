import fileio.*;

class VideoFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord VideoFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("VideoRecord", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("VideoRecord_EndOfFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("VideoRecord_VideoCode", 2, 0, 0, "9(5)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("VideoRecord_VideoTitle", 6, 0, 0, "X(40)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("VideoRecord_SupplierCode", 2, 0, 0, "99");
        fld_1.addchild(fld_1_4);
        VideoFilerecord.addField(fld_1);
        addRecord(VideoFilerecord);
        super.init();
    }
}
