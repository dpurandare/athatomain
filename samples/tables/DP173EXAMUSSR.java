import java.io.*;
import fileio.*;

class DP173EXAMUSSR extends Object{
    DspFileObject VESSEL_FILE_FO;
    DspFileObject WORK_FILE_FO;
    DspFileObject SORTED_FILE_FO;
    DspFileObject PRINT_FILE_FO;
    VESSEL_FILEDataItem VESSEL_FILE_DI;
    DspFieldData FA_VESSEL_RECORD;
    DspFieldData FA_VESSEL_RECORD_FA_VESSEL_NAME;
    DspFieldData FA_VESSEL_RECORD_FA_VESSEL_TYPE;
    DspFieldData FA_VESSEL_RECORD_FA_VESSEL_TYPE_SUBMARINE;
    DspFieldData FA_VESSEL_RECORD_FA_TONNAGE;
    DspFieldData FA_VESSEL_RECORD_FA_TONNAGE_MAJOR_VESSEL;
    DspFieldData FA_VESSEL_RECORD_FA_CREW;
    DspFieldData FA_VESSEL_RECORD_FA_LOCATION_CODE;
    SORTED_FILEDataItem SORTED_FILE_DI;
    DspFieldData FC_VESSEL_RECORD;
    DspFieldData FC_VESSEL_RECORD_FC_VESSEL_NAME;
    DspFieldData FC_VESSEL_RECORD_FC_TYPE;
    DspFieldData FC_VESSEL_RECORD_FC_TONNAGE;
    DspFieldData FC_VESSEL_RECORD_FC_CREW;
    DspFieldData FC_VESSEL_RECORD_FC_LOCATION;
    PRINT_FILEDataItem PRINT_FILE_DI;
    DspFieldData FD_PRINT_RECORD;
    DspFieldData WA_DETAIL_LINE;
    DspFieldData WA_DETAIL_LINE_WA_PRINT_LOCATION;
    DspFieldData WA_DETAIL_LINE_WA_PRINT_FUNCTION;
    DspFieldData WA_DETAIL_LINE_WA_PRINT_NAME;
    DspFieldData WA_DETAIL_LINE_WA_PRINT_TONNAGE;
    DspFieldData WA_DETAIL_LINE_WA_PRINT_CREW;
    DspFieldData WA_DETAIL_LINE_WA_PRINT_MONTHLY_COST;
    DspFieldData WB_MAIN_HEADING;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData WC_TITLES;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData WD_NAME_TABLE;
    DspFieldData WD_NAME_TABLE_WD_TABLE_VALUES;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData WD_NAME_TABLE_FILLER_WD_VESSEL_FUNCTION;
    DspFieldData WE_RATE_TABLE;
    DspFieldData WE_RATE_TABLE_WE_TABLE_VALUES;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData WE_RATE_TABLE_FILLER_WE_LOCATION;
    DspFieldData WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE;
    DspFieldData WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE_WE_MONTHLY_RATE;
    DspFieldData WF_LOCATION_TABLE;
    DspFieldData WF_LOCATION_TABLE_WF_TABLE_VALUES;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData WF_LOCATION_TABLE_FILLER_WF_LOCATION;
    DspFieldData WG_FLAGS;
    DspFieldData WG_FLAGS_IS_IT_END_OF_FILE;
    DspFieldData WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE;
    DspFieldData WH_OTHER_VARIABLES;
    DspFieldData WH_OTHER_VARIABLES_WH_PREVIOUS_TYPE;
    DspFieldData WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION;
    DspFieldData WH_OTHER_VARIABLES_WH_MONTHLY_TOTAL;

