import java.io.*;
import fileio.*;

class DueSubsRpt extends Object{
    DspFileObject DueSubsFile_FO;
    DspFileObject WorkFile_FO;
    DspFileObject DueSubsReport_FO;
    DspFileObject SortedSubsFile_FO;
    DspFileObject CountryFile_FO;
    DueSubsFileDataItem DueSubsFile_DI;
    DspFieldData DueSubsRec;
    DspFieldData DueSubsRec_EndOfDueSubsFile;
    DspFieldData DueSubsRec_CustomerNameDS;
    DspFieldData DueSubsRec_PayMethodDS;
    DspFieldData DueSubsRec_PayFreqDS;
    DspFieldData filler;
    DspFieldData DueSubsRec_CountryCodeDS;
    DueSubsReportDataItem DueSubsReport_DI;
    DspFieldData PrintLine;
    SortedSubsFileDataItem SortedSubsFile_DI;
    DspFieldData SortedSubsRec;
    DspFieldData SortedSubsRec_EndOfSortedSubs;
    DspFieldData SortedSubsRec_CustomerNameSS;
    DspFieldData SortedSubsRec_PayMethodSS;
    DspFieldData SortedSubsRec_PayMethodSS_ByVisa;
    DspFieldData SortedSubsRec_PayMethodSS_ByAccess;
    DspFieldData SortedSubsRec_PayMethodSS_ByExpress;
    DspFieldData SortedSubsRec_PayMethodSS_ByCheque;
    DspFieldData SortedSubsRec_PayFreqSS;
    DspFieldData SortedSubsRec_CountryNameSS;
    DspFieldData SortedSubsRec_CountryCodeSS;
    CountryFileDataItem CountryFile_DI;
    DspFieldData CountryRec;
    DspFieldData CountryRec_EndOfCountryFile;
    DspFieldData CountryRec_CountryCodeCF;
    DspFieldData CountryRec_CountryNameCF;
    DspFieldData CountryRec_ExchangeRateCF;
    DspFieldData MethodTable;
    DspFieldData MethodTable_PayMethodMT;
    DspFieldData FreqTable;
    DspFieldData FreqTable_SubsFT;
    DspFieldData CountryTable;
    DspFieldData CountryTable_Country;
    DspFieldData CountryTable_Country_CountryCodeCT;
    DspFieldData CountryTable_Country_CountryNameCT;
    DspFieldData CountryTable_Country_ExchangeRateCT;
    DspFieldData ReportHeadingLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData ReportUnderline;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData TopicHeadingLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData CustLine;
    DspFieldData CustLine_PrnCountryName;
    DspFieldData CustLine_PrnCustName;
    DspFieldData CustLine_PrnPayMethod;
    DspFieldData CustLine_PrnSubs;
    DspFieldData CustLine_PrnLCSubs;
    DspFieldData VisaLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData VisaLine_PrnVisaTotal;
    DspFieldData AccessLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData AccessLine_PrnAccessTotal;
    DspFieldData AmExLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData AmExLine_PrnAmExTotal;
    DspFieldData ChequeLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData ChequeLine_PrnChequeTotal;
    DspFieldData VisaTotalLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData VisaTotalLine_PrnVisaFinalTotal;
    DspFieldData AccessTotalLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData AccessTotalLine_PrnAccessFinalTotal;
    DspFieldData AmExTotalLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData AmExTotalLine_PrnAMExFinalTotal;
    DspFieldData ChequeTotalLine;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData ChequeTotalLine_PrnChequeFinalTotal;
    DspFieldData SubTotals;
    DspFieldData SubTotals_VisaTotal;
    DspFieldData SubTotals_AccessTotal;
    DspFieldData SubTotals_AmExTotal;
    DspFieldData SubTotals_ChequeTotal;
    DspFieldData FinalTotals;
    DspFieldData FinalTotals_VisaFinalTotal;
    DspFieldData FinalTotals_AccessFinalTotal;
    DspFieldData FinalTotals_AmExFinalTotal;
    DspFieldData FinalTotals_ChequeFinalTotal;
    DspFieldData PrevCountryCode;
    DspFieldData ExchangeRate;
    DspFieldData LCSubs;

