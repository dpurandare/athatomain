import fileio.*;

class ProcessedOrdersFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord ProcessedOrdersFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("ProcessedOrdersRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("ProcessedOrdersRec_Order_Number_POF", 6, 0, 0, "X(7)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("ProcessedOrdersRec_Customer_Id_POF", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("ProcessedOrdersRec_Book_Title_POF", 6, 0, 0, "X(30)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("ProcessedOrdersRec_Qty_Required_POF", 2, 0, 0, "99");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("ProcessedOrdersRec_Title_Cost_POF", 2, 15, 2, "9");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("ProcessedOrdersRec_Title_Postage_POF", 2, 15, 2, "9");
        fld_1.addchild(fld_1_6);
        ProcessedOrdersFilerecord.addField(fld_1);
        addRecord(ProcessedOrdersFilerecord);
        super.init();
    }
}
