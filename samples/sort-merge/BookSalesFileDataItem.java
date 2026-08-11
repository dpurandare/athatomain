import fileio.*;

class BookSalesFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord BookSalesFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("BSF_Record", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("BSF_Record_EndOfBSF", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("BSF_Record_BSF_BookNum", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("BSF_Record_BSF_Copies", 2, 0, 0, "99");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("BSF_Record_BSF_SaleStatus", 6, 0, 0, "X");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_4_1 = new DspFieldData("BSF_Record_BSF_SaleStatus_NormalSale", 6, 0, 0, " ");
        fld_1_4.addchild(fld_1_4_1);
        BookSalesFilerecord.addField(fld_1);
        addRecord(BookSalesFilerecord);
        super.init();
    }
}
