import fileio.*;

class EuroDateToSortDate extends Object{
    DspFieldData YYYYDDMMTemp;
    DspFieldData YYYYDDMMTemp_YYYYYear;
    DspFieldData YYYYDDMMTemp_YYYYMonth;
    DspFieldData YYYYDDMMTemp_YYYYDay;
    DspFieldData DDMMYYYYDate;
    DspFieldData DDMMYYYYDate_DDMMDay;
    DspFieldData DDMMYYYYDate_DDMMMonth;
    DspFieldData DDMMYYYYDate_DDMMYear;
    DspFieldData YYYYDDMMDate;

    EuroDateToSortDate(){
        YYYYDDMMTemp= new DspFieldData("YYYYDDMMTemp", DspDataTypes.CB_NULL, 0, 0, " ");
        YYYYDDMMTemp_YYYYYear= new DspFieldData("YYYYDDMMTemp_YYYYYear", DspDataTypes.CB_CHRPTR, 4, 0, "XXXX");
        YYYYDDMMTemp.addchild(YYYYDDMMTemp_YYYYYear);
        YYYYDDMMTemp_YYYYMonth= new DspFieldData("YYYYDDMMTemp_YYYYMonth", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        YYYYDDMMTemp.addchild(YYYYDDMMTemp_YYYYMonth);
        YYYYDDMMTemp_YYYYDay= new DspFieldData("YYYYDDMMTemp_YYYYDay", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        YYYYDDMMTemp.addchild(YYYYDDMMTemp_YYYYDay);
        DDMMYYYYDate= new DspFieldData("DDMMYYYYDate", DspDataTypes.CB_NULL, 0, 0, " ");
        DDMMYYYYDate_DDMMDay= new DspFieldData("DDMMYYYYDate_DDMMDay", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        DDMMYYYYDate.addchild(DDMMYYYYDate_DDMMDay);
        DDMMYYYYDate_DDMMMonth= new DspFieldData("DDMMYYYYDate_DDMMMonth", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        DDMMYYYYDate.addchild(DDMMYYYYDate_DDMMMonth);
        DDMMYYYYDate_DDMMYear= new DspFieldData("DDMMYYYYDate_DDMMYear", DspDataTypes.CB_CHRPTR, 4, 0, "XXXX");
        DDMMYYYYDate.addchild(DDMMYYYYDate_DDMMYear);
        YYYYDDMMDate= new DspFieldData("YYYYDDMMDate", DspDataTypes.CB_CHRPTR, 8, 0, "X(8)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Move statement
        YYYYDDMMTemp_YYYYDay.valueStr = DDMMYYYYDate_DDMMDay.valueStr;
        // Move statement
        YYYYDDMMTemp_YYYYMonth.valueStr = DDMMYYYYDate_DDMMMonth.valueStr;
        // Move statement
        YYYYDDMMTemp_YYYYYear.valueStr = DDMMYYYYDate_DDMMYear.valueStr;
        // Move statement
        YYYYDDMMDate.valueStr = YYYYDDMMTemp.valueStr;
        // Exit statement
        System.exit(1); // forced exit.
    }
}
