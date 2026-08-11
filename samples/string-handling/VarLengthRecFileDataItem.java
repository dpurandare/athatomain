import fileio.*;

class VarLengthRecFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord VarLengthRecFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("VarLenRec", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("VarLenRec_EndOfFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("VarLenRec_TypeCode", 6, 0, 0, "XX");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_2_1 = new DspFieldData("VarLenRec_TypeCode_DeleteSupplier", 6, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_1);
        DspFieldData fld_1_2_2 = new DspFieldData("VarLenRec_TypeCode_DeleteVideo", 6, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_2);
        DspFieldData fld_1_2_3 = new DspFieldData("VarLenRec_TypeCode_InsertVideo", 6, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_3);
        DspFieldData fld_1_2_4 = new DspFieldData("VarLenRec_TypeCode_InsertSupplier", 6, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_4);
        DspFieldData fld_1_2_5 = new DspFieldData("VarLenRec_TypeCode_ValidTypeCode", 6, 0, 0, " ");
        fld_1_2.addchild(fld_1_2_5);
        DspFieldData fld_1_3 = new DspFieldData("VarLenRec_RemainingRec", 6, 0, 0, "X(78)");
        fld_1.addchild(fld_1_3);
        VarLengthRecFilerecord.addField(fld_1);
        addRecord(VarLengthRecFilerecord);
        super.init();
    }
}
