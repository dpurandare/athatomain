package com.athato.util;

import com.athato.fileio.AthDataTypes;

public class AthSimpleValue extends AthValue {
	public String valstring;
	public int length;
	public int atype;
	public int aSpecialVal;
	public boolean aBooleanVal;
	public boolean aAllFlag;
	public int intValue;
	public double doubleValue;
	
	public AthSimpleValue(String pval, int plen, int ptype){
		valstring = pval;
		length = plen;
		atype = ptype;
		// TBD - rest of the things
		if( (ptype == AthDataTypes.CB_INT) || (ptype == AthDataTypes.CB_FLOAT)){
			intValue = Integer.parseInt(pval);
			doubleValue = Double.parseDouble(pval);			
		}
	}
	
	public AthSimpleValue(int pval, int plen, int ptype){
		valstring = String.valueOf(pval);
		intValue = pval;
		doubleValue = pval;
		length = plen;
		atype = ptype;
		// TBD - rest of the things
	}
	
	public AthSimpleValue(boolean pval){
		aBooleanVal = pval;
	}
	
	public AthSimpleValue(int pSpVal, boolean pAllflag, int len) {
		aSpecialVal = pSpVal;
		aAllFlag = pAllflag;
		// TBD . initialize the string with special value
		switch(pSpVal){
		case AthConstants.CB_SL_SPACES     :
			String str = " ";
			valstring = new String(str.toCharArray(), 0, len);
			break;
		case AthConstants.CB_SL_ZERO       :
			str = "0";
			valstring = new String(str.toCharArray(), 0, len);
			break;
		case AthConstants.CB_SL_QUOTES     :
			str = "\"";
			valstring = new String(str.toCharArray(), 0, len);
			break;
		case AthConstants.CB_SL_HIGHVALUES :
			str = "1";
			valstring = new String(str.toCharArray(), 0, len);
			break;
		case AthConstants.CB_SL_LOWVALUES  :
			str = "0";
			valstring = new String(str.toCharArray(), 0, len);
			break;
		case AthConstants.CB_SL_NULL       :
			valstring = "NULL";
			break;
		case AthConstants.CB_SL_TRUE       : 
			valstring = "true";
			break;
		case AthConstants.CB_SL_FALSE      :
			valstring = "false";
			break;
		case AthConstants.CB_SL_RECORDS    :
			break;
		case AthConstants.CB_SL_CHARACTERS :
			break;
		}
	}

	public Integer getIntVal(){
		Integer ret;
		ret = new Integer(valstring);
		return ret;
	}
	public Float getFloatVal(){
		Float ret;
		// some more checks needed. 
		ret = new Float(valstring);
		return ret;
	}
	public String getStringVal(){
		return valstring;
	}
	public Boolean getBooleanVal(){
		Boolean ret; 
		ret = new Boolean(valstring);
		return ret;
	}
}
