import java.io.*;
import fileio.*;

class DB101A extends Object{
    DspFileObject PRINT_FILE_FO;
    PRINT_FILEDataItem PRINT_FILE_DI;
    DspFieldData PRINT_REC;
    DspFieldData DUMMY_RECORD;
    DspFieldData A;
    DspFieldData B;
    DspFieldData C;
    DspFieldData D;
    DspFieldData RESULT_FLAG;
    DspFieldData DBLINE_HOLD;
    DspFieldData DBNAME_HOLD;
    DspFieldData DBCONT_HOLD;
    DspFieldData FIVE;
    DspFieldData SIZE_19;
    DspFieldData SIZE_19_FILLER;
    DspFieldData SIZE_19_SIZE_18;
    DspFieldData SIZE_19_SIZE_18_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_FILLER;
    DspFieldData SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_SIZE_5;
    DspFieldData TEST_RESULTS;
    DspFieldData TEST_RESULTS_FILLER;
    DspFieldData TEST_RESULTS_FEATURE;
    DspFieldData TEST_RESULTS_FILLER;
    DspFieldData TEST_RESULTS_P_OR_F;
    DspFieldData TEST_RESULTS_FILLER;
    DspFieldData TEST_RESULTS_PAR_NAME;
    DspFieldData TEST_RESULTS_PAR_NAME_FILLER;
    DspFieldData TEST_RESULTS_PAR_NAME_PARDOT_X;
    DspFieldData TEST_RESULTS_PAR_NAME_DOTVALUE;
    DspFieldData TEST_RESULTS_PAR_NAME_FILLER;
    DspFieldData TEST_RESULTS_FILLER;
    DspFieldData TEST_RESULTS_RE_MARK;
    DspFieldData TEST_COMPUTED;
    DspFieldData TEST_COMPUTED_FILLER;
    DspFieldData TEST_COMPUTED_FILLER;
    DspFieldData TEST_COMPUTED_COMPUTED_X;
    DspFieldData TEST_COMPUTED_COMPUTED_X_COMPUTED_A;
    DspFieldData TEST_COMPUTED_COMPUTED_X_COMPUTED_N;
    DspFieldData TEST_COMPUTED_COMPUTED_X_COMPUTED_0V18;
    DspFieldData TEST_COMPUTED_COMPUTED_X_COMPUTED_4V14;
    DspFieldData TEST_COMPUTED_COMPUTED_X_COMPUTED_14V4;
    DspFieldData TEST_COMPUTED_COMPUTED_X_CM_18V0;
    DspFieldData TEST_COMPUTED_COMPUTED_X_CM_18V0_COMPUTED_18V0;
    DspFieldData TEST_COMPUTED_COMPUTED_X_CM_18V0_FILLER;
    DspFieldData TEST_COMPUTED_COMPUTED_X_FILLER;
    DspFieldData TEST_CORRECT;
    DspFieldData TEST_CORRECT_FILLER;
    DspFieldData TEST_CORRECT_FILLER;
    DspFieldData TEST_CORRECT_CORRECT_X;
    DspFieldData TEST_CORRECT_CORRECT_X_CORRECT_A;
    DspFieldData TEST_CORRECT_CORRECT_X_CORRECT_N;
    DspFieldData TEST_CORRECT_CORRECT_X_CORRECT_0V18;
    DspFieldData TEST_CORRECT_CORRECT_X_CORRECT_4V14;
    DspFieldData TEST_CORRECT_CORRECT_X_CORRECT_14V4;
    DspFieldData TEST_CORRECT_CORRECT_X_CR_18V0;
    DspFieldData TEST_CORRECT_CORRECT_X_CR_18V0_CORRECT_18V0;
    DspFieldData TEST_CORRECT_CORRECT_X_CR_18V0_FILLER;
    DspFieldData TEST_CORRECT_CORRECT_X_FILLER;
    DspFieldData CCVS_C_1;
    DspFieldData CCVS_C_1_FILLER;
    DspFieldData CCVS_C_1_FILLER;
    DspFieldData CCVS_C_2;
    DspFieldData CCVS_C_2_FILLER;
    DspFieldData CCVS_C_2_FILLER;
    DspFieldData CCVS_C_2_FILLER;
    DspFieldData CCVS_C_2_FILLER;
    DspFieldData CCVS_C_2_FILLER;
    DspFieldData REC_SKL_SUB;
    DspFieldData REC_CT;
    DspFieldData DELETE_CNT;
    DspFieldData XRROR_COUNTER;
    DspFieldData INSPECT_COUNTER;
    DspFieldData PASS_COUNTER;
    DspFieldData TOTAL_XRROR;
    DspFieldData XRROR_HOLD;
    DspFieldData DUMMY_HOLD;
    DspFieldData RECORD_COUNT;
    DspFieldData CCVS_H_1;
    DspFieldData CCVS_H_1_FILLER;
    DspFieldData CCVS_H_1_FILLER;
    DspFieldData CCVS_H_1_FILLER;
    DspFieldData CCVS_H_2;
    DspFieldData CCVS_H_2_FILLER;
    DspFieldData CCVS_H_2_FILLER;
    DspFieldData CCVS_H_2_TEST_ID;
    DspFieldData CCVS_H_2_FILLER;
    DspFieldData CCVS_H_3;
    DspFieldData CCVS_H_3_FILLER;
    DspFieldData CCVS_H_3_FILLER;
    DspFieldData CCVS_H_3_FILLER;
    DspFieldData CCVS_E_1;
    DspFieldData CCVS_E_1_FILLER;
    DspFieldData CCVS_E_1_FILLER;
    DspFieldData CCVS_E_1_ID_AGAIN;
    DspFieldData CCVS_E_1_FILLER;
    DspFieldData CCVS_E_2;
    DspFieldData CCVS_E_2_FILLER;
    DspFieldData CCVS_E_2_FILLER;
    DspFieldData CCVS_E_2_CCVS_E_2_2;
    DspFieldData CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL;
    DspFieldData CCVS_E_2_CCVS_E_2_2_FILLER;
    DspFieldData CCVS_E_2_CCVS_E_2_2_ENDER_DESC;
    DspFieldData CCVS_E_3;
    DspFieldData CCVS_E_3_FILLER;
    DspFieldData CCVS_E_3_FILLER;
    DspFieldData CCVS_E_3_FILLER;
    DspFieldData CCVS_E_3_FILLER;
    DspFieldData CCVS_E_3_FILLER;
    DspFieldData CCVS_E_4;
    DspFieldData CCVS_E_4_CCVS_E_4_1;
    DspFieldData CCVS_E_4_FILLER;
    DspFieldData CCVS_E_4_CCVS_E_4_2;
    DspFieldData CCVS_E_4_FILLER;
    DspFieldData XXINFO;
    DspFieldData XXINFO_FILLER;
    DspFieldData XXINFO_INFO_TEXT;
    DspFieldData XXINFO_INFO_TEXT_FILLER;
    DspFieldData XXINFO_INFO_TEXT_XXCOMPUTED;
    DspFieldData XXINFO_INFO_TEXT_FILLER;
    DspFieldData XXINFO_INFO_TEXT_XXCORRECT;
    DspFieldData HYPHEN_LINE;
    DspFieldData HYPHEN_LINE_FILLER;
    DspFieldData HYPHEN_LINE_FILLER;
    DspFieldData HYPHEN_LINE_FILLER;
    DspFieldData CCVS_PGM_ID;

