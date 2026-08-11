import java.io.*;
import fileio.*;

class TERMINAL_EXAM extends Object{
    DspFileObject UNSORTED_NAMES_FO;
    DspFileObject WORK_FILE_FO;
    DspFileObject SORTED_NAMES_FO;
    DspFileObject ERROR_FILE_FO;
    UNSORTED_NAMESDataItem UNSORTED_NAMES_DI;
    DspFieldData UNSORTED_REC;
    SORTED_NAMESDataItem SORTED_NAMES_DI;
    DspFieldData SORTED_REC;
    ERROR_FILEDataItem ERROR_FILE_DI;
    DspFieldData ERROR_REC;
    DspFieldData COUNTY_TABLE;
    DspFieldData COUNTY_TABLE_COUNTY_VALUES;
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
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData filler;
    DspFieldData COUNTY_TABLE_FILLER_COUNTY_NAME;
    DspFieldData filler;
    DspFieldData FILLER_END_OF_FILE;
    DspFieldData LOWER_CASE;
    DspFieldData UPPER_CASE;
    DspFieldData HOLD_ITEMS;
    DspFieldData HOLD_ITEMS_HOLD_CLIENT;
    DspFieldData HOLD_ITEMS_HOLD_NAME;
    DspFieldData HOLD_ITEMS_HOLD_COUNTY;
    DspFieldData HOLD_ITEMS_HOLD_CLIENT_NO;
    DspFieldData PTR_ITEMS;
    DspFieldData PTR_ITEMS_UNSTR_PTR;
    DspFieldData PTR_ITEMS_UNSTR_PTR_END_OF_ADDRESS;
    DspFieldData PTR_ITEMS_UNSTR_PTR_END_OF_NAME;
    DspFieldData PTR_ITEMS_STR_PTR;
    DspFieldData PTR_ITEMS_NAME_END;

