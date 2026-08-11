import fileio.*;

class CountryFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord CountryFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("CountryRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("CountryRec_EndOfCountryFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("CountryRec_CountryCodeCF", 6, 0, 0, "XX");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("CountryRec_CountryNameCF", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("CountryRec_ExchangeRateCF", 2, 15, 5, "9");
        fld_1.addchild(fld_1_4);
        CountryFilerecord.addField(fld_1);
        addRecord(CountryFilerecord);
        super.init();
    }
}
