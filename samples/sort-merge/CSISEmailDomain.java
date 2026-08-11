import java.io.*;
import fileio.*;

class CSISEmailDomain extends Object{
    DspFileObject CountryFile_FO;
    DspFileObject GraduateInfoFile_FO;
    DspFileObject WorkFile_FO;
    DspFileObject SortedDomainFile_FO;
    CountryFileDataItem CountryFile_DI;
    DspFieldData CountryRec;
    DspFieldData CountryRec_EndOfCountryFile;
    GraduateInfoFileDataItem GraduateInfoFile_DI;
    DspFieldData GradInfoRecGF;
    DspFieldData GradInfoRecGF_EndOfGradFile;
    DspFieldData GradInfoRecGF_StudentNameGF;
    DspFieldData GradInfoRecGF_GradYearGF;
    DspFieldData GradInfoRecGF_CourseCodeGF;
    DspFieldData GradInfoRecGF_CourseCodeGF_CSISGraduate;
    DspFieldData GradInfoRecGF_EmailAddrGF;
    DspFieldData GradInfoRecGF_EmailDomainGF;
    DspFieldData GradInfoRecGF_CountryCodeGF;
    SortedDomainFileDataItem SortedDomainFile_DI;
    DspFieldData GradInfoRecSF;
    DspFieldData GradInfoRecSF_EmailDomainSF;
    DspFieldData GradInfoRecSF_StudentNameSF;
    DspFieldData GradInfoRecSF_GradYearSF;
    DspFieldData GradInfoRecSF_CourseNameSF;
    DspFieldData GradInfoRecSF_CountryNameSF;
    DspFieldData CourseTable;
    DspFieldData CourseTable_CourseValues;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData CourseTable_FILLER_CourseName;
    DspFieldData CountryTable;
    DspFieldData CountryTable_Country;
    DspFieldData CountryTable_Country_CountryCode;
    DspFieldData CountryTable_Country_CountryName;

