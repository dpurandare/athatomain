import fileio.*;

class GraduateInfoFileDataItem extends DspDataItem {

    void Init() {
        DspDataRecord GraduateInfoFilerecord = new DspDataRecord();
        DspFieldData fld_1 = new DspFieldData("GradInfoRecGF", 0, 0, 0, " ");
        DspFieldData fld_1_1 = new DspFieldData("GradInfoRecGF_EndOfGradFile", 14, 0, 0, " ");
        fld_1.addchild(fld_1_1);
        DspFieldData fld_1_2 = new DspFieldData("GradInfoRecGF_StudentNameGF", 6, 0, 0, "X(25)");
        fld_1.addchild(fld_1_2);
        DspFieldData fld_1_3 = new DspFieldData("GradInfoRecGF_GradYearGF", 2, 0, 0, "9(4)");
        fld_1.addchild(fld_1_3);
        DspFieldData fld_1_4 = new DspFieldData("GradInfoRecGF_CourseCodeGF", 2, 0, 0, "9");
        fld_1.addchild(fld_1_4);
        DspFieldData fld_1_4_1 = new DspFieldData("GradInfoRecGF_CourseCodeGF_CSISGraduate", 1, 0, 0, " ");
        fld_1_4.addchild(fld_1_4_1);
        DspFieldData fld_1_5 = new DspFieldData("GradInfoRecGF_EmailAddrGF", 6, 0, 0, "X(28)");
        fld_1.addchild(fld_1_5);
        DspFieldData fld_1_6 = new DspFieldData("GradInfoRecGF_EmailDomainGF", 6, 0, 0, "X(20)");
        fld_1.addchild(fld_1_6);
        DspFieldData fld_1_7 = new DspFieldData("GradInfoRecGF_CountryCodeGF", 6, 0, 0, "XX");
        fld_1.addchild(fld_1_7);
        GraduateInfoFilerecord.addField(fld_1);
        addRecord(GraduateInfoFilerecord);
        super.init();
    }
}
