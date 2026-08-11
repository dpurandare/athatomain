import fileio.*;

class SupplierFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SupplierFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("SupplierRecord", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("SupplierRecord_SupplierCode", 2, 0, 0, "99");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("SupplierRecord_SupplierName", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("SupplierRecord_SupplierAddress", 6, 0, 0, "X(50)");
        fld_1.addchild(fld_1_3);
        SupplierFilerecord.addField(fld_1);
        addRecord(SupplierFilerecord);
        super.init();
    }
}
