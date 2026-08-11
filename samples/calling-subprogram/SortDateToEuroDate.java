import fileio.*;

class SortDateToEuroDate extends Object{
    DspFieldData DDMMYYYYTemp;
    DspFieldData DDMMYYYYTemp_DDMMDay;
    DspFieldData DDMMYYYYTemp_DDMMMonth;
    DspFieldData DDMMYYYYTemp_DDMMYear;
    DspFieldData YYYYDDMMDate;
    DspFieldData YYYYDDMMDate_YYYYYear;
    DspFieldData YYYYDDMMDate_YYYYMonth;
    DspFieldData YYYYDDMMDate_YYYYDay;
    DspFieldData DDMMYYYYDate;

    SortDateToEuroDate(){
        DDMMYYYYTemp= new DspFieldData("DDMMYYYYTemp", DspDataTypes.CB_NULL, 0, 0, " ");
        DDMMYYYYTemp_DDMMDay= new DspFieldData("DDMMYYYYTemp_DDMMDay", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        DDMMYYYYTemp.addchild(DDMMYYYYTemp_DDMMDay);
        DDMMYYYYTemp_DDMMMonth= new DspFieldData("DDMMYYYYTemp_DDMMMonth", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        DDMMYYYYTemp.addchild(DDMMYYYYTemp_DDMMMonth);
        DDMMYYYYTemp_DDMMYear= new DspFieldData("DDMMYYYYTemp_DDMMYear", DspDataTypes.CB_CHRPTR, 4, 0, "XXXX");
        DDMMYYYYTemp.addchild(DDMMYYYYTemp_DDMMYear);
        YYYYDDMMDate= new DspFieldData("YYYYDDMMDate", DspDataTypes.CB_NULL, 0, 0, " ");
        YYYYDDMMDate_YYYYYear= new DspFieldData("YYYYDDMMDate_YYYYYear", DspDataTypes.CB_CHRPTR, 4, 0, "XXXX");
        YYYYDDMMDate.addchild(YYYYDDMMDate_YYYYYear);
        YYYYDDMMDate_YYYYMonth= new DspFieldData("YYYYDDMMDate_YYYYMonth", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        YYYYDDMMDate.addchild(YYYYDDMMDate_YYYYMonth);
        YYYYDDMMDate_YYYYDay= new DspFieldData("YYYYDDMMDate_YYYYDay", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        YYYYDDMMDate.addchild(YYYYDDMMDate_YYYYDay);
        DDMMYYYYDate= new DspFieldData("DDMMYYYYDate", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Move statement
        DDMMYYYYTemp_DDMMDay.valueStr = YYYYDDMMDate_YYYYDay.valueStr;
        // Move statement
        DDMMYYYYTemp_DDMMMonth.valueStr = YYYYDDMMDate_YYYYMonth.valueStr;
        // Move statement
        DDMMYYYYTemp_DDMMYear.valueStr = YYYYDDMMDate_YYYYYear.valueStr;
        // Move statement
        DDMMYYYYDate.valueStr = DDMMYYYYTemp.valueStr;
        // Exit statement
        System.exit(1); // forced exit.
    }
}
