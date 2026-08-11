import fileio.*;

class SortedDomainFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord SortedDomainFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("GradInfoRecSF", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("GradInfoRecSF_EmailDomainSF", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("GradInfoRecSF_StudentNameSF", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("GradInfoRecSF_GradYearSF", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("GradInfoRecSF_CourseNameSF", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_5 = new DspFieldData("GradInfoRecSF_CountryNameSF", 6, 0, 0, "X(26)");
        fld_1.addchild(fld_1_5);
        SortedDomainFilerecord.addField(fld_1);
        addRecord(SortedDomainFilerecord);
        super.init();
    }
}