    CSISEmailDomain(){
        CountryFile_FO = new DspFileObject("COUNTRYCODES.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        GraduateInfoFile_FO = new DspFileObject("GRADINFO.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WorkFile_FO = new DspFileObject("WORK.TMP", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SortedDomainFile_FO = new DspFileObject("SORTEDDOMAIN.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        CountryRec= new DspFieldData("CountryRec", DspDataTypes.CB_CHRPTR, 28, 0, "X(28)");
        CountryRec_EndOfCountryFile= new DspFieldData("CountryRec_EndOfCountryFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        CountryRec.addchild(CountryRec_EndOfCountryFile);
        GradInfoRecGF= new DspFieldData("GradInfoRecGF", DspDataTypes.CB_NULL, 0, 0, " ");
        GradInfoRecGF_EndOfGradFile= new DspFieldData("GradInfoRecGF_EndOfGradFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        GradInfoRecGF.addchild(GradInfoRecGF_EndOfGradFile);
        GradInfoRecGF_StudentNameGF= new DspFieldData("GradInfoRecGF_StudentNameGF", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        GradInfoRecGF.addchild(GradInfoRecGF_StudentNameGF);
        GradInfoRecGF_GradYearGF= new DspFieldData("GradInfoRecGF_GradYearGF", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        GradInfoRecGF.addchild(GradInfoRecGF_GradYearGF);
        GradInfoRecGF_CourseCodeGF= new DspFieldData("GradInfoRecGF_CourseCodeGF", DspDataTypes.CB_FLOAT, 1, 0, "9");
        GradInfoRecGF.addchild(GradInfoRecGF_CourseCodeGF);
        GradInfoRecGF_CourseCodeGF_CSISGraduate= new DspFieldData("GradInfoRecGF_CourseCodeGF_CSISGraduate", DspDataTypes.CB_INT, 0, 0, " ");
        GradInfoRecGF_CourseCodeGF.addchild(GradInfoRecGF_CourseCodeGF_CSISGraduate);
        GradInfoRecGF_EmailAddrGF= new DspFieldData("GradInfoRecGF_EmailAddrGF", DspDataTypes.CB_CHRPTR, 28, 0, "X(28)");
        GradInfoRecGF.addchild(GradInfoRecGF_EmailAddrGF);
        GradInfoRecGF_EmailDomainGF= new DspFieldData("GradInfoRecGF_EmailDomainGF", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        GradInfoRecGF.addchild(GradInfoRecGF_EmailDomainGF);
        GradInfoRecGF_CountryCodeGF= new DspFieldData("GradInfoRecGF_CountryCodeGF", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        GradInfoRecGF.addchild(GradInfoRecGF_CountryCodeGF);
        GradInfoRecSF= new DspFieldData("GradInfoRecSF", DspDataTypes.CB_NULL, 0, 0, " ");
        GradInfoRecSF_EmailDomainSF= new DspFieldData("GradInfoRecSF_EmailDomainSF", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        GradInfoRecSF.addchild(GradInfoRecSF_EmailDomainSF);
        GradInfoRecSF_StudentNameSF= new DspFieldData("GradInfoRecSF_StudentNameSF", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        GradInfoRecSF.addchild(GradInfoRecSF_StudentNameSF);
        GradInfoRecSF_GradYearSF= new DspFieldData("GradInfoRecSF_GradYearSF", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        GradInfoRecSF.addchild(GradInfoRecSF_GradYearSF);
        GradInfoRecSF_CourseNameSF= new DspFieldData("GradInfoRecSF_CourseNameSF", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        GradInfoRecSF.addchild(GradInfoRecSF_CourseNameSF);
        GradInfoRecSF_CountryNameSF= new DspFieldData("GradInfoRecSF_CountryNameSF", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        GradInfoRecSF.addchild(GradInfoRecSF_CountryNameSF);
        CourseTable= new DspFieldData("CourseTable", DspDataTypes.CB_NULL, 0, 0, " ");
        CourseTable_CourseValues= new DspFieldData("CourseTable_CourseValues", DspDataTypes.CB_NULL, 0, 0, " ");
        CourseTable.addchild(CourseTable_CourseValues);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CourseTable_CourseValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CourseTable_CourseValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CourseTable_CourseValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CourseTable_CourseValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CourseTable_CourseValues.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        CourseTable.addchild(filler);
        CourseTable_FILLER_CourseName= new DspFieldData("CourseTable_FILLER_CourseName", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        filler.addchild(CourseTable_FILLER_CourseName);
        CountryTable= new DspFieldData("CountryTable", DspDataTypes.CB_NULL, 0, 0, " ");
        CountryTable_Country= new DspFieldData("CountryTable_Country", DspDataTypes.CB_NULL, 0, 0, " ");
        CountryTable.addchild(CountryTable_Country);
        CountryTable_Country_CountryCode= new DspFieldData("CountryTable_Country_CountryCode", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        CountryTable_Country.addchild(CountryTable_Country_CountryCode);
        CountryTable_Country_CountryName= new DspFieldData("CountryTable_Country_CountryName", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        CountryTable_Country.addchild(CountryTable_Country_CountryName);
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WorkRec_EmailDomainWF));
        srt0.addKeys(keys0);
        SelectCSISGraduates();
        srt0.sort();
        MakeEmailDomainFile();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void SelectCSISGraduates() {
        BufferedReader GraduateInfoFilebr = GraduateInfoFile_FO.getReader();
        GraduateInfoFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i0 = GraduateInfoFile_DI.read(GraduateInfoFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            GradInfoRecGF_EndOfGradFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((GradInfoRecGF == GradInfoRecGF_EndOfGradFile))) {
            // If-Else statement
            if((GradInfoRecGF_CourseCodeGF == GradInfoRecGF_CourseCodeGF_CSISGraduate)) {
                // Move statement
                WorkRec_StudentNameWF.valueStr = GradInfoRecGF_StudentNameGF.valueStr;
                // Move statement
                WorkRec_GradYearWF.doublevalue = GradInfoRecGF_GradYearGF.doublevalue;
                // Move statement
                WorkRec_CourseCodeWF.doublevalue = GradInfoRecGF_CourseCodeGF.doublevalue;
                // Move statement
                WorkRec_EmailDomainWF.valueStr = GradInfoRecGF_EmailDomainGF.valueStr;
                // Move statement
                WorkRec_CountryCodeWF.valueStr = GradInfoRecGF_CountryCodeGF.valueStr;
                // Release statement : (XXX: 822 : CHECK)
                CobUtil.addSortRecord(WorkRec, null);
            } 
            else {
                // Display statement
                System.out.printf("%s%s%s%s\n", "Rejected - ", GradInfoRecGF_StudentNameGF.valueStr, DspConstants.SPACES, GradInfoRecGF_CourseCodeGF.doublevalue);
            } 
            // Read statement
            int i1 = GraduateInfoFile_DI.read(GraduateInfoFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                GradInfoRecGF_EndOfGradFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        GraduateInfoFile_FO.close();
    }
    public void MakeEmailDomainFile() {
        try {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            LoadCountryTable();
            SortedDomainFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Return statement
            CobUtil.returnRecord(WorkFile, null);
            if(i == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                WorkRec_EndOfWorkFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((WorkRec == WorkRec_EndOfWorkFile))) {
                // Move statement
                GradInfoRecSF_StudentNameSF.valueStr = WorkRec_StudentNameWF.valueStr;
                // Move statement
                GradInfoRecSF_GradYearSF.doublevalue = WorkRec_GradYearWF.doublevalue;
                // Move statement
                GradInfoRecSF_CourseNameSF.valueStr = CourseTable_FILLER_CourseName(CourseCodeWF).valueStr;
                // Move statement
                GradInfoRecSF_EmailDomainSF.valueStr = WorkRec_EmailDomainWF.valueStr;
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                Cidx.valueStr = 1
                // Search statement
                bool found = false;
                bool endoftable = false;
                do {
                    endoftable = CobUtil.fetchNext(CountryTable_Country);
                    if(CountryTable_Country_CountryCode(Cidx).valueStr == WorkRec_CountryCodeWF.valueStr) {
                found = true;
                        // Move statement
                        GradInfoRecSF_CountryNameSF.valueStr = CountryTable_Country_CountryName(Cidx).valueStr;
                    }
                } while (!found || !endoftable);
                if(endoftable && !found) {
                    // Move statement
                    GradInfoRecSF_CountryNameSF.valueStr = "Code not found";
                }
                // Write statement
                BufferedWriter CountryFilebw = CountryFile_FO.getWriter();
                GradInfoRecSF.write(CountryFilebw);
                // Return statement
                CobUtil.returnRecord(WorkFile, null);
                if(i == 1) {
                    // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                    // in some cases it could be safely commented.
                    WorkRec_EndOfWorkFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                }
            }
            SortedDomainFile_FO.close();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void LoadCountryTable() {
        BufferedReader CountryFilebr = CountryFile_FO.getReader();
        CountryFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i2 = CountryFile_DI.read(CountryFilebr);
        if(i2 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            CountryRec_EndOfCountryFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        for(Cidx.valueStr = 1; !((CountryRec == CountryRec_EndOfCountryFile)); Cidx.valueStr = Cidx.valueStr + 1) {
            // Move statement
            CountryTable_Country(Cidx).valueStr = CountryRec.valueStr;
            // Read statement
            int i3 = CountryFile_DI.read(CountryFilebr);
            if(i3 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                CountryRec_EndOfCountryFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        CountryFile_FO.close();
    }
}