    TERMINAL_EXAM(){
        UNSORTED_NAMES_FO = new DspFileObject("CLIENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        WORK_FILE_FO = new DspFileObject("TEMP.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SORTED_NAMES_FO = new DspFileObject("SCLIENTS.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        ERROR_FILE_FO = new DspFileObject("ERROR.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        UNSORTED_REC= new DspFieldData("UNSORTED_REC", DspDataTypes.CB_CHRPTR, 99, 0, "X(99)");
        SORTED_REC= new DspFieldData("SORTED_REC", DspDataTypes.CB_CHRPTR, 101, 0, "X(101)");
        ERROR_REC= new DspFieldData("ERROR_REC", DspDataTypes.CB_CHRPTR, 99, 0, "X(99)");
        COUNTY_TABLE= new DspFieldData("COUNTY_TABLE", DspDataTypes.CB_NULL, 0, 0, " ");
        COUNTY_TABLE_COUNTY_VALUES= new DspFieldData("COUNTY_TABLE_COUNTY_VALUES", DspDataTypes.CB_NULL, 0, 0, " ");
        COUNTY_TABLE.addchild(COUNTY_TABLE_COUNTY_VALUES);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        COUNTY_TABLE_COUNTY_VALUES.addchild(filler);
        filler= new DspFieldData("filler", DspDataTypes.CB_NULL, 0, 0, " ");
        COUNTY_TABLE.addchild(filler);
        COUNTY_TABLE_FILLER_COUNTY_NAME= new DspFieldData("COUNTY_TABLE_FILLER_COUNTY_NAME", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        filler.addchild(COUNTY_TABLE_FILLER_COUNTY_NAME);
        filler= new DspFieldData("filler", DspDataTypes.CB_FLOAT, 1, 0, "9");
        FILLER_END_OF_FILE= new DspFieldData("FILLER_END_OF_FILE", DspDataTypes.CB_INT, 0, 0, " ");
        filler.addchild(FILLER_END_OF_FILE);
        LOWER_CASE= new DspFieldData("LOWER_CASE", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        UPPER_CASE= new DspFieldData("UPPER_CASE", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        HOLD_ITEMS= new DspFieldData("HOLD_ITEMS", DspDataTypes.CB_NULL, 0, 0, " ");
        HOLD_ITEMS_HOLD_CLIENT= new DspFieldData("HOLD_ITEMS_HOLD_CLIENT", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        HOLD_ITEMS.addchild(HOLD_ITEMS_HOLD_CLIENT);
        HOLD_ITEMS_HOLD_NAME= new DspFieldData("HOLD_ITEMS_HOLD_NAME", DspDataTypes.CB_CHRPTR, 35, 0, "X(35)");
        HOLD_ITEMS.addchild(HOLD_ITEMS_HOLD_NAME);
        HOLD_ITEMS_HOLD_COUNTY= new DspFieldData("HOLD_ITEMS_HOLD_COUNTY", DspDataTypes.CB_CHRPTR, 11, 0, "X(11)");
        HOLD_ITEMS.addchild(HOLD_ITEMS_HOLD_COUNTY);
        HOLD_ITEMS_HOLD_CLIENT_NO= new DspFieldData("HOLD_ITEMS_HOLD_CLIENT_NO", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        HOLD_ITEMS.addchild(HOLD_ITEMS_HOLD_CLIENT_NO);
        PTR_ITEMS= new DspFieldData("PTR_ITEMS", DspDataTypes.CB_NULL, 0, 0, " ");
        PTR_ITEMS_UNSTR_PTR= new DspFieldData("PTR_ITEMS_UNSTR_PTR", DspDataTypes.CB_FLOAT, 2, 0, "99");
        PTR_ITEMS.addchild(PTR_ITEMS_UNSTR_PTR);
        PTR_ITEMS_UNSTR_PTR_END_OF_ADDRESS= new DspFieldData("PTR_ITEMS_UNSTR_PTR_END_OF_ADDRESS", DspDataTypes.CB_INT, 0, 0, " ");
        PTR_ITEMS_UNSTR_PTR.addchild(PTR_ITEMS_UNSTR_PTR_END_OF_ADDRESS);
        PTR_ITEMS_UNSTR_PTR_END_OF_NAME= new DspFieldData("PTR_ITEMS_UNSTR_PTR_END_OF_NAME", DspDataTypes.CB_INT, 0, 0, " ");
        PTR_ITEMS_UNSTR_PTR.addchild(PTR_ITEMS_UNSTR_PTR_END_OF_NAME);
        PTR_ITEMS_STR_PTR= new DspFieldData("PTR_ITEMS_STR_PTR", DspDataTypes.CB_FLOAT, 2, 0, "99");
        PTR_ITEMS.addchild(PTR_ITEMS_STR_PTR);
        PTR_ITEMS_NAME_END= new DspFieldData("PTR_ITEMS_NAME_END", DspDataTypes.CB_FLOAT, 2, 0, "99");
        PTR_ITEMS.addchild(PTR_ITEMS_NAME_END);
    }

    void perform() {
        CONVERT_FILE();
        CONVERT_RECORDS();
        UNPACK_RECORDS();
        RESTRUCTURE_NAME();
    }
    public void CONVERT_FILE() {
        // Sort statement
        Sorter srt0 = CobUtil.getSorter();
        Vector <KeyType> keys0 = new Vector <KeyType>();
        keys0.add(new KeyType(1, WORK_REC_COUNTY_NO));
        keys0.add(new KeyType(1, WORK_REC_CLIENT_NAME));
        srt0.addKeys(keys0);
        Vector <String> outfiles0 = new Vector();
        outfiles0.add(new String(SORTED_NAMES);
        srt0.addOutputFiles(outfiles0);
        CONVERT-RECORDS();
        srt0.sort();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void CONVERT_RECORDS() {
        BufferedReader UNSORTED_NAMESbr = UNSORTED_NAMES_FO.getReader();
        UNSORTED_NAMES_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        ERROR_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = UNSORTED_NAMES_DI.read(UNSORTED_NAMESbr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            FILLER_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((FILLER == FILLER_END_OF_FILE))) {
            // from para to para. : (XXX: 301-YTI)
            UNPACK_RECORDS();
        }
        ERROR_FILE_FO.close();
        UNSORTED_NAMES_FO.close();
    }
    public void UNPACK_RECORDS() {
        try {
            BufferedReader UNSORTED_NAMESbr = UNSORTED_NAMES_FO.getReader();
            // Move statement
            WORK_REC.valueStr = DspConstants.SPACES;
            // Move statement
            PTR_ITEMS_UNSTR_PTR.doublevalue = 1;
            // UNSTRING statement. 
            java.util.Vector <Object> fields0 = new java.util.Vector <Object>();
            fields0.add(HOLD_ITEMS_HOLD_CLIENT);
            fields0.add(WORK_REC_CLIENT_ADDRESS);
            fields0.add(HOLD_ITEMS_HOLD_CLIENT_NO);
            java.util.Vector<String> delims0 = new java.util.Vector<String>();
            delims0.add(new String(","));
            CobUtil.unString(UNSORTED_REC.valueStr, fields0, delims0, null);
            // Move statement
            WORK_REC_CLIENT_NO.doublevalue = HOLD_ITEMS_HOLD_CLIENT_NO.valueStr;
            // Perform statement
            while ( !((PTR_ITEMS_UNSTR_PTR == PTR_ITEMS_UNSTR_PTR_END_OF_ADDRESS))) {
                // UNSTRING statement. 
                java.util.Vector <Object> fields1 = new java.util.Vector <Object>();
                fields1.add(HOLD_ITEMS_HOLD_COUNTY);
                java.util.Vector<String> delims1 = new java.util.Vector<String>();
                delims1.add(new String(DspConstants.SPACES));
                CobUtil.unString(WORK_REC_CLIENT_ADDRESS.valueStr, fields1, delims1, PTR_ITEMS_UNSTR_PTR.intValue);
            }
            // Inspect statement
            StringInstector strinsp0 = new StringInspector(HOLD_ITEMS_HOLD_COUNTY.valueStr);
            ConvertingItem citem0 = new ConvertingItem(LOWER_CASE.valueStr, UPPER_CASE.valueStr);
            strinsp0.addConvertingItem(citem0);
            // Search statement
            bool found = false;
            bool endoftable = false;
            do {
                endoftable = CobUtil.fetchNext(COUNTY_TABLE_FILLER_COUNTY_NAME);
                if((COUNTY_TABLE_FILLER_COUNTY_NAME(COUNTY_NUM).valueStr == HOLD_ITEMS_HOLD_COUNTY.valueStr)) {
                    // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                    // in some cases it could be safely commented.
                    WORK_REC_COUNTY_NO.doublevalue = COUNTY_NUM
                    // Perform statement
                    // from para to para. : (XXX: 301-YTI)
                    RESTRUCTURE_NAME();
                    // Release statement : (XXX: 822 : CHECK)
                    CobUtil.addSortRecord(WORK_REC, null);
                }
            } while (!found || !endoftable);
            if(endoftable && !found) {
                // Write statement
                BufferedWriter UNSORTED_NAMESbw = UNSORTED_NAMES_FO.getWriter();
                ERROR_REC.write(UNSORTED_NAMESbw);
            }
            // Move statement
            UNSORTED_REC.valueStr = DspConstants.SPACES;
            // Read statement
            int i1 = UNSORTED_NAMES_DI.read(UNSORTED_NAMESbr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                FILLER_END_OF_FILE.intValue = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void RESTRUCTURE_NAME() {
        // Move statement
        PTR_ITEMS_UNSTR_PTR.doublevalue = 1;
        PTR_ITEMS_STR_PTR.doublevalue = 1;
        // Perform statement
        while ( !((PTR_ITEMS_UNSTR_PTR == PTR_ITEMS_UNSTR_PTR_END_OF_NAME))) {
            // Move statement
            PTR_ITEMS_NAME_END.doublevalue = PTR_ITEMS_UNSTR_PTR.doublevalue;
            // UNSTRING statement. 
            java.util.Vector <Object> fields2 = new java.util.Vector <Object>();
            fields2.add(HOLD_ITEMS_HOLD_NAME);
            java.util.Vector<String> delims2 = new java.util.Vector<String>();
            delims2.add(new String(DspConstants.SPACES));
            CobUtil.unString(HOLD_ITEMS_HOLD_CLIENT.valueStr, fields2, delims2, PTR_ITEMS_UNSTR_PTR.intValue);
        }
        // STRING statement. 
        WORK_REC_CLIENT_NAME = CobUtil.appendString(WORK_REC_CLIENT_NAME, HOLD_ITEMS_HOLD_NAME.valueStr, DspConstants.SPACES, PTR_ITEMS_STR_PTR);
        WORK_REC_CLIENT_NAME = CobUtil.appendString(WORK_REC_CLIENT_NAME, DspConstants.SPACES, null, PTR_ITEMS_STR_PTR);
        // Move statement
        PTR_ITEMS_UNSTR_PTR.doublevalue = 1;
        // Perform statement
        while ( !(PTR_ITEMS_UNSTR_PTR.doublevalue >= PTR_ITEMS_NAME_END.doublevalue)) {
            // UNSTRING statement. 
            java.util.Vector <Object> fields3 = new java.util.Vector <Object>();
            fields3.add(HOLD_ITEMS_HOLD_NAME);
            java.util.Vector<String> delims3 = new java.util.Vector<String>();
            delims3.add(new String(DspConstants.SPACES));
            CobUtil.unString(HOLD_ITEMS_HOLD_CLIENT.valueStr, fields3, delims3, PTR_ITEMS_UNSTR_PTR.intValue);
            // STRING statement. 
            WORK_REC_CLIENT_NAME = CobUtil.appendString(WORK_REC_CLIENT_NAME, HOLD_ITEMS_HOLD_NAME.valueStr, DspConstants.SPACES, PTR_ITEMS_STR_PTR);
            WORK_REC_CLIENT_NAME = CobUtil.appendString(WORK_REC_CLIENT_NAME, DspConstants.SPACES, null, PTR_ITEMS_STR_PTR);
        }
    }
}
