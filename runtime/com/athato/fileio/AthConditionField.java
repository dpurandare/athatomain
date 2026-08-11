/*
 * This is used to handle the 88 level field
 * This allows storage of value in variety of manner
 * 
 */

package com.athato.fileio;

import java.util.ArrayList;

import com.athato.util.*;

public class AthConditionField {
	String fldName;
	int dataType;
	int length;
	
	ArrayList <AthValue> valuelist;
	
	public AthConditionField(String pname, int pdatatype, int plength) {
		fldName = pname;
		dataType = pdatatype;
		length = plength;
		valuelist = new ArrayList <AthValue>();
	}
	public String getVal(){
		// return the first value
		// TBD
		String ret = valuelist.get(0).toString(); // this is wrong and correct it. 
		
		return ret;
	}
	public void addValue(int pval){
		AthSimpleValue simpval = new AthSimpleValue(pval, (String.valueOf(pval)).length(), AthDataTypes.CB_INT);
		valuelist.add(simpval);
	}
	
	public void addValue(boolean pval){
		AthSimpleValue simpval = new AthSimpleValue(pval);
		valuelist.add(simpval);
	}
	
	public void addValue(String pval, int pdatatype){
		int datatype = (pdatatype == AthDataTypes.CB_NULL) ? AthDataTypes.CB_CHRPTR : pdatatype;
		AthSimpleValue simpval = new AthSimpleValue(pval, (String.valueOf(pval)).length(), datatype);
		valuelist.add(simpval);
	}

	public void addValue(AthValue pval){
		valuelist.add(pval);
	}
	
	public boolean match(String pstr){
		boolean ret = false;
		// TBD
		return ret;
	}
	public boolean match(int pval){
		boolean ret = false;
		// TBD
		return ret;		
	}
	public boolean match(double pval){
		boolean ret = false;
		// TBD
		return ret;		
	}
	public boolean match(boolean pval){
		boolean ret = false;
		// TBD
		return ret;				
	}

	// for single value the match is equivalence, 
	//for pair it is to check if the value is in between the range	
	public boolean match(AthFieldData pfld){
		boolean ret = false;
		boolean reverse = false;
		// TBD...
		for(AthValue val : valuelist) {
			if(val instanceof AthSimpleValue){
				// do comparison
				if(pfld.valueStr.equals(((AthSimpleValue) val).valstring)) {
					ret = true;
					break;
				}
			}
			if(val instanceof AthThruValue){
				// Check if the balue lies in between
				// TBD.. type based comparison. 
				// for time being,TBD replace later.
				// val1 thru val2 will translate to 
				// fld.val >= val1 && fld.val <= val2
				// TBD need to check in case in val1 > val2 in that case the order becomes reverse. 
				// evaluate first value 
				AthSimpleValue firstval = ((AthThruValue)val).getFirstValue();
				AthSimpleValue thruval = ((AthThruValue)val).getThruValue();
				if(firstval == null && thruval == null) {
					continue; // no match and may be wrong values
				} else {
					//check the direction. 
					if(getReverse(firstval, thruval)) 
						reverse = true;
				}
				if(firstval == null) 
					continue; // this is also an error, does not matter what is thru value
				
				switch(firstval.atype) {
				case AthDataTypes.CB_INT:
					if(reverse) {
						if((pfld.intValue <= firstval.getIntVal()) && (pfld.intValue >= thruval.getIntVal()))
							ret = true;
					} else {
						if((pfld.intValue >= firstval.getIntVal()) && (pfld.intValue <= thruval.getIntVal()))
							ret = true;					
					}
					break;
				case AthDataTypes.CB_FLOAT:
					if(reverse) {
						if((pfld.doubleValue <= firstval.getFloatVal()) && (pfld.doubleValue >= thruval.getFloatVal()))
							ret = true;
					} else {
						if((pfld.doubleValue >= firstval.getFloatVal()) && (pfld.intValue <= thruval.getFloatVal()))
							ret = true;					
					}				
					break;
				case AthDataTypes.CB_CHRPTR:
					// Not sure of this case.
					if(reverse){
						if( (pfld.valueStr.compareTo(firstval.getStringVal()) <= 0) && 
							(pfld.valueStr.compareTo(thruval.getStringVal()) >= 0) )
							ret = true;
					} else {
						if( (pfld.valueStr.compareTo(firstval.getStringVal()) >= 0) && 
								(pfld.valueStr.compareTo(thruval.getStringVal()) <= 0) )
								ret = true;						
					}					
					break;
				default:
					break;
				}
				// match found so need to break the loop
				if( ret == true) break;
			}
		}		
		return ret;
	}
	// TBD
	private boolean getReverse(AthSimpleValue pfirst, AthSimpleValue pthru) {
		boolean ret = false;
		switch(pfirst.atype) {
		case AthDataTypes.CB_INT:
			if(pfirst.getIntVal() > pthru.getIntVal()) ret = true;
			break;
		case AthDataTypes.CB_FLOAT:
			if(pfirst.getFloatVal() > pthru.getFloatVal()) ret = true;			
			break;
		case AthDataTypes.CB_CHRPTR:			
			break;
		default:
			break;
			/*
		case AthDataTypes.CB_ADDRESS:
		case AthDataTypes.CB_BOOLEAN:
			*/		
		}		
		return ret;
	}
	
}


/*

VALUE CLAUSE
- Literals: Numeric, Alphanumeric, Alphabetic
- SPECIAL: SPACE, SPACES, ZERO, ZEROS, ZEROES
- ALL with SPECIAL or Literal
- VALUES 3.5 THRU 4. This means in such cases it could be checked if the value lies between the boundaries.
- FILLERS also can have values
- HIGH-VALUES, LOW-VALUES

"string value"
ALL
ALL SPACES 
ALL ZEROS
ALL "-"
integer value

VALUE "ANTRIM", "ARMAGH", "DERRY", "DOWN", "FERMANAGH", "TYRONE".

88 EEC-COUNTRY  VALUE   "AUSTRIA", "BELGIUM", "DENMARK", "ENGLAND", "FINLAND", 
    "FRANCE", "GERMANY", "GREECE", "IRELAND", "ITALY", 
    "LUXEMBOURG", "PORTUGAL", "SCOTLAND", "SPAIN",
    "SWEDEN", "WALES".

88 OVER-WEIGHT             VALUE 50001 THRU 99999.


88 Vowel           VALUE "a", "e", "i", "o", "u".
88 Consonant       VALUE "b", "c", "d", "f", "g", "h"
                         "j" THRU "n", "p" THRU "t", "v" THRU "z".
88 Digit           VALUE "0" THRU "9".
88 ValidCharacter  VALUE "a" THRU "z", "0" THRU "9".

88 CSISGraduate    VALUE 1 THRU 5.

88   MAJOR-VESSEL VALUE   3500 THRU 999999.  ;;; Is THRU used only in context with 88 field

*/