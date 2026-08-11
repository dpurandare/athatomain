import fileio.*;

class Sales_FileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord Sales_Filerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("Sales_Rec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("Sales_Rec_End_Of_Sales_File", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("Sales_Rec_SF_Cust_Id", 6, 0, 0, "X(5)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("Sales_Rec_SF_Cust_Name", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("Sales_Rec_SF_Oil_Id", 0, 0, 0, " ");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_4_1 = new DspFieldData("filler", 6, 0, 0, "X");
        fld_1_4.addchild(fld_1_4_1);
        DspFieldData fld_1_4_1_1 = new DspFieldData("Sales_Rec_SF_Oil_Id_FILLER_Essential_Oil", 6, 0, 0, " ");
        fld_1_4_1.addchild(fld_1_4_1_1);
        DspFieldData fld_1_4_2 = new DspFieldData("Sales_Rec_SF_Oil_Id_SF_Oil_Name", 2, 0, 0, "99");
        fld_1_4.addchild(fld_1_4_2);
        DspFieldData fld_1_5 = new DspFieldData("Sales_Rec_SF_Unit_Size", 2, 0, 0, "99");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("Sales_Rec_SF_Units_Sold", 2, 0, 0, "999");
        fld_1.addchild(fld_1_6);
        Sales_Filerecord.addField(fld_1);
        addRecord(Sales_Filerecord);
        super.init();
    }
}