    DueSubsRpt(){
        DueSubsFile_FO = new DspFileObject("DUESUBS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WorkFile_FO = new DspFileObject("SORT.TMP", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        DueSubsReport_FO = new DspFileObject("DUESUBS.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SortedSubsFile_FO = new DspFileObject("SORTSUBS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        CountryFile_FO = new DspFileObject("COUNTRY.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        DueSubsRec= new DspFieldData("DueSubsRec", DspDataTypes.CB_NULL, 0, 0, " ");
        DueSubsRec_EndOfDueSubsFile= new DspFieldData("DueSubsRec_EndOfDueSubsFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        DueSubsRec.addchild(DueSubsRec_EndOfDueSubsFile);
        DueSubsRec_CustomerNameDS= new DspFieldData("DueSubsRec_CustomerNameDS", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        DueSubsRec.addchild(DueSubsRec_CustomerNameDS);
        DueSubsRec_PayMethodDS= new DspFieldData("DueSubsRec_PayMethodDS", DspDataTypes.CB_FLOAT, 1, 0, "9");
        DueSubsRec.addchild(DueSubsRec_PayMethodDS);
        DueSubsRec_PayFreqDS= new DspFieldData("DueSubsRec_PayFreqDS", DspDataTypes.CB_FLOAT, 1, 0, "9");
        DueSubsRec.addchild(DueSubsRec_PayFreqDS);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 24, 0, "X(24)");
        DueSubsRec.addchild(filler);
        DueSubsRec_CountryCodeDS= new DspFieldData("DueSubsRec_CountryCodeDS", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        DueSubsRec.addchild(DueSubsRec_CountryCodeDS);
        PrintLine= new DspFieldData("PrintLine", DspDataTypes.CB_CHRPTR, 77, 0, "X(77)");
        SortedSubsRec= new DspFieldData("SortedSubsRec", DspDataTypes.CB_NULL, 0, 0, " ");
        SortedSubsRec_EndOfSortedSubs= new DspFieldData("SortedSubsRec_EndOfSortedSubs", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SortedSubsRec.addchild(SortedSubsRec_EndOfSortedSubs);
        SortedSubsRec_CustomerNameSS= new DspFieldData("SortedSubsRec_CustomerNameSS", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        SortedSubsRec.addchild(SortedSubsRec_CustomerNameSS);
        SortedSubsRec_PayMethodSS= new DspFieldData("SortedSubsRec_PayMethodSS", DspDataTypes.CB_FLOAT, 1, 0, "9");
        SortedSubsRec.addchild(SortedSubsRec_PayMethodSS);
        SortedSubsRec_PayMethodSS_ByVisa= new DspFieldData("SortedSubsRec_PayMethodSS_ByVisa", DspDataTypes.CB_INT, 0, 0, " ");
        SortedSubsRec_PayMethodSS.addchild(SortedSubsRec_PayMethodSS_ByVisa);
        SortedSubsRec_PayMethodSS_ByAccess= new DspFieldData("SortedSubsRec_PayMethodSS_ByAccess", DspDataTypes.CB_INT, 0, 0, " ");
        SortedSubsRec_PayMethodSS.addchild(SortedSubsRec_PayMethodSS_ByAccess);
        SortedSubsRec_PayMethodSS_ByExpress= new DspFieldData("SortedSubsRec_PayMethodSS_ByExpress", DspDataTypes.CB_INT, 0, 0, " ");
        SortedSubsRec_PayMethodSS.addchild(SortedSubsRec_PayMethodSS_ByExpress);
        SortedSubsRec_PayMethodSS_ByCheque= new DspFieldData("SortedSubsRec_PayMethodSS_ByCheque", DspDataTypes.CB_INT, 0, 0, " ");
        SortedSubsRec_PayMethodSS.addchild(SortedSubsRec_PayMethodSS_ByCheque);
        SortedSubsRec_PayFreqSS= new DspFieldData("SortedSubsRec_PayFreqSS", DspDataTypes.CB_FLOAT, 1, 0, "9");
        SortedSubsRec.addchild(SortedSubsRec_PayFreqSS);
        SortedSubsRec_CountryNameSS= new DspFieldData("SortedSubsRec_CountryNameSS", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        SortedSubsRec.addchild(SortedSubsRec_CountryNameSS);
        SortedSubsRec_CountryCodeSS= new DspFieldData("SortedSubsRec_CountryCodeSS", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        SortedSubsRec.addchild(SortedSubsRec_CountryCodeSS);
        CountryRec= new DspFieldData("CountryRec", DspDataTypes.CB_NULL, 0, 0, " ");
        CountryRec_EndOfCountryFile= new DspFieldData("CountryRec_EndOfCountryFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        CountryRec.addchild(CountryRec_EndOfCountryFile);
        CountryRec_CountryCodeCF= new DspFieldData("CountryRec_CountryCodeCF", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        CountryRec.addchild(CountryRec_CountryCodeCF);
        CountryRec_CountryNameCF= new DspFieldData("CountryRec_CountryNameCF", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CountryRec.addchild(CountryRec_CountryNameCF);
        CountryRec_ExchangeRateCF= new DspFieldData("CountryRec_ExchangeRateCF", DspDataTypes.CB_FLOAT, 15, 5, "9");
        CountryRec.addchild(CountryRec_ExchangeRateCF);
        MethodTable= new DspFieldData("MethodTable", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        MethodTable_PayMethodMT= new DspFieldData("MethodTable_PayMethodMT", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        MethodTable.addchild(MethodTable_PayMethodMT);
        FreqTable= new DspFieldData("FreqTable", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        FreqTable_SubsFT= new DspFieldData("FreqTable_SubsFT", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        FreqTable.addchild(FreqTable_SubsFT);
        CountryTable= new DspFieldData("CountryTable", DspDataTypes.CB_NULL, 0, 0, " ");
        CountryTable_Country= new DspFieldData("CountryTable_Country", DspDataTypes.CB_NULL, 0, 0, " ");
        CountryTable.addchild(CountryTable_Country);
        CountryTable_Country_CountryCodeCT= new DspFieldData("CountryTable_Country_CountryCodeCT", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        CountryTable_Country.addchild(CountryTable_Country_CountryCodeCT);
        CountryTable_Country_CountryNameCT= new DspFieldData("CountryTable_Country_CountryNameCT", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CountryTable_Country.addchild(CountryTable_Country_CountryNameCT);
        CountryTable_Country_ExchangeRateCT= new DspFieldData("CountryTable_Country_ExchangeRateCT", DspDataTypes.CB_FLOAT, 15, 5, "9");
        CountryTable_Country.addchild(CountryTable_Country_ExchangeRateCT);
        ReportHeadingLine= new DspFieldData("ReportHeadingLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 18, 0, "X(18)");
        ReportHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        ReportHeadingLine.addchild(filler);
        ReportUnderline= new DspFieldData("ReportUnderline", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        ReportUnderline.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 37, 0, "X(37)");
        ReportUnderline.addchild(filler);
        TopicHeadingLine= new DspFieldData("TopicHeadingLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 12, 0, "X(12)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 13, 0, "X(13)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 12, 0, "X(12)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
        TopicHeadingLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        TopicHeadingLine.addchild(filler);
        CustLine= new DspFieldData("CustLine", DspDataTypes.CB_NULL, 0, 0, " ");
        CustLine_PrnCountryName= new DspFieldData("CustLine_PrnCountryName", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        CustLine.addchild(CustLine_PrnCountryName);
        CustLine_PrnCustName= new DspFieldData("CustLine_PrnCustName", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        CustLine.addchild(CustLine_PrnCustName);
        CustLine_PrnPayMethod= new DspFieldData("CustLine_PrnPayMethod", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        CustLine.addchild(CustLine_PrnPayMethod);
        CustLine_PrnSubs= new DspFieldData("CustLine_PrnSubs", DspDataTypes.CB_FLOAT, 15, 0, "B");
        CustLine.addchild(CustLine_PrnSubs);
        CustLine_PrnLCSubs= new DspFieldData("CustLine_PrnLCSubs", DspDataTypes.CB_FLOAT, 35, 0, "B");
        CustLine.addchild(CustLine_PrnLCSubs);
        VisaLine= new DspFieldData("VisaLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 41, 0, "X(41)");
        VisaLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        VisaLine.addchild(filler);
        VisaLine_PrnVisaTotal= new DspFieldData("VisaLine_PrnVisaTotal", DspDataTypes.CB_FLOAT, 20, 0, "$");
        VisaLine.addchild(VisaLine_PrnVisaTotal);
        AccessLine= new DspFieldData("AccessLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 41, 0, "X(41)");
        AccessLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        AccessLine.addchild(filler);
        AccessLine_PrnAccessTotal= new DspFieldData("AccessLine_PrnAccessTotal", DspDataTypes.CB_FLOAT, 20, 0, "$");
        AccessLine.addchild(AccessLine_PrnAccessTotal);
        AmExLine= new DspFieldData("AmExLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 41, 0, "X(41)");
        AmExLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        AmExLine.addchild(filler);
        AmExLine_PrnAmExTotal= new DspFieldData("AmExLine_PrnAmExTotal", DspDataTypes.CB_FLOAT, 20, 0, "$");
        AmExLine.addchild(AmExLine_PrnAmExTotal);
        ChequeLine= new DspFieldData("ChequeLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 41, 0, "X(41)");
        ChequeLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        ChequeLine.addchild(filler);
        ChequeLine_PrnChequeTotal= new DspFieldData("ChequeLine_PrnChequeTotal", DspDataTypes.CB_FLOAT, 20, 0, "$");
        ChequeLine.addchild(ChequeLine_PrnChequeTotal);
        VisaTotalLine= new DspFieldData("VisaTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        VisaTotalLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        VisaTotalLine.addchild(filler);
        VisaTotalLine_PrnVisaFinalTotal= new DspFieldData("VisaTotalLine_PrnVisaFinalTotal", DspDataTypes.CB_FLOAT, 30, 0, "$");
        VisaTotalLine.addchild(VisaTotalLine_PrnVisaFinalTotal);
        AccessTotalLine= new DspFieldData("AccessTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        AccessTotalLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        AccessTotalLine.addchild(filler);
        AccessTotalLine_PrnAccessFinalTotal= new DspFieldData("AccessTotalLine_PrnAccessFinalTotal", DspDataTypes.CB_FLOAT, 30, 0, "$");
        AccessTotalLine.addchild(AccessTotalLine_PrnAccessFinalTotal);
        AmExTotalLine= new DspFieldData("AmExTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        AmExTotalLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        AmExTotalLine.addchild(filler);
        AmExTotalLine_PrnAMExFinalTotal= new DspFieldData("AmExTotalLine_PrnAMExFinalTotal", DspDataTypes.CB_FLOAT, 30, 0, "$");
        AmExTotalLine.addchild(AmExTotalLine_PrnAMExFinalTotal);
        ChequeTotalLine= new DspFieldData("ChequeTotalLine", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        ChequeTotalLine.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 23, 0, "X(23)");
        ChequeTotalLine.addchild(filler);
        ChequeTotalLine_PrnChequeFinalTotal= new DspFieldData("ChequeTotalLine_PrnChequeFinalTotal", DspDataTypes.CB_FLOAT, 30, 0, "$");
        ChequeTotalLine.addchild(ChequeTotalLine_PrnChequeFinalTotal);
        SubTotals= new DspFieldData("SubTotals", DspDataTypes.CB_NULL, 0, 0, " ");
        SubTotals_VisaTotal= new DspFieldData("SubTotals_VisaTotal", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        SubTotals.addchild(SubTotals_VisaTotal);
        SubTotals_AccessTotal= new DspFieldData("SubTotals_AccessTotal", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        SubTotals.addchild(SubTotals_AccessTotal);
        SubTotals_AmExTotal= new DspFieldData("SubTotals_AmExTotal", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        SubTotals.addchild(SubTotals_AmExTotal);
        SubTotals_ChequeTotal= new DspFieldData("SubTotals_ChequeTotal", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        SubTotals.addchild(SubTotals_ChequeTotal);
        FinalTotals= new DspFieldData("FinalTotals", DspDataTypes.CB_NULL, 0, 0, " ");
        FinalTotals_VisaFinalTotal= new DspFieldData("FinalTotals_VisaFinalTotal", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        FinalTotals.addchild(FinalTotals_VisaFinalTotal);
        FinalTotals_AccessFinalTotal= new DspFieldData("FinalTotals_AccessFinalTotal", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        FinalTotals.addchild(FinalTotals_AccessFinalTotal);
        FinalTotals_AmExFinalTotal= new DspFieldData("FinalTotals_AmExFinalTotal", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        FinalTotals.addchild(FinalTotals_AmExFinalTotal);
        FinalTotals_ChequeFinalTotal= new DspFieldData("FinalTotals_ChequeFinalTotal", DspDataTypes.CB_FLOAT, 7, 0, "9(7)");
        FinalTotals.addchild(FinalTotals_ChequeFinalTotal);
        PrevCountryCode= new DspFieldData("PrevCountryCode", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        ExchangeRate= new DspFieldData("ExchangeRate", DspDataTypes.CB_FLOAT, 15, 5, "9");
        LCSubs= new DspFieldData("LCSubs", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
    }

    void perform() {
        ProduceSubscriptionsReport();
        LoadCountryTable();
        RestructureRecords();
        PrintReportBody();
    }
    public void ProduceSubscriptionsReport() {
        try {
            BufferedReader SortedSubsFilebr = SortedSubsFile_FO.getReader();
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            LoadCountryTable();
            // Sort statement
            Sorter srt0 = CobUtil.getSorter();
            Vector <KeyType> keys0 = new Vector <KeyType>();
            keys0.add(new KeyType(1, WorkRec_CountryNameWF));
            keys0.add(new KeyType(1, WorkRec_CustomerNameWF));
            srt0.addKeys(keys0);
            Vector <String> outfiles0 = new Vector();
            outfiles0.add(new String(SortedSubsFile);
            srt0.addOutputFiles(outfiles0);
            RestructureRecords();
            srt0.sort();
            SortedSubsFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            DueSubsReport_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Read statement
            int i0 = SortedSubsFile_DI.read(SortedSubsFilebr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SortedSubsRec_EndOfSortedSubs.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((SortedSubsRec == SortedSubsRec_EndOfSortedSubs))) {
                // from para to para. : (XXX: 301-YTI)
                PrintReportBody();
            }
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PrintFinalTotals();
            SortedSubsFile_FO.close();
            DueSubsReport_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void LoadCountryTable() {
        BufferedReader CountryFilebr = CountryFile_FO.getReader();
        // Move statement
        CountryTable.valueStr = DspConstants.HIGHVALUES;
        CountryFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i1 = CountryFile_DI.read(CountryFilebr);
        if(i1 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            CountryRec_EndOfCountryFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        for(CIDX.valueStr = 1; !((CountryRec == CountryRec_EndOfCountryFile)); CIDX.valueStr = CIDX.valueStr + 1) {
            // Move statement
            CountryTable_Country(CIDX).valueStr = CountryRec.valueStr;
            // Read statement
            int i2 = CountryFile_DI.read(CountryFilebr);
            if(i2 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                CountryRec_EndOfCountryFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        CountryFile_FO.close();
    }
    public void RestructureRecords() {
        BufferedReader DueSubsFilebr = DueSubsFile_FO.getReader();
        DueSubsFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i3 = DueSubsFile_DI.read(DueSubsFilebr);
        if(i3 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            DueSubsRec_EndOfDueSubsFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((DueSubsRec == DueSubsRec_EndOfDueSubsFile))) {
            // Move statement
            WorkRec_CustomerNameWF.valueStr = DueSubsRec_CustomerNameDS.valueStr;
            // Move statement
            WorkRec_PayMethodWF.doublevalue = DueSubsRec_PayMethodDS.doublevalue;
            // Move statement
            WorkRec_PayFreqWF.doublevalue = DueSubsRec_PayFreqDS.doublevalue;
            // Move statement
            WorkRec_CountryCodeWF.valueStr = DueSubsRec_CountryCodeDS.valueStr;
            // Search statement
            bool found = false;
            bool endoftable = false;
            do {
                endoftable = CobUtil.fetchNext(CountryTable_Country);
                if((CountryTable_Country_CountryCodeCT(CIDX).valueStr == DueSubsRec_CountryCodeDS.valueStr)) {
                    // Move statement
                    WorkRec_CountryNameWF.valueStr = CountryTable_Country_CountryNameCT(CIDX).valueStr;
                }
            } while (!found || !endoftable);
            if(endoftable && !found) {
                // Display statement
                System.out.printf("%s%s%s\n", "Name for ", DueSubsRec_CountryCodeDS.valueStr, " not found.");
            }
            // Release statement : (XXX: 822 : CHECK)
            CobUtil.addSortRecord(WorkRec, null);
            // Read statement
            int i4 = DueSubsFile_DI.read(DueSubsFilebr);
            if(i4 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                DueSubsRec_EndOfDueSubsFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        DueSubsFile_FO.close();
    }
    public void PrintReportBody() {
        try {
            // Move statement
            CustLine_PrnCountryName.valueStr = SortedSubsRec_CountryNameSS.valueStr;
            // Move statement
            PrevCountryCode.valueStr = SortedSubsRec_CountryCodeSS.valueStr;
            // Search statement
            bool found = false;
            bool endoftable = false;
            do {
                endoftable = CobUtil.fetchNext(CountryTable_Country);
                if((CountryTable_Country_CountryCodeCT(CIDX).valueStr == SortedSubsRec_CountryCodeSS.valueStr)) {
                    // Move statement
                    ExchangeRate.doublevalue = CountryTable_Country_ExchangeRateCT(CIDX).doublevalue;
                }
            } while (!found || !endoftable);
            if(endoftable && !found) {
                // Display statement
                System.out.printf("%s%s%s\n", "Name for ", SortedSubsRec_CountryCodeSS.valueStr, " not found.");
            }
            // Move statement
            SubTotals.valueStr = DspConstants.ZEROS;
            // Perform statement
            while ( !(SortedSubsRec_CountryCodeSS.valueStr != PrevCountryCode.valueStr || ((SortedSubsRec == SortedSubsRec_EndOfSortedSubs)))) {
                // from para to para. : (XXX: 301-YTI)
                PrintCountryLines();
            }
            // Move statement
            VisaLine_PrnVisaTotal.doublevalue = SubTotals_VisaTotal.doublevalue;
            // Move statement
            AccessLine_PrnAccessTotal.doublevalue = SubTotals_AccessTotal.doublevalue;
            // Move statement
            AmExLine_PrnAmExTotal.doublevalue = SubTotals_AmExTotal.doublevalue;
            // Move statement
            ChequeLine_PrnChequeTotal.doublevalue = SubTotals_ChequeTotal.doublevalue;
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void PrintCountryLines() {
        try {
            BufferedReader SortedSubsFilebr = SortedSubsFile_FO.getReader();
            // Move statement
            CustLine_PrnCustName.valueStr = SortedSubsRec_CustomerNameSS.valueStr;
            // Move statement
            CustLine_PrnPayMethod.valueStr = MethodTable_PayMethodMT(PayMethodSS).valueStr;
            // Move statement
            CustLine_PrnSubs.doublevalue = FreqTable_SubsFT(PayFreqSS).doublevalue;
            // Compute statement
            CustLine_PrnLCSubs.doublevalue = FreqTable_SubsFT(PayFreqSS).doublevalue * ExchangeRate.doublevalue;
            // Evaluate statement
            if(
                (SortedSubsRec_PayMethodSS.doublevalue == SortedSubsRec_PayMethodSS_ByVisa.doublevalue)
                ) {
                    // Add statement
                    SubTotals_VisaTotal.doublevalue = SubTotals_VisaTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                    FinalTotals_VisaFinalTotal.doublevalue = FinalTotals_VisaFinalTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                }
            else if(
                (SortedSubsRec_PayMethodSS.doublevalue == SortedSubsRec_PayMethodSS_ByAccess.doublevalue)
                ) {
                    // Add statement
                    SubTotals_AccessTotal.doublevalue = SubTotals_AccessTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                    FinalTotals_AccessFinalTotal.doublevalue = FinalTotals_AccessFinalTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                }
            else if(
                (SortedSubsRec_PayMethodSS.doublevalue == SortedSubsRec_PayMethodSS_ByExpress.doublevalue)
                ) {
                    // Add statement
                    SubTotals_AmExTotal.doublevalue = SubTotals_AmExTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                    FinalTotals_AmExFinalTotal.doublevalue = FinalTotals_AmExFinalTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                }
            else if(
                (SortedSubsRec_PayMethodSS.doublevalue == SortedSubsRec_PayMethodSS_ByCheque.doublevalue)
                ) {
                    // Add statement
                    SubTotals_ChequeTotal.doublevalue = SubTotals_ChequeTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                    FinalTotals_ChequeFinalTotal.doublevalue = FinalTotals_ChequeFinalTotal.doublevalue + FreqTable_SubsFT(PayFreqSS).doublevalue;
                }
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Move statement
            CustLine_PrnCountryName.valueStr = DspConstants.SPACES;
            // Read statement
            int i5 = SortedSubsFile_DI.read(SortedSubsFilebr);
            if(i5 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SortedSubsRec_EndOfSortedSubs.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void PrintFinalTotals() {
        try {
            // Move statement
            VisaTotalLine_PrnVisaFinalTotal.doublevalue = FinalTotals_VisaFinalTotal.doublevalue;
            // Move statement
            AccessTotalLine_PrnAccessFinalTotal.doublevalue = FinalTotals_AccessFinalTotal.doublevalue;
            // Move statement
            AmExTotalLine_PrnAMExFinalTotal.doublevalue = FinalTotals_AmExFinalTotal.doublevalue;
            // Move statement
            ChequeTotalLine_PrnChequeFinalTotal.doublevalue = FinalTotals_ChequeFinalTotal.doublevalue;
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
            // Write statement
            BufferedWriter DueSubsFilebw = DueSubsFile_FO.getWriter();
            PrintLine.write(DueSubsFilebw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
