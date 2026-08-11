import fileio.*;

class SalesFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SalesFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SalesRecord", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SalesRecord_EndOfFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SalesRecord_CityCode", 2, 0, 0, "9");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SalesRecord_SalesPersonNum", 2, 0, 0, "9");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("SalesRecord_ValueOfSale", 2, 15, 2, "9");
        fld_1.addchild(fld_1_4);
        SalesFilerecord.addField(fld_1);
        addRecord(SalesFilerecord);
        super.init();
    }
}
