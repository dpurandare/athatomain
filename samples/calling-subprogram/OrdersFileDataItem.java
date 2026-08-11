import fileio.*;

class OrdersFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord OrdersFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("OrdersRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("OrdersRec_EndOfOrders", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("OrdersRec_Order_Number", 6, 0, 0, "X(7)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("OrdersRec_Customer_Id", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("OrdersRec_Book_Details", 0, 0, 0, " ");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_4_1 = new DspFieldData("OrdersRec_Book_Details_Book_Id", 6, 0, 0, "X(5)");
        fld_1_4.addchild(fld_1_4_1);
        DspFieldData fld_1_4_2 = new DspFieldData("OrdersRec_Book_Details_Qty_Required", 2, 0, 0, "99");
        fld_1_4.addchild(fld_1_4_2);
        OrdersFilerecord.addField(fld_1);
        addRecord(OrdersFilerecord);
        super.init();
    }
}