    DB101A(){
        PRINT_FILE_FO = new DspFileObject("", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        PRINT_REC= new DspFieldData("PRINT_REC", DspDataTypes.CB_CHRPTR, 120, 0, "X(120)");
        DUMMY_RECORD= new DspFieldData("DUMMY_RECORD", DspDataTypes.CB_CHRPTR, 120, 0, "X(120)");
        A= new DspFieldData("A", DspDataTypes.CB_FLOAT, 1, 0, "9");
        B= new DspFieldData("B", DspDataTypes.CB_FLOAT, 1, 0, "9");
        C= new DspFieldData("C", DspDataTypes.CB_FLOAT, 1, 0, "9");
        D= new DspFieldData("D", DspDataTypes.CB_FLOAT, 2, 0, "99");
        RESULT_FLAG= new DspFieldData("RESULT_FLAG", DspDataTypes.CB_FLOAT, 2, 0, "99");
        DBLINE_HOLD= new DspFieldData("DBLINE_HOLD", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
        DBNAME_HOLD= new DspFieldData("DBNAME_HOLD", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        DBCONT_HOLD= new DspFieldData("DBCONT_HOLD", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        FIVE= new DspFieldData("FIVE", DspDataTypes.CB_FLOAT, 1, 0, "9");
        SIZE_19= new DspFieldData("SIZE_19", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_FILLER= new DspFieldData("SIZE_19_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19.addchild(SIZE_19_FILLER);
        SIZE_19_SIZE_18= new DspFieldData("SIZE_19_SIZE_18", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19.addchild(SIZE_19_SIZE_18);
        SIZE_19_SIZE_18_FILLER= new DspFieldData("SIZE_19_SIZE_18_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19_SIZE_18.addchild(SIZE_19_SIZE_18_FILLER);
        SIZE_19_SIZE_18_SIZE_17= new DspFieldData("SIZE_19_SIZE_18_SIZE_17", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18.addchild(SIZE_19_SIZE_18_SIZE_17);
        SIZE_19_SIZE_18_SIZE_17_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19_SIZE_18_SIZE_17.addchild(SIZE_19_SIZE_18_SIZE_17_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18_SIZE_17.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_FILLER", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10", DspDataTypes.CB_NULL, 0, 0, " ");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_FILLER= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_FILLER", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_FILLER);
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_SIZE_5= new DspFieldData("SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_SIZE_5", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10.addchild(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_SIZE_5);
        TEST_RESULTS= new DspFieldData("TEST_RESULTS", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_RESULTS_FILLER= new DspFieldData("TEST_RESULTS_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        TEST_RESULTS.addchild(TEST_RESULTS_FILLER);
        TEST_RESULTS_FEATURE= new DspFieldData("TEST_RESULTS_FEATURE", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        TEST_RESULTS.addchild(TEST_RESULTS_FEATURE);
        TEST_RESULTS_FILLER= new DspFieldData("TEST_RESULTS_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        TEST_RESULTS.addchild(TEST_RESULTS_FILLER);
        TEST_RESULTS_P_OR_F= new DspFieldData("TEST_RESULTS_P_OR_F", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        TEST_RESULTS.addchild(TEST_RESULTS_P_OR_F);
        TEST_RESULTS_FILLER= new DspFieldData("TEST_RESULTS_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        TEST_RESULTS.addchild(TEST_RESULTS_FILLER);
        TEST_RESULTS_PAR_NAME= new DspFieldData("TEST_RESULTS_PAR_NAME", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_RESULTS.addchild(TEST_RESULTS_PAR_NAME);
        TEST_RESULTS_PAR_NAME_FILLER= new DspFieldData("TEST_RESULTS_PAR_NAME_FILLER", DspDataTypes.CB_CHRPTR, 12, 0, "X(12)");
        TEST_RESULTS_PAR_NAME.addchild(TEST_RESULTS_PAR_NAME_FILLER);
        TEST_RESULTS_PAR_NAME_PARDOT_X= new DspFieldData("TEST_RESULTS_PAR_NAME_PARDOT_X", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        TEST_RESULTS_PAR_NAME.addchild(TEST_RESULTS_PAR_NAME_PARDOT_X);
        TEST_RESULTS_PAR_NAME_DOTVALUE= new DspFieldData("TEST_RESULTS_PAR_NAME_DOTVALUE", DspDataTypes.CB_FLOAT, 2, 0, "99");
        TEST_RESULTS_PAR_NAME.addchild(TEST_RESULTS_PAR_NAME_DOTVALUE);
        TEST_RESULTS_PAR_NAME_FILLER= new DspFieldData("TEST_RESULTS_PAR_NAME_FILLER", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        TEST_RESULTS_PAR_NAME.addchild(TEST_RESULTS_PAR_NAME_FILLER);
        TEST_RESULTS_FILLER= new DspFieldData("TEST_RESULTS_FILLER", DspDataTypes.CB_CHRPTR, 10, 0, "X(10)");
        TEST_RESULTS.addchild(TEST_RESULTS_FILLER);
        TEST_RESULTS_RE_MARK= new DspFieldData("TEST_RESULTS_RE_MARK", DspDataTypes.CB_CHRPTR, 61, 0, "X(61)");
        TEST_RESULTS.addchild(TEST_RESULTS_RE_MARK);
        TEST_COMPUTED= new DspFieldData("TEST_COMPUTED", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_COMPUTED_FILLER= new DspFieldData("TEST_COMPUTED_FILLER", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        TEST_COMPUTED.addchild(TEST_COMPUTED_FILLER);
        TEST_COMPUTED_FILLER= new DspFieldData("TEST_COMPUTED_FILLER", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        TEST_COMPUTED.addchild(TEST_COMPUTED_FILLER);
        TEST_COMPUTED_COMPUTED_X= new DspFieldData("TEST_COMPUTED_COMPUTED_X", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_COMPUTED.addchild(TEST_COMPUTED_COMPUTED_X);
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A= new DspFieldData("TEST_COMPUTED_COMPUTED_X_COMPUTED_A", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_COMPUTED_A);
        TEST_COMPUTED_COMPUTED_X_COMPUTED_N= new DspFieldData("TEST_COMPUTED_COMPUTED_X_COMPUTED_N", DspDataTypes.CB_FLOAT, 20, 0, "-");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_COMPUTED_N);
        TEST_COMPUTED_COMPUTED_X_COMPUTED_0V18= new DspFieldData("TEST_COMPUTED_COMPUTED_X_COMPUTED_0V18", DspDataTypes.CB_FLOAT, 15, 0, "-");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_COMPUTED_0V18);
        TEST_COMPUTED_COMPUTED_X_COMPUTED_4V14= new DspFieldData("TEST_COMPUTED_COMPUTED_X_COMPUTED_4V14", DspDataTypes.CB_FLOAT, 20, 0, "-");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_COMPUTED_4V14);
        TEST_COMPUTED_COMPUTED_X_COMPUTED_14V4= new DspFieldData("TEST_COMPUTED_COMPUTED_X_COMPUTED_14V4", DspDataTypes.CB_FLOAT, 20, 0, "-");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_COMPUTED_14V4);
        TEST_COMPUTED_COMPUTED_X_CM_18V0= new DspFieldData("TEST_COMPUTED_COMPUTED_X_CM_18V0", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_CM_18V0);
        TEST_COMPUTED_COMPUTED_X_CM_18V0_COMPUTED_18V0= new DspFieldData("TEST_COMPUTED_COMPUTED_X_CM_18V0_COMPUTED_18V0", DspDataTypes.CB_FLOAT, 10, 0, "-");
        TEST_COMPUTED_COMPUTED_X_CM_18V0.addchild(TEST_COMPUTED_COMPUTED_X_CM_18V0_COMPUTED_18V0);
        TEST_COMPUTED_COMPUTED_X_CM_18V0_FILLER= new DspFieldData("TEST_COMPUTED_COMPUTED_X_CM_18V0_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        TEST_COMPUTED_COMPUTED_X_CM_18V0.addchild(TEST_COMPUTED_COMPUTED_X_CM_18V0_FILLER);
        TEST_COMPUTED_COMPUTED_X_FILLER= new DspFieldData("TEST_COMPUTED_COMPUTED_X_FILLER", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        TEST_COMPUTED_COMPUTED_X.addchild(TEST_COMPUTED_COMPUTED_X_FILLER);
        TEST_CORRECT= new DspFieldData("TEST_CORRECT", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_CORRECT_FILLER= new DspFieldData("TEST_CORRECT_FILLER", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        TEST_CORRECT.addchild(TEST_CORRECT_FILLER);
        TEST_CORRECT_FILLER= new DspFieldData("TEST_CORRECT_FILLER", DspDataTypes.CB_CHRPTR, 17, 0, "X(17)");
        TEST_CORRECT.addchild(TEST_CORRECT_FILLER);
        TEST_CORRECT_CORRECT_X= new DspFieldData("TEST_CORRECT_CORRECT_X", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_CORRECT.addchild(TEST_CORRECT_CORRECT_X);
        TEST_CORRECT_CORRECT_X_CORRECT_A= new DspFieldData("TEST_CORRECT_CORRECT_X_CORRECT_A", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_CORRECT_A);
        TEST_CORRECT_CORRECT_X_CORRECT_N= new DspFieldData("TEST_CORRECT_CORRECT_X_CORRECT_N", DspDataTypes.CB_FLOAT, 20, 0, "-");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_CORRECT_N);
        TEST_CORRECT_CORRECT_X_CORRECT_0V18= new DspFieldData("TEST_CORRECT_CORRECT_X_CORRECT_0V18", DspDataTypes.CB_FLOAT, 15, 0, "-");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_CORRECT_0V18);
        TEST_CORRECT_CORRECT_X_CORRECT_4V14= new DspFieldData("TEST_CORRECT_CORRECT_X_CORRECT_4V14", DspDataTypes.CB_FLOAT, 20, 0, "-");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_CORRECT_4V14);
        TEST_CORRECT_CORRECT_X_CORRECT_14V4= new DspFieldData("TEST_CORRECT_CORRECT_X_CORRECT_14V4", DspDataTypes.CB_FLOAT, 20, 0, "-");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_CORRECT_14V4);
        TEST_CORRECT_CORRECT_X_CR_18V0= new DspFieldData("TEST_CORRECT_CORRECT_X_CR_18V0", DspDataTypes.CB_NULL, 0, 0, " ");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_CR_18V0);
        TEST_CORRECT_CORRECT_X_CR_18V0_CORRECT_18V0= new DspFieldData("TEST_CORRECT_CORRECT_X_CR_18V0_CORRECT_18V0", DspDataTypes.CB_FLOAT, 10, 0, "-");
        TEST_CORRECT_CORRECT_X_CR_18V0.addchild(TEST_CORRECT_CORRECT_X_CR_18V0_CORRECT_18V0);
        TEST_CORRECT_CORRECT_X_CR_18V0_FILLER= new DspFieldData("TEST_CORRECT_CORRECT_X_CR_18V0_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        TEST_CORRECT_CORRECT_X_CR_18V0.addchild(TEST_CORRECT_CORRECT_X_CR_18V0_FILLER);
        TEST_CORRECT_CORRECT_X_FILLER= new DspFieldData("TEST_CORRECT_CORRECT_X_FILLER", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        TEST_CORRECT_CORRECT_X.addchild(TEST_CORRECT_CORRECT_X_FILLER);
        CCVS_C_1= new DspFieldData("CCVS_C_1", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_C_1_FILLER= new DspFieldData("CCVS_C_1_FILLER", DspDataTypes.CB_CHRPTR, 99, 0, "X(99)");
        CCVS_C_1.addchild(CCVS_C_1_FILLER);
        CCVS_C_1_FILLER= new DspFieldData("CCVS_C_1_FILLER", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        CCVS_C_1.addchild(CCVS_C_1_FILLER);
        CCVS_C_2= new DspFieldData("CCVS_C_2", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_C_2_FILLER= new DspFieldData("CCVS_C_2_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        CCVS_C_2.addchild(CCVS_C_2_FILLER);
        CCVS_C_2_FILLER= new DspFieldData("CCVS_C_2_FILLER", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
        CCVS_C_2.addchild(CCVS_C_2_FILLER);
        CCVS_C_2_FILLER= new DspFieldData("CCVS_C_2_FILLER", DspDataTypes.CB_CHRPTR, 15, 0, "X(15)");
        CCVS_C_2.addchild(CCVS_C_2_FILLER);
        CCVS_C_2_FILLER= new DspFieldData("CCVS_C_2_FILLER", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        CCVS_C_2.addchild(CCVS_C_2_FILLER);
        CCVS_C_2_FILLER= new DspFieldData("CCVS_C_2_FILLER", DspDataTypes.CB_CHRPTR, 94, 0, "X(94)");
        CCVS_C_2.addchild(CCVS_C_2_FILLER);
        REC_SKL_SUB= new DspFieldData("REC_SKL_SUB", DspDataTypes.CB_FLOAT, 2, 0, "9(2)");
        REC_CT= new DspFieldData("REC_CT", DspDataTypes.CB_FLOAT, 2, 0, "99");
        DELETE_CNT= new DspFieldData("DELETE_CNT", DspDataTypes.CB_FLOAT, 3, 0, "999");
        XRROR_COUNTER= new DspFieldData("XRROR_COUNTER", DspDataTypes.CB_FLOAT, 3, 0, "999");
        INSPECT_COUNTER= new DspFieldData("INSPECT_COUNTER", DspDataTypes.CB_FLOAT, 3, 0, "999");
        PASS_COUNTER= new DspFieldData("PASS_COUNTER", DspDataTypes.CB_FLOAT, 3, 0, "999");
        TOTAL_XRROR= new DspFieldData("TOTAL_XRROR", DspDataTypes.CB_FLOAT, 3, 0, "999");
        XRROR_HOLD= new DspFieldData("XRROR_HOLD", DspDataTypes.CB_FLOAT, 3, 0, "999");
        DUMMY_HOLD= new DspFieldData("DUMMY_HOLD", DspDataTypes.CB_CHRPTR, 120, 0, "X(120)");
        RECORD_COUNT= new DspFieldData("RECORD_COUNT", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        CCVS_H_1= new DspFieldData("CCVS_H_1", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_H_1_FILLER= new DspFieldData("CCVS_H_1_FILLER", DspDataTypes.CB_CHRPTR, 27, 0, "X(27)");
        CCVS_H_1.addchild(CCVS_H_1_FILLER);
        CCVS_H_1_FILLER= new DspFieldData("CCVS_H_1_FILLER", DspDataTypes.CB_CHRPTR, 67, 0, "X(67)");
        CCVS_H_1.addchild(CCVS_H_1_FILLER);
        CCVS_H_1_FILLER= new DspFieldData("CCVS_H_1_FILLER", DspDataTypes.CB_CHRPTR, 26, 0, "X(26)");
        CCVS_H_1.addchild(CCVS_H_1_FILLER);
        CCVS_H_2= new DspFieldData("CCVS_H_2", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_H_2_FILLER= new DspFieldData("CCVS_H_2_FILLER", DspDataTypes.CB_CHRPTR, 52, 0, "X(52)");
        CCVS_H_2.addchild(CCVS_H_2_FILLER);
        CCVS_H_2_FILLER= new DspFieldData("CCVS_H_2_FILLER", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        CCVS_H_2.addchild(CCVS_H_2_FILLER);
        CCVS_H_2_TEST_ID= new DspFieldData("CCVS_H_2_TEST_ID", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        CCVS_H_2.addchild(CCVS_H_2_TEST_ID);
        CCVS_H_2_FILLER= new DspFieldData("CCVS_H_2_FILLER", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        CCVS_H_2.addchild(CCVS_H_2_FILLER);
        CCVS_H_3= new DspFieldData("CCVS_H_3", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_H_3_FILLER= new DspFieldData("CCVS_H_3_FILLER", DspDataTypes.CB_CHRPTR, 34, 0, "X(34)");
        CCVS_H_3.addchild(CCVS_H_3_FILLER);
        CCVS_H_3_FILLER= new DspFieldData("CCVS_H_3_FILLER", DspDataTypes.CB_CHRPTR, 58, 0, "X(58)");
        CCVS_H_3.addchild(CCVS_H_3_FILLER);
        CCVS_H_3_FILLER= new DspFieldData("CCVS_H_3_FILLER", DspDataTypes.CB_CHRPTR, 28, 0, "X(28)");
        CCVS_H_3.addchild(CCVS_H_3_FILLER);
        CCVS_E_1= new DspFieldData("CCVS_E_1", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_E_1_FILLER= new DspFieldData("CCVS_E_1_FILLER", DspDataTypes.CB_CHRPTR, 52, 0, "X(52)");
        CCVS_E_1.addchild(CCVS_E_1_FILLER);
        CCVS_E_1_FILLER= new DspFieldData("CCVS_E_1_FILLER", DspDataTypes.CB_CHRPTR, 14, 0, "X(14)");
        CCVS_E_1.addchild(CCVS_E_1_FILLER);
        CCVS_E_1_ID_AGAIN= new DspFieldData("CCVS_E_1_ID_AGAIN", DspDataTypes.CB_CHRPTR, 9, 0, "X(9)");
        CCVS_E_1.addchild(CCVS_E_1_ID_AGAIN);
        CCVS_E_1_FILLER= new DspFieldData("CCVS_E_1_FILLER", DspDataTypes.CB_CHRPTR, 45, 0, "X(45)");
        CCVS_E_1.addchild(CCVS_E_1_FILLER);
        CCVS_E_2= new DspFieldData("CCVS_E_2", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_E_2_FILLER= new DspFieldData("CCVS_E_2_FILLER", DspDataTypes.CB_CHRPTR, 31, 0, "X(31)");
        CCVS_E_2.addchild(CCVS_E_2_FILLER);
        CCVS_E_2_FILLER= new DspFieldData("CCVS_E_2_FILLER", DspDataTypes.CB_CHRPTR, 21, 0, "X(21)");
        CCVS_E_2.addchild(CCVS_E_2_FILLER);
        CCVS_E_2_CCVS_E_2_2= new DspFieldData("CCVS_E_2_CCVS_E_2_2", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_E_2.addchild(CCVS_E_2_CCVS_E_2_2);
        CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL= new DspFieldData("CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL", DspDataTypes.CB_CHRPTR, 3, 0, "XXX");
        CCVS_E_2_CCVS_E_2_2.addchild(CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL);
        CCVS_E_2_CCVS_E_2_2_FILLER= new DspFieldData("CCVS_E_2_CCVS_E_2_2_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        CCVS_E_2_CCVS_E_2_2.addchild(CCVS_E_2_CCVS_E_2_2_FILLER);
        CCVS_E_2_CCVS_E_2_2_ENDER_DESC= new DspFieldData("CCVS_E_2_CCVS_E_2_2_ENDER_DESC", DspDataTypes.CB_CHRPTR, 44, 0, "X(44)");
        CCVS_E_2_CCVS_E_2_2.addchild(CCVS_E_2_CCVS_E_2_2_ENDER_DESC);
        CCVS_E_3= new DspFieldData("CCVS_E_3", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_E_3_FILLER= new DspFieldData("CCVS_E_3_FILLER", DspDataTypes.CB_CHRPTR, 22, 0, "X(22)");
        CCVS_E_3.addchild(CCVS_E_3_FILLER);
        CCVS_E_3_FILLER= new DspFieldData("CCVS_E_3_FILLER", DspDataTypes.CB_CHRPTR, 12, 0, "X(12)");
        CCVS_E_3.addchild(CCVS_E_3_FILLER);
        CCVS_E_3_FILLER= new DspFieldData("CCVS_E_3_FILLER", DspDataTypes.CB_CHRPTR, 58, 0, "X(58)");
        CCVS_E_3.addchild(CCVS_E_3_FILLER);
        CCVS_E_3_FILLER= new DspFieldData("CCVS_E_3_FILLER", DspDataTypes.CB_CHRPTR, 13, 0, "X(13)");
        CCVS_E_3.addchild(CCVS_E_3_FILLER);
        CCVS_E_3_FILLER= new DspFieldData("CCVS_E_3_FILLER", DspDataTypes.CB_CHRPTR, 15, 0, "X(15)");
        CCVS_E_3.addchild(CCVS_E_3_FILLER);
        CCVS_E_4= new DspFieldData("CCVS_E_4", DspDataTypes.CB_NULL, 0, 0, " ");
        CCVS_E_4_CCVS_E_4_1= new DspFieldData("CCVS_E_4_CCVS_E_4_1", DspDataTypes.CB_CHRPTR, 3, 0, "XXX");
        CCVS_E_4.addchild(CCVS_E_4_CCVS_E_4_1);
        CCVS_E_4_FILLER= new DspFieldData("CCVS_E_4_FILLER", DspDataTypes.CB_CHRPTR, 4, 0, "XXXX");
        CCVS_E_4.addchild(CCVS_E_4_FILLER);
        CCVS_E_4_CCVS_E_4_2= new DspFieldData("CCVS_E_4_CCVS_E_4_2", DspDataTypes.CB_CHRPTR, 3, 0, "XXX");
        CCVS_E_4.addchild(CCVS_E_4_CCVS_E_4_2);
        CCVS_E_4_FILLER= new DspFieldData("CCVS_E_4_FILLER", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        CCVS_E_4.addchild(CCVS_E_4_FILLER);
        XXINFO= new DspFieldData("XXINFO", DspDataTypes.CB_NULL, 0, 0, " ");
        XXINFO_FILLER= new DspFieldData("XXINFO_FILLER", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        XXINFO.addchild(XXINFO_FILLER);
        XXINFO_INFO_TEXT= new DspFieldData("XXINFO_INFO_TEXT", DspDataTypes.CB_NULL, 0, 0, " ");
        XXINFO.addchild(XXINFO_INFO_TEXT);
        XXINFO_INFO_TEXT_FILLER= new DspFieldData("XXINFO_INFO_TEXT_FILLER", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        XXINFO_INFO_TEXT.addchild(XXINFO_INFO_TEXT_FILLER);
        XXINFO_INFO_TEXT_XXCOMPUTED= new DspFieldData("XXINFO_INFO_TEXT_XXCOMPUTED", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        XXINFO_INFO_TEXT.addchild(XXINFO_INFO_TEXT_XXCOMPUTED);
        XXINFO_INFO_TEXT_FILLER= new DspFieldData("XXINFO_INFO_TEXT_FILLER", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        XXINFO_INFO_TEXT.addchild(XXINFO_INFO_TEXT_FILLER);
        XXINFO_INFO_TEXT_XXCORRECT= new DspFieldData("XXINFO_INFO_TEXT_XXCORRECT", DspDataTypes.CB_CHRPTR, 20, 0, "X(20)");
        XXINFO_INFO_TEXT.addchild(XXINFO_INFO_TEXT_XXCORRECT);
        HYPHEN_LINE= new DspFieldData("HYPHEN_LINE", DspDataTypes.CB_NULL, 0, 0, " ");
        HYPHEN_LINE_FILLER= new DspFieldData("HYPHEN_LINE_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        HYPHEN_LINE.addchild(HYPHEN_LINE_FILLER);
        HYPHEN_LINE_FILLER= new DspFieldData("HYPHEN_LINE_FILLER", DspDataTypes.CB_CHRPTR, 65, 0, "X(65)");
        HYPHEN_LINE.addchild(HYPHEN_LINE_FILLER);
        HYPHEN_LINE_FILLER= new DspFieldData("HYPHEN_LINE_FILLER", DspDataTypes.CB_CHRPTR, 54, 0, "X(54)");
        HYPHEN_LINE.addchild(HYPHEN_LINE_FILLER);
        CCVS_PGM_ID= new DspFieldData("CCVS_PGM_ID", DspDataTypes.CB_CHRPTR, 6, 0, "X(6)");
    }

    void perform() {
        CCVS1();
        CCVS_EXIT();
    }
    void CCVS1() {
        OPEN_FILES();
        CLOSE_FILES();
        TERMINATE_CCVS();
        TERMINATE_CALL();
        INSPT();
        PASS();
        FAIL();
        DE_LETE();
        PRINT_DETAIL();
        HEAD_ROUTINE();
        COLUMN_NAMES_ROUTINE();
        END_ROUTINE();
        END_RTN_EXIT();
        END_ROUTINE_1();
        END_ROUTINE_12();
        END_ROUTINE_13();
        WRITE_LINE();
        WRT_LN();
        BLANK_LINE_PRINT();
        FAIL_ROUTINE();
        FAIL_ROUTINE_WRITE();
        FAIL_ROUTINE_EX();
        BAIL_OUT();
        BAIL_OUT_WRITE();
        BAIL_OUT_EX();
        CCVS1_EXIT();
        START_PROGRAM_TEST();
        START_PROGRAM_TEST_1();
        START_PROGRAM_DELETE();
        START_PROGRAM_WRITE();
        FALL_THROUGH_TEST();
        FALL_THROUGH_DELETE();
        FALL_THROUGH_WRITE();
        PROC_SERIES_TEST();
        PROC_SERIES_DELETE();
        PROC_SERIES_WRITE();
        ALTERABLE_PARAGRAPH();
        FILLER_PARAGRAPH();
        GO_TO_TEST();
        GO_TO_DELETE();
        GO_TO_WRITE();
        ALTER_TEST_INIT();
        ALTER_TEST();
        ALTER_DELETE();
        ALTER_WRITE();
        ALTER_WRITE_END();
        ALTERED_GO_TO_TEST();
        ALTERED_GO_TO_DELETE();
        ALTERED_GO_TO_WRITE();
        PERF_ITERATION_TEST();
        PERF_ITERATION_DELETE();
        PERF_ITERATION_WRITE();
        PERF_ITERATION_END();
        LOOP_ROUTINE();
        DO_NOTHING();
        DO_NOTHING_1();
        PERFORM_THRU_TEST();
        PERFORM_THRU_DELETE();
        PERFORM_THRU_WRITE();
        SIMPLE_PERFORM_TEST();
        SIMPLE_PERFORM_DELETE();
        SIMPLE_PERFORM_WRITE();
        DEBUG_LINE_TESTS_INIT();
        DEBUG_LINE_TEST_01();
        DEBUG_LINE_DELETE_01();
        DEBUG_LINE_WRITE_01();
        DEBUG_LINE_TEST_02();
        DEBUG_LINE_DELETE_02();
        DEBUG_LINE_WRITE_02();
        DEBUG_LINE_TEST_03();
        DEBUG_LINE_DELETE_03();
        DEBUG_LINE_WRITE_03();
        DEBUG_LINE_TEST_04();
        DEBUG_LINE_TEST_04_B();
        DEBUG_LINE_DELETE_04();
        DEBUG_LINE_WRITE_04();
        DEBUG_LINE_TEST_05();
        DEBUG_LINE_TEST_05_C();
        DEBUG_LINE_DELETE_05();
        DEBUG_LINE_WRITE_05();
    }
    public void OPEN_FILES() {
        PRINT_FILE_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Move statement
        CCVS_H_2_TEST_ID.valueStr = CCVS_PGM_ID.valueStr;
        // Move statement
        CCVS_E_1_ID_AGAIN.valueStr = CCVS_PGM_ID.valueStr;
        // Move statement
        TEST_RESULTS.valueStr = DspConstants.SPACES;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        HEAD_ROUTINE();// (XXX: 707) TO COLUMN-NAMES-ROUTINE
        // GO TO statement
        CCVS1_EXIT();
    }
    public void CLOSE_FILES() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        END_ROUTINE();// (XXX: 707) TO END-ROUTINE-13
        PRINT_FILE_FO.close();
    }
    public void TERMINATE_CCVS() {
        // Exit statement
        System.exit(1); // forced exit.
    }
    public void TERMINATE_CALL() {
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void INSPT() {
        // Move statement
        TEST_RESULTS_P_OR_F.valueStr = "INSPT";
        // Add statement
        INSPECT_COUNTER.doubleValue = INSPECT_COUNTER.doubleValue + 1;
    }
    public void PASS() {
        // Move statement
        TEST_RESULTS_P_OR_F.valueStr = "PASS ";
        // Add statement
        PASS_COUNTER.doubleValue = PASS_COUNTER.doubleValue + 1;
    }
    public void FAIL() {
        // Move statement
        TEST_RESULTS_P_OR_F.valueStr = "FAIL*";
        // Add statement
        XRROR_COUNTER.doubleValue = XRROR_COUNTER.doubleValue + 1;
    }
    public void DE_LETE() {
        // Move statement
        TEST_RESULTS_P_OR_F.valueStr = "*****";
        // Add statement
        DELETE_CNT.doubleValue = DELETE_CNT.doubleValue + 1;
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "****TEST DELETED****";
    }
    public void PRINT_DETAIL() {
        // If-Else statement
        if(REC_CT.doubleValue != DspConstants.ZEROS) {
            // Move statement
            TEST_RESULTS_PAR_NAME_PARDOT_X.valueStr = ".";
            // Move statement
            TEST_RESULTS_PAR_NAME_DOTVALUE.doubleValue = REC_CT.doubleValue;
        } 
        // Move statement
        PRINT_REC.valueStr = TEST_RESULTS.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
        // If-Else statement
        if(TEST_RESULTS_P_OR_F.valueStr == "FAIL*") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL_ROUTINE();// (XXX: 707) TO FAIL-ROUTINE-EX
        } 
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            BAIL_OUT();// (XXX: 707) TO BAIL-OUT-EX
        } 
        // Move statement
        TEST_RESULTS_P_OR_F.valueStr = DspConstants.SPACES;
        // Move statement
        TEST_COMPUTED_COMPUTED_X.valueStr = DspConstants.SPACES;
        // Move statement
        TEST_CORRECT_CORRECT_X.valueStr = DspConstants.SPACES;
        // If-Else statement
        if(REC_CT.doubleValue == DspConstants.ZEROS) {
            // Move statement
            TEST_RESULTS_PAR_NAME.valueStr = DspConstants.SPACES;
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = DspConstants.SPACES;
    }
    public void HEAD_ROUTINE() {
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_H_1.valueStr;
        // Perform statement
        for(int i = 0; i < 2; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_H_2.valueStr;
        // Perform statement
        for(int i = 0; i < 5; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_H_3.valueStr;
        // Perform statement
        for(int i = 0; i < 3; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
    }
    public void COLUMN_NAMES_ROUTINE() {
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_C_1.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_C_2.valueStr;
        // Perform statement
        for(int i = 0; i < 2; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
        // Move statement
        DUMMY_RECORD.valueStr = HYPHEN_LINE.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
    }
    public void END_ROUTINE() {
        // Move statement
        DUMMY_RECORD.valueStr = HYPHEN_LINE.valueStr;
        // Perform statement
        for(int i = 0; i < 5; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
    }
    public void END_RTN_EXIT() {
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_E_1.valueStr;
        // Perform statement
        for(int i = 0; i < 2; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
    }
    public void END_ROUTINE_1() {
        // Add statement
        XRROR_HOLD.doubleValue = XRROR_HOLD.doubleValue + XRROR_COUNTER.doubleValue;
        // Add statement
        XRROR_HOLD.doubleValue = XRROR_HOLD.doubleValue + INSPECT_COUNTER.doubleValue;
        // Add statement
        XRROR_HOLD.doubleValue = XRROR_HOLD.doubleValue + DELETE_CNT.doubleValue;
        // Add statement
        XRROR_HOLD.doubleValue = XRROR_HOLD.doubleValue + PASS_COUNTER.doubleValue;
        // Move statement
        CCVS_E_4_CCVS_E_4_1.valueStr = PASS_COUNTER.doubleValue;
        // Move statement
        CCVS_E_4_CCVS_E_4_2.valueStr = XRROR_HOLD.doubleValue;
        // Move statement
        CCVS_E_2_CCVS_E_2_2.valueStr = CCVS_E_4.valueStr;
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_E_2.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
    }
    public void END_ROUTINE_12() {
        // Move statement
        CCVS_E_2_CCVS_E_2_2_ENDER_DESC.valueStr = "TEST(S) FAILED";
        // If-Else statement
        if(XRROR_COUNTER.doubleValue == DspConstants.ZEROS) {
            // Move statement
            CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL.valueStr = "NO ";
        } 
        else {
            // Move statement
            CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL.valueStr = XRROR_COUNTER.doubleValue;
        } 
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_E_2.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
    }
    public void END_ROUTINE_13() {
        // If-Else statement
        if(DELETE_CNT.doubleValue == DspConstants.ZEROS) {
            // Move statement
            CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL.valueStr = "NO ";
        } 
        else {
            // Move statement
            CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL.valueStr = DELETE_CNT.doubleValue;
        } 
        // Move statement
        CCVS_E_2_CCVS_E_2_2_ENDER_DESC.valueStr = "TEST(S) DELETED     ";
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_E_2.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
        // If-Else statement
        if(INSPECT_COUNTER.doubleValue == DspConstants.ZEROS) {
            // Move statement
            CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL.valueStr = "NO ";
        } 
        else {
            // Move statement
            CCVS_E_2_CCVS_E_2_2_XRROR_TOTAL.valueStr = INSPECT_COUNTER.doubleValue;
        } 
        // Move statement
        CCVS_E_2_CCVS_E_2_2_ENDER_DESC.valueStr = "TEST(S) REQUIRE INSPECTION";
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_E_2.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
        // Move statement
        DUMMY_RECORD.valueStr = CCVS_E_3.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
    }
    public void WRITE_LINE() {
        try {
            // Add statement
            RECORD_COUNT.doubleValue = RECORD_COUNT.doubleValue + 1;
            // If-Else statement
            if(RECORD_COUNT.doubleValue > 50) {
                // Write statement
                BufferedWriter PRINT_FILEbw = PRINT_FILE_FO.getWriter();
                DUMMY_RECORD.write(PRINT_FILEbw);
                // Move statement
                DUMMY_HOLD.valueStr = DUMMY_RECORD.valueStr;
                // Move statement
                DUMMY_RECORD.valueStr = DspConstants.SPACES;
                // Write statement
                BufferedWriter PRINT_FILEbw = PRINT_FILE_FO.getWriter();
                DUMMY_RECORD.write(PRINT_FILEbw);
                // Move statement
                DUMMY_RECORD.valueStr = CCVS_C_1.valueStr;
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                WRT_LN();
                // Move statement
                DUMMY_RECORD.valueStr = CCVS_C_2.valueStr;
                // Perform statement
                for(int i = 0; i < 2; i++) {
                    // from para to para. : (XXX: 301-YTI)
                    WRT_LN();
                }
                // Move statement
                DUMMY_RECORD.valueStr = HYPHEN_LINE.valueStr;
                // Perform statement
                // from para to para. : (XXX: 301-YTI)
                WRT_LN();
                // Move statement
                DUMMY_RECORD.valueStr = DUMMY_HOLD.valueStr;
                // Move statement
                RECORD_COUNT.doubleValue = DspConstants.ZEROS;
            } 
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            WRT_LN();
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void WRT_LN() {
        try {
            // Write statement
            BufferedWriter PRINT_FILEbw = PRINT_FILE_FO.getWriter();
            DUMMY_RECORD.write(PRINT_FILEbw);
            // Move statement
            DUMMY_RECORD.valueStr = DspConstants.SPACES;
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void BLANK_LINE_PRINT() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRT_LN();
    }
    public void FAIL_ROUTINE() {
        // If-Else statement
        if(TEST_COMPUTED_COMPUTED_X.valueStr != DspConstants.SPACES) {
            // GO TO statement
            FAIL_ROUTINE_WRITE();
        } 
        // If-Else statement
        if(TEST_CORRECT_CORRECT_X.valueStr != DspConstants.SPACES) {
            // GO TO statement
            FAIL_ROUTINE_WRITE();
        } 
        // Move statement
        XXINFO_INFO_TEXT.valueStr = "NO FURTHER INFORMATION, SEE PROGRAM.";
        // Move statement
        DUMMY_RECORD.valueStr = XXINFO.valueStr;
        // Perform statement
        for(int i = 0; i < 2; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
        // GO TO statement
        FAIL_ROUTINE_EX();
    }
    public void FAIL_ROUTINE_WRITE() {
        // Move statement
        PRINT_REC.valueStr = TEST_COMPUTED.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        WRITE_LINE();
        // Move statement
        PRINT_REC.valueStr = TEST_CORRECT.valueStr;
        // Perform statement
        for(int i = 0; i < 2; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
    }
    public void FAIL_ROUTINE_EX() {
        // Exit statement
        return;
    }
    public void BAIL_OUT() {
        // If-Else statement
        if(TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr != DspConstants.SPACES) {
            // GO TO statement
            BAIL_OUT_WRITE();
        } 
        // If-Else statement
        if(TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr == DspConstants.SPACES) {
            // GO TO statement
            BAIL_OUT_EX();
        } 
    }
    public void BAIL_OUT_WRITE() {
        // Move statement
        XXINFO_INFO_TEXT_XXCORRECT.valueStr = TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr;
        // Move statement
        XXINFO_INFO_TEXT_XXCOMPUTED.valueStr = TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr;
        // Move statement
        DUMMY_RECORD.valueStr = XXINFO.valueStr;
        // Perform statement
        for(int i = 0; i < 2; i++) {
            // from para to para. : (XXX: 301-YTI)
            WRITE_LINE();
        }
    }
    public void BAIL_OUT_EX() {
        // Exit statement
        return;
    }
    public void CCVS1_EXIT() {
        // Exit statement
        return;
    }
    public void START_PROGRAM_TEST() {
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 1) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            START_PROGRAM_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        START_PROGRAM_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_SIZE_5.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10_SIZE_5.valueStr == "CCVS1") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "CCVS1";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
    }
    public void START_PROGRAM_TEST_1() {
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        START_PROGRAM_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13.valueStr == "START PROGRAM") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "START PROGRAM";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        START_PROGRAM_WRITE();
    }
    public void START_PROGRAM_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void START_PROGRAM_WRITE() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "START-PROGRAM-TEST";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void FALL_THROUGH_TEST() {
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 2) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            FALL_THROUGH_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FALL_THROUGH_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17.valueStr == "FALL-THROUGH-TEST") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "FALL-THROUGH-TEST";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FALL_THROUGH_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "FALL THROUGH") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "FALL THROUGH";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        FALL_THROUGH_WRITE();
    }
    public void FALL_THROUGH_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void FALL_THROUGH_WRITE() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "FALL-THROUGH-TEST";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void PROC_SERIES_TEST() {
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 2) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            PROC_SERIES_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PROC_SERIES_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16.valueStr == "PROC-SERIES-TEST") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "PROC-SERIES-TEST";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PROC_SERIES_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "FALL THROUGH") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "FALL THROUGH";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        PROC_SERIES_WRITE();
    }
    public void PROC_SERIES_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void PROC_SERIES_WRITE() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "PROC-SERIES-TEST";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void ALTERABLE_PARAGRAPH() {
        // GO TO statement
        GO_TO_TEST();
    }
    public void FILLER_PARAGRAPH() {
        // Display statement
        System.out.printf("%s\n", "ALTER FAILED AT ALTER-TEST-INIT");
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FAIL();
        // GO TO statement
        ALTERED_GO_TO_TEST();
    }
    public void GO_TO_TEST() {
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 3) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            GO_TO_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        GO_TO_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12_SIZE_10.valueStr == "GO-TO-TEST") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "GO-TO-TEST";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        GO_TO_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == DspConstants.SPACES) {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "SPACES";
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        GO_TO_WRITE();
    }
    public void GO_TO_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void GO_TO_WRITE() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "GO-TO-TEST";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void ALTER_TEST_INIT() {
        // Alter statement : (XXX : 903-NTI)
    }
    public void ALTER_TEST() {
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 4) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            ALTER_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        ALTER_WRITE();
        // Move statement
        SIZE_19.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19.valueStr == "ALTERABLE-PARAGRAPH") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "ALTERABLE-PARAGRAPH";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        ALTER_WRITE();
        // Move statement
        SIZE_19_SIZE_18.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18.valueStr == "ALTERED-GO-TO-TEST") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "ALTERED-GO-TO-TEST";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        ALTER_WRITE();
    }
    public void ALTER_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void ALTER_WRITE() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "ALTER-TEST";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void ALTER_WRITE_END() {
        // GO TO statement
        ALTERABLE_PARAGRAPH();
    }
    public void ALTERED_GO_TO_TEST() {
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 4) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            ALTERED_GO_TO_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        ALTERED_GO_TO_WRITE();
        // Move statement
        SIZE_19.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19.valueStr == "ALTERABLE-PARAGRAPH") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "ALTERABLE-PARAGRAPH";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        ALTERED_GO_TO_WRITE();
        // If-Else statement
        if(DBCONT_HOLD.valueStr == DspConstants.SPACES) {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "SPACES";
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        ALTERED_GO_TO_WRITE();
    }
    public void ALTERED_GO_TO_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void ALTERED_GO_TO_WRITE() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "ALTERED-GO-TO-TEST";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void PERF_ITERATION_TEST() {
        // Perform statement
        for(int i = 0; i < FIVE.doubleValue; i++) {
            // from para to para. : (XXX: 301-YTI)
            LOOP_ROUTINE();
        }
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 5) {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "05";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = RESULT_FLAG.doubleValue;
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "NO. OF TIMES USE PROC EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        else {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "PROC EXECUTED FIVE TIMES";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        // If-Else statement
        if(RESULT_FLAG.doubleValue == 0) {
            // GO TO statement
            PERF_ITERATION_WRITE();
        } 
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PERF_ITERATION_WRITE();
        } 
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PERF_ITERATION_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "LOOP-ROUTINE") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "LOOP-ROUTINE";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PERF_ITERATION_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "PERFORM LOOP") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "PERFORM LOOP";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        PERF_ITERATION_WRITE();
    }
    public void PERF_ITERATION_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void PERF_ITERATION_WRITE() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "PERF-ITERATION-TEST";
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void PERF_ITERATION_END() {
        // GO TO statement
        PERFORM_THRU_TEST();
    }
    public void LOOP_ROUTINE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DO_NOTHING();
    }
    public void DO_NOTHING() {
        // Add statement
        double tmpa9;
        tmpa9 = A.doubleValue + B.doubleValue + C.doubleValue;
        D.doubleValue = tmpa9;
    }
    public void DO_NOTHING_1() {
        // Subtract statement
        B.doubleValue = B.doubleValue - A.doubleValue;
    }
    public void PERFORM_THRU_TEST() {
        // Perform statement
        for(int i = 0; i < FIVE.doubleValue; i++) {
            // from para to para. : (XXX: 301-YTI)
            DO_NOTHING();// (XXX: 707) TO DO-NOTHING-1
        }
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 5) {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "05";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = RESULT_FLAG.doubleValue;
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "NO. OF TIMES USE PROC EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        else {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "PROC EXECUTED FIVE TIMES";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        // If-Else statement
        if(RESULT_FLAG.doubleValue == 0) {
            // GO TO statement
            PERFORM_THRU_WRITE();
        } 
        else {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PERFORM_THRU_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PERFORM_THRU_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "DO-NOTHING-1") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "DO-NOTHING-1";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PERFORM_THRU_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "FALL THROUGH") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "FALL THROUGH";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        PERFORM_THRU_WRITE();
    }
    public void PERFORM_THRU_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void PERFORM_THRU_WRITE() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "PERFORM-THRU-TEST";
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void SIMPLE_PERFORM_TEST() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        LOOP_ROUTINE();
        // If-Else statement
        if(RESULT_FLAG.doubleValue != 1) {
            // Move statement
            TEST_RESULTS_RE_MARK.valueStr = "USE PROCEDURE NOT EXECUTED";
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
            // GO TO statement
            SIMPLE_PERFORM_WRITE();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-LINE; SEE NEXT LINE";
        // Move statement
        TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "<===  DEBUG-LINE";
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBLINE_HOLD.valueStr;
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        INSPT();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        SIMPLE_PERFORM_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBNAME_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "LOOP-ROUTINE") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "LOOP-ROUTINE";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBNAME_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        SIMPLE_PERFORM_WRITE();
        // Move statement
        SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr = DBCONT_HOLD.valueStr;
        // If-Else statement
        if(SIZE_19_SIZE_18_SIZE_17_SIZE_16_SIZE_15_SIZE_14_SIZE_13_SIZE_12.valueStr == "PERFORM LOOP") {
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            PASS();
        } 
        else {
            // Move statement
            TEST_CORRECT_CORRECT_X_CORRECT_A.valueStr = "PERFORM LOOP";
            // Move statement
            TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = DBCONT_HOLD.valueStr;
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            FAIL();
        } 
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "DEBUG-CONTENTS";
        // GO TO statement
        SIMPLE_PERFORM_WRITE();
    }
    public void SIMPLE_PERFORM_DELETE() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void SIMPLE_PERFORM_WRITE() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "SIMPLE-PERFORM-TEST";
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG ON PROC-NAME";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
        // Move statement
        RESULT_FLAG.doubleValue = 0;
    }
    public void DEBUG_LINE_TESTS_INIT() {
        // Move statement
        TEST_RESULTS_FEATURE.valueStr = "DEBUG LINE TESTS";
    }
    public void DEBUG_LINE_TEST_01() {
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "COMPLETE ENTITY";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FAIL();
        // GO TO statement
        DEBUG_LINE_WRITE_01();
    }
    public void DEBUG_LINE_DELETE_01() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void DEBUG_LINE_WRITE_01() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "DEBUG-LINE-TEST-01";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
    }
    public void DEBUG_LINE_TEST_02() {
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "CONSECUTIVE DEBUG LINES";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FAIL();
        // GO TO statement
        DEBUG_LINE_WRITE_02();
    }
    public void DEBUG_LINE_DELETE_02() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void DEBUG_LINE_WRITE_02() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "DEBUG-LINE-TEST-02";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
    }
    public void DEBUG_LINE_TEST_03() {
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "BROKEN STATEMENTS";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FAIL();
        // GO TO statement
        DEBUG_LINE_WRITE_03();
    }
    public void DEBUG_LINE_DELETE_03() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void DEBUG_LINE_WRITE_03() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "DEBUG-LINE-TEST-03";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
    }
    public void DEBUG_LINE_TEST_04() {
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "NESTED COMMENTS";
    }
    public void DEBUG_LINE_TEST_04_B() {
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = "    FAILURE 04B";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FAIL();
        // GO TO statement
        DEBUG_LINE_WRITE_04();
    }
    public void DEBUG_LINE_DELETE_04() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void DEBUG_LINE_WRITE_04() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "DEBUG-LINE-TEST-04";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
    }
    public void DEBUG_LINE_TEST_05() {
        // Move statement
        TEST_RESULTS_RE_MARK.valueStr = "NESTED INSIDE COMMENTS";
    }
    public void DEBUG_LINE_TEST_05_C() {
        // Move statement
        TEST_COMPUTED_COMPUTED_X_COMPUTED_A.valueStr = "    FAILURE 05C";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        FAIL();
        // GO TO statement
        DEBUG_LINE_WRITE_05();
    }
    public void DEBUG_LINE_DELETE_05() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        DE_LETE();
    }
    public void DEBUG_LINE_WRITE_05() {
        // Move statement
        TEST_RESULTS_PAR_NAME.valueStr = "DEBUG-LINE-TEST-05";
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        PRINT_DETAIL();
    }
    void CCVS_EXIT() {
        CCVS_999999();
    }
    public void CCVS_999999() {
        // GO TO statement
        CLOSE_FILES();
    }
}
