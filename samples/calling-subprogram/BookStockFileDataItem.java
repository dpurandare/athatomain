import fileio.*;

class BookStockFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord BookStockFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("BookStockRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("BookStockRec_Book_Id_BSF", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("BookStockRec_Book_Title_BSF", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("BookStockRec_Author_Id_BSF", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("BookStockRec_Qty_In_Stock_BSF", 2, 0, 0, "999");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("BookStockRec_Copy_Price_BSF", 2, 15, 2, "9");
        fld_1.addchild(fld_1_5);
        BookStockFilerecord.addField(fld_1);
        addRecord(BookStockFilerecord);
        super.init();
    }
}