    DP173EXAMUSSR(){
        VESSEL_FILE_FO = new DspFileObject("UVMF.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WORK_FILE_FO = new DspFileObject("WORK.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SORTED_FILE_FO = new DspFileObject("SORTED.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PRINT_FILE_FO = new DspFileObject("USSRSHIP.RPT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        FA_VESSEL_RECORD= new DspFieldData("FA_VESSEL_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        FA_VESSEL_RECORD_FA_VESSEL_NAME= new DspFieldData("FA_VESSEL_RECORD_FA_VESSEL_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        FA_VESSEL_RECORD.addchild(FA_VESSEL_RECORD_FA_VESSEL_NAME);
        FA_VESSEL_RECORD_FA_VESSEL_TYPE= new DspFieldData("FA_VESSEL_RECORD_FA_VESSEL_TYPE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        FA_VESSEL_RECORD.addchild(FA_VESSEL_RECORD_FA_VESSEL_TYPE);
        FA_VESSEL_RECORD_FA_VESSEL_TYPE_SUBMARINE= new DspFieldData("FA_VESSEL_RECORD_FA_VESSEL_TYPE_SUBMARINE", DspDataTypes.CB_INT, 0, 0, " ");
        FA_VESSEL_RECORD_FA_VESSEL_TYPE.addchild(FA_VESSEL_RECORD_FA_VESSEL_TYPE_SUBMARINE);
        FA_VESSEL_RECORD_FA_TONNAGE= new DspFieldData("FA_VESSEL_RECORD_FA_TONNAGE", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        FA_VESSEL_RECORD.addchild(FA_VESSEL_RECORD_FA_TONNAGE);
        FA_VESSEL_RECORD_FA_TONNAGE_MAJOR_VESSEL= new DspFieldData("FA_VESSEL_RECORD_FA_TONNAGE_MAJOR_VESSEL", DspDataTypes.CB_INT, 0, 0, " ");
        FA_VESSEL_RECORD_FA_TONNAGE.addchild(FA_VESSEL_RECORD_FA_TONNAGE_MAJOR_VESSEL);
        FA_VESSEL_RECORD_FA_CREW= new DspFieldData("FA_VESSEL_RECORD_FA_CREW", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        FA_VESSEL_RECORD.addchild(FA_VESSEL_RECORD_FA_CREW);
        FA_VESSEL_RECORD_FA_LOCATION_CODE= new DspFieldData("FA_VESSEL_RECORD_FA_LOCATION_CODE", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        FA_VESSEL_RECORD.addchild(FA_VESSEL_RECORD_FA_LOCATION_CODE);
        FC_VESSEL_RECORD= new DspFieldData("FC_VESSEL_RECORD", DspDataTypes.CB_NULL, 0, 0, " ");
        FC_VESSEL_RECORD_FC_VESSEL_NAME= new DspFieldData("FC_VESSEL_RECORD_FC_VESSEL_NAME", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        FC_VESSEL_RECORD.addchild(FC_VESSEL_RECORD_FC_VESSEL_NAME);
        FC_VESSEL_RECORD_FC_TYPE= new DspFieldData("FC_VESSEL_RECORD_FC_TYPE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        FC_VESSEL_RECORD.addchild(FC_VESSEL_RECORD_FC_TYPE);
        FC_VESSEL_RECORD_FC_TONNAGE= new DspFieldData("FC_VESSEL_RECORD_FC_TONNAGE", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        FC_VESSEL_RECORD.addchild(FC_VESSEL_RECORD_FC_TONNAGE);
        FC_VESSEL_RECORD_FC_CREW= new DspFieldData("FC_VESSEL_RECORD_FC_CREW", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        FC_VESSEL_RECORD.addchild(FC_VESSEL_RECORD_FC_CREW);
        FC_VESSEL_RECORD_FC_LOCATION= new DspFieldData("FC_VESSEL_RECORD_FC_LOCATION", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FC_VESSEL_RECORD.addchild(FC_VESSEL_RECORD_FC_LOCATION);
        FD_PRINT_RECORD= new DspFieldData("FD_PRINT_RECORD", DspDataTypes.CB_CHRPTR, 97, 0, "X(97)");
        WA_DETAIL_LINE= new DspFieldData("WA_DETAIL_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        WA_DETAIL_LINE_WA_PRINT_LOCATION= new DspFieldData("WA_DETAIL_LINE_WA_PRINT_LOCATION", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        WA_DETAIL_LINE.addchild(WA_DETAIL_LINE_WA_PRINT_LOCATION);
        WA_DETAIL_LINE_WA_PRINT_FUNCTION= new DspFieldData("WA_DETAIL_LINE_WA_PRINT_FUNCTION", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        WA_DETAIL_LINE.addchild(WA_DETAIL_LINE_WA_PRINT_FUNCTION);
        WA_DETAIL_LINE_WA_PRINT_NAME= new DspFieldData("WA_DETAIL_LINE_WA_PRINT_NAME", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        WA_DETAIL_LINE.addchild(WA_DETAIL_LINE_WA_PRINT_NAME);
        WA_DETAIL_LINE_WA_PRINT_TONNAGE= new DspFieldData("WA_DETAIL_LINE_WA_PRINT_TONNAGE", DspDataTypes.CB_FLOAT, 25, 0, "B");
        WA_DETAIL_LINE.addchild(WA_DETAIL_LINE_WA_PRINT_TONNAGE);
        WA_DETAIL_LINE_WA_PRINT_CREW= new DspFieldData("WA_DETAIL_LINE_WA_PRINT_CREW", DspDataTypes.CB_FLOAT, 25, 0, "B");
        WA_DETAIL_LINE.addchild(WA_DETAIL_LINE_WA_PRINT_CREW);
        WA_DETAIL_LINE_WA_PRINT_MONTHLY_COST= new DspFieldData("WA_DETAIL_LINE_WA_PRINT_MONTHLY_COST", DspDataTypes.CB_FLOAT, 35, 0, "B");
        WA_DETAIL_LINE.addchild(WA_DETAIL_LINE_WA_PRINT_MONTHLY_COST);
        WB_MAIN_HEADING= new DspFieldData("WB_MAIN_HEADING", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 25, 0, "X(25)");
        WB_MAIN_HEADING.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 42, 0, "X(42)");
        WB_MAIN_HEADING.addchild(filler);
        WC_TITLES= new DspFieldData("WC_TITLES", DspDataTypes.CB_NULL, 0, 0, " ");
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 47, 0, "X(47)");
        WC_TITLES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        WC_TITLES.addchild(filler);
        WD_NAME_TABLE= new DspFieldData("WD_NAME_TABLE", DspDataTypes.CB_NULL, 0, 0, " ");
        WD_NAME_TABLE_WD_TABLE_VALUES= new DspFieldData("WD_NAME_TABLE_WD_TABLE_VALUES", DspDataTypes.CB_NULL, 0, 0, " ");
        WD_NAME_TABLE.addchild(WD_NAME_TABLE_WD_TABLE_VALUES);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        WD_NAME_TABLE_WD_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        WD_NAME_TABLE.addchild(filler);
        WD_NAME_TABLE_FILLER_WD_VESSEL_FUNCTION= new DspFieldData("WD_NAME_TABLE_FILLER_WD_VESSEL_FUNCTION", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        filler.addchild(WD_NAME_TABLE_FILLER_WD_VESSEL_FUNCTION);
        WE_RATE_TABLE= new DspFieldData("WE_RATE_TABLE", DspDataTypes.CB_NULL, 0, 0, " ");
        WE_RATE_TABLE_WE_TABLE_VALUES= new DspFieldData("WE_RATE_TABLE_WE_TABLE_VALUES", DspDataTypes.CB_NULL, 0, 0, " ");
        WE_RATE_TABLE.addchild(WE_RATE_TABLE_WE_TABLE_VALUES);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 48, 0, "X(48)");
        WE_RATE_TABLE_WE_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 48, 0, "X(48)");
        WE_RATE_TABLE_WE_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 48, 0, "X(48)");
        WE_RATE_TABLE_WE_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 48, 0, "X(48)");
        WE_RATE_TABLE_WE_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 48, 0, "X(48)");
        WE_RATE_TABLE_WE_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        WE_RATE_TABLE.addchild(filler);
        WE_RATE_TABLE_FILLER_WE_LOCATION= new DspFieldData("WE_RATE_TABLE_FILLER_WE_LOCATION", DspDataTypes.CB_NULL, 0, 0, " ");
        filler.addchild(WE_RATE_TABLE_FILLER_WE_LOCATION);
        WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE= new DspFieldData("WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE", DspDataTypes.CB_NULL, 0, 0, " ");
        WE_RATE_TABLE_FILLER_WE_LOCATION.addchild(WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE);
        WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE_WE_MONTHLY_RATE= new DspFieldData("WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE_WE_MONTHLY_RATE", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE.addchild(WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE_WE_MONTHLY_RATE);
        WF_LOCATION_TABLE= new DspFieldData("WF_LOCATION_TABLE", DspDataTypes.CB_NULL, 0, 0, " ");
        WF_LOCATION_TABLE_WF_TABLE_VALUES= new DspFieldData("WF_LOCATION_TABLE_WF_TABLE_VALUES", DspDataTypes.CB_NULL, 0, 0, " ");
        WF_LOCATION_TABLE.addchild(WF_LOCATION_TABLE_WF_TABLE_VALUES);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        WF_LOCATION_TABLE_WF_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        WF_LOCATION_TABLE_WF_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        WF_LOCATION_TABLE_WF_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        WF_LOCATION_TABLE_WF_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        WF_LOCATION_TABLE_WF_TABLE_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        WF_LOCATION_TABLE.addchild(filler);
        WF_LOCATION_TABLE_FILLER_WF_LOCATION= new DspFieldData("WF_LOCATION_TABLE_FILLER_WF_LOCATION", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        filler.addchild(WF_LOCATION_TABLE_FILLER_WF_LOCATION);
        WG_FLAGS= new DspFieldData("WG_FLAGS", DspDataTypes.CB_NULL, 0, 0, " ");
        WG_FLAGS_IS_IT_END_OF_FILE= new DspFieldData("WG_FLAGS_IS_IT_END_OF_FILE", DspDataTypes.CB_CHRPTR, 3, 0, "X(3)");
        WG_FLAGS.addchild(WG_FLAGS_IS_IT_END_OF_FILE);
        WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE= new DspFieldData("WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        WG_FLAGS_IS_IT_END_OF_FILE.addchild(WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE);
        WH_OTHER_VARIABLES= new DspFieldData("WH_OTHER_VARIABLES", DspDataTypes.CB_NULL, 0, 0, " ");
        WH_OTHER_VARIABLES_WH_PREVIOUS_TYPE= new DspFieldData("WH_OTHER_VARIABLES_WH_PREVIOUS_TYPE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        WH_OTHER_VARIABLES.addchild(WH_OTHER_VARIABLES_WH_PREVIOUS_TYPE);
        WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION= new DspFieldData("WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        WH_OTHER_VARIABLES.addchild(WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION);
        WH_OTHER_VARIABLES_WH_MONTHLY_TOTAL= new DspFieldData("WH_OTHER_VARIABLES_WH_MONTHLY_TOTAL", DspDataTypes.CB_FLOAT, 8, 0, "9(8)");
        WH_OTHER_VARIABLES.addchild(WH_OTHER_VARIABLES_WH_MONTHLY_TOTAL);
    }

    void perform() {
    }
    void MAIN() {
        CJ10_START();
        CJ20_PRODUCE_REPORT();
        CJ30_PRODUCE_REPORT_FOR_LOCATION();
    }
    public void CJ10_START() {
        try {
            BufferedReader SORTED_FILEbr = SORTED_FILE_FO.getReader();
            // Sort statement
            Sorter srt0 = CobUtil.getSorter();
            Vector <KeyType> keys0 = new Vector <KeyType>();
            keys0.add(new KeyType(1, FB_WORK_RECORD_FB_LOCATION_CODE));
            keys0.add(new KeyType(1, FB_WORK_RECORD_FB_VESSEL_TYPE));
            srt0.addKeys(keys0);
            Vector <String> outfiles0 = new Vector();
            outfiles0.add(new String(SORTED_FILE);
            srt0.addOutputFiles(outfiles0);
            SELECT-MAJOR-SHIPS();
            srt0.sort();
            SORTED_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            PRINT_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
            // Read statement
            int i0 = SORTED_FILE_DI.read(SORTED_FILEbr);
            if(i0 == 1) {
                // Move statement
                WG_FLAGS_IS_IT_END_OF_FILE.valueStr = "YES";
            }
            // Move statement
            FD_PRINT_RECORD.valueStr = DspConstants.SPACES;
            // Write statement
            BufferedWriter VESSEL_FILEbw = VESSEL_FILE_FO.getWriter();
            FD_PRINT_RECORD.write(VESSEL_FILEbw);
            // Write statement
            BufferedWriter VESSEL_FILEbw = VESSEL_FILE_FO.getWriter();
            FD_PRINT_RECORD.write(VESSEL_FILEbw);
            // Write statement
            BufferedWriter VESSEL_FILEbw = VESSEL_FILE_FO.getWriter();
            FD_PRINT_RECORD.write(VESSEL_FILEbw);
            // Perform statement
            while ( !((WG_FLAGS_IS_IT_END_OF_FILE == WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE))) {
                // from para to para. : (XXX: 301-YTI)
                CJ20_PRODUCE_REPORT();
            }
            PRINT_FILE_FO.close();
            SORTED_FILE_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void CJ20_PRODUCE_REPORT() {
        // Move statement
        WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION.valueStr = FC_VESSEL_RECORD_FC_LOCATION.doublevalue;
        // Move statement
        WA_DETAIL_LINE_WA_PRINT_LOCATION.valueStr = WF_LOCATION_TABLE_FILLER_WF_LOCATION(FC_LOCATION).valueStr;
        // Perform statement
        while ( !(FC_VESSEL_RECORD_FC_LOCATION.doublevalue != WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION.valueStr || ((WG_FLAGS_IS_IT_END_OF_FILE == WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE)))) {
            // from para to para. : (XXX: 301-YTI)
            CJ30_PRODUCE_REPORT_FOR_LOCATION();
        }
    }
    public void CJ30_PRODUCE_REPORT_FOR_LOCATION() {
        // Move statement
        WH_OTHER_VARIABLES_WH_PREVIOUS_TYPE.doublevalue = FC_VESSEL_RECORD_FC_TYPE.doublevalue;
        // Move statement
        WA_DETAIL_LINE_WA_PRINT_FUNCTION.valueStr = WD_NAME_TABLE_FILLER_WD_VESSEL_FUNCTION(FC_TYPE).valueStr;
        // Perform statement
        while ( !(FC_VESSEL_RECORD_FC_TYPE.doublevalue != WH_OTHER_VARIABLES_WH_PREVIOUS_TYPE.doublevalue || (FC_VESSEL_RECORD_FC_LOCATION.doublevalue != WH_OTHER_VARIABLES_WH_PREVIOUS_LOCATION.valueStr) || ((WG_FLAGS_IS_IT_END_OF_FILE == WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE)))) {
            // from para to para. : (XXX: 301-YTI)
            CJ40_PRODUCE_FUNCTION_REPORT();
        }
    }
    public void CJ40_PRODUCE_FUNCTION_REPORT() {
        try {
            BufferedReader SORTED_FILEbr = SORTED_FILE_FO.getReader();
            // Multiply statement
            WH_OTHER_VARIABLES_WH_MONTHLY_TOTAL.doublevalue = FC_VESSEL_RECORD_FC_CREW.doublevalue * WE_RATE_TABLE_FILLER_WE_LOCATION_WE_VESSEL_TYPE_WE_MONTHLY_RATE(FC_TYPEFC_LOCATION).doublevalue;
            // Move statement
            WA_DETAIL_LINE_WA_PRINT_MONTHLY_COST.doublevalue = WH_OTHER_VARIABLES_WH_MONTHLY_TOTAL.doublevalue;
            // Move statement
            WA_DETAIL_LINE_WA_PRINT_CREW.doublevalue = FC_VESSEL_RECORD_FC_CREW.doublevalue;
            // Move statement
            WA_DETAIL_LINE_WA_PRINT_TONNAGE.doublevalue = FC_VESSEL_RECORD_FC_TONNAGE.doublevalue;
            // Move statement
            WA_DETAIL_LINE_WA_PRINT_NAME.valueStr = FC_VESSEL_RECORD_FC_VESSEL_NAME.valueStr;
            // Write statement
            BufferedWriter VESSEL_FILEbw = VESSEL_FILE_FO.getWriter();
            FD_PRINT_RECORD.write(VESSEL_FILEbw);
            // Move statement
            WA_DETAIL_LINE.valueStr = DspConstants.SPACES;
            // Read statement
            int i1 = SORTED_FILE_DI.read(SORTED_FILEbr);
            if(i1 == 1) {
                // Move statement
                WG_FLAGS_IS_IT_END_OF_FILE.valueStr = "YES";
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    void SELECT_MAJOR_SHIPS() {
        CJ10_START_PROCEDURE();
        CJ20_GET_MAJOR_VESSELS();
        CJ30_EXIT_SELECT_MAJOR_SHIPS();
    }
    public void CJ10_START_PROCEDURE() {
        BufferedReader VESSEL_FILEbr = VESSEL_FILE_FO.getReader();
        VESSEL_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        // Read statement
        int i2 = VESSEL_FILE_DI.read(VESSEL_FILEbr);
        if(i2 == 1) {
            // Move statement
            WG_FLAGS_IS_IT_END_OF_FILE.valueStr = "YES";
        }
        // Perform statement
        while ( !((WG_FLAGS_IS_IT_END_OF_FILE == WG_FLAGS_IS_IT_END_OF_FILE_END_OF_FILE))) {
            // from para to para. : (XXX: 301-YTI)
            CJ20_GET_MAJOR_VESSELS();
        }
        VESSEL_FILE_FO.close();
        // Move statement
        WG_FLAGS_IS_IT_END_OF_FILE.valueStr = "NO";
        // GO TO statement
        30-EXIT-SELECT-MAJOR-SHIPS();
    }
    public void CJ20_GET_MAJOR_VESSELS() {
        BufferedReader VESSEL_FILEbr = VESSEL_FILE_FO.getReader();
        // If-Else statement
        if((FA_VESSEL_RECORD_FA_VESSEL_TYPE == FA_VESSEL_RECORD_FA_VESSEL_TYPE_SUBMARINE) || ((FA_VESSEL_RECORD_FA_TONNAGE == FA_VESSEL_RECORD_FA_TONNAGE_MAJOR_VESSEL))) {
            // Release statement : (XXX: 822 : CHECK)
            CobUtil.addSortRecord(FB_WORK_RECORD, FA_VESSEL_RECORD);
        } 
        // Read statement
        int i3 = VESSEL_FILE_DI.read(VESSEL_FILEbr);
        if(i3 == 1) {
            // Move statement
            WG_FLAGS_IS_IT_END_OF_FILE.valueStr = "YES";
        }
    }
    public void CJ30_EXIT_SELECT_MAJOR_SHIPS() {
        // Exit statement
        return;
    }
}
