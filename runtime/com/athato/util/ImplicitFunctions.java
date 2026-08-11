package com.athato.util;

import java.util.*;
import java.text.*;
import com.athato.fileio.*;

public class ImplicitFunctions {
	
	public static final int CB_ID_CENTURY_DATE 	= 1;
	public static final int CB_ID_CENTURY_DAY 	= 2;
	public static final int CB_ID_DATE 			= 3;
	public static final int CB_ID_DATE_YYYYMMDD 	= 4;
	public static final int CB_ID_DATE_TIME 		= 5;
	public static final int CB_ID_DATE_COMPILED 	= 6;
	public static final int CB_ID_DAY 			= 7;
	public static final int CB_ID_DAY_YYYYDDD 	= 8;
	public static final int CB_ID_DAY_TIME 		= 9;
	public static final int CB_ID_DAY_WEEK 		= 10;
	public static final int CB_ID_TIME 			= 11;
	public static final int CB_ID_ESCAPE 			= 12;
	public static final int CB_ID_EXCEPTION 		= 13;   

	
	public static Double numval(AthFieldData fld){
		Double ret;
		ret = Double.parseDouble(fld.valueStr);
		return ret;
	}
	public static Double numval(String str){
		return Double.parseDouble(str);
	}
	
	public static void get(int pfnname, AthFieldData pfield){

		String ret;
	    Calendar cal = new GregorianCalendar();
	    Date creationDate = cal.getTime();

//	    SimpleDateFormat date_format = new SimpleDateFormat("MMM dd,yyyy HH:mm");
	    SimpleDateFormat date_format = null;
	    
		switch(pfnname){
		case CB_ID_CENTURY_DATE:			
		    date_format = new SimpleDateFormat("yyyy");
		    break;
		case CB_ID_CENTURY_DAY:
		    date_format = new SimpleDateFormat("DDD");
		    break;
		case CB_ID_DATE:
			//ret = String.valueOf(lcalendar.get(Calendar.DATE));
		    date_format = new SimpleDateFormat("dd");
		    break;
		case CB_ID_DATE_YYYYMMDD:
		    date_format = new SimpleDateFormat("yyyyMMdd");
		    break;
		case CB_ID_DATE_TIME:
		    date_format = new SimpleDateFormat("yyyyMMdd:HH:mm:ss");
		    break;
		case CB_ID_DATE_COMPILED:
		    date_format = new SimpleDateFormat("yyyy/MM/dd");
		    break;
		case CB_ID_DAY:
		    date_format = new SimpleDateFormat("EEE");
		    break;
		case CB_ID_DAY_YYYYDDD:
		    date_format = new SimpleDateFormat("yyyyDDD");
		    break;
		case CB_ID_DAY_TIME:
		    date_format = new SimpleDateFormat("EEE:HH:mm");
		    break;
		case CB_ID_DAY_WEEK:
		    date_format = new SimpleDateFormat("F");
		    break;
		case CB_ID_TIME:
		    date_format = new SimpleDateFormat("HHmmSSSS");
		    break;
		}
	    ret = date_format.format(creationDate);
	    if(ret != null){
	    	pfield.setVal(ret);
	    }
	}
}
/*
Symbol	Meaning	Type	Example
G	Era	Text		���GG��� -> ���AD���
y	Year	Number	���yy��� -> ���03���
					���yyyy��� -> ���2003���
M	Month	Text or Number	���M��� -> ���7���
					���M��� -> ���12���
					���MM��� -> ���07���
					���MMM��� -> ���Jul���
					���MMMM��� -> ���December���
d	Day in month	Number	���d��� -> ���3���
							���dd��� -> ���03���
h	Hour (1-12, AM/PM)	Number	���h��� -> ���3���
								���hh��� -> ���03���
H	Hour (0-23)	Number	���H��� -> ���15���
						���HH��� -> ���15���
k	Hour (1-24)	Number			���k��� -> ���3���
								���kk��� -> ���03���
K	Hour (0-11 AM/PM)	Number	���K��� -> ���15���
								���KK��� -> ���15���
m	Minute	Number		���m��� -> ���7���
						���m��� -> ���15���
						���mm��� -> ���15���
s	Second	Number		���s��� -> ���15���
						���ss��� -> ���15���
S	Millisecond (0-999)	Number	���SSS��� -> ���007���
E	Day in week	Text	���EEE��� -> ���Tue���
						���EEEE��� -> ���Tuesday���
D	Day in year (1-365 or 1-364)	Number	���D��� -> ���65���
									���DDD��� -> ���065���
F	Day of week in month (1-5)	Number	���F��� -> ���1���
w	Week in year (1-53)	Number	���w��� -> ���7���
W	Week in month (1-5)	Number	���W��� -> ���3���
a	AM/PM	Text	���a��� -> ���AM���
					���aa��� -> ���AM���
z	Time zone	Text	���z��� -> ���EST���
						���zzz��� -> ���EST���
						���zzzz��� -> ���Eastern Standard Time���
���	Excape for text	Delimiter	������hour��� h��� -> ���hour 9���
���	Single quote	Literal	���ss���SSS��� -> ���45���876���
*/