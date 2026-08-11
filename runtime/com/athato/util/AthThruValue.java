package com.athato.util;

public class AthThruValue extends AthValue {
	AthSimpleValue firstval;
	AthSimpleValue thruval;
	
	public AthThruValue(String pfirst, int plen1, String psecond, int plen2, int ptype){
		firstval = new AthSimpleValue(pfirst, plen1, ptype);
		thruval = new AthSimpleValue(psecond, plen2, ptype);
	}
	
	public AthThruValue(AthSimpleValue pfirst, AthSimpleValue psecond){
		firstval = pfirst;
		thruval = thruval;
	}
			
	AthThruValue(){
		// The empty constructor
		firstval = null;
		thruval = null;
	}
	public void setFirstVal(String pfirst, int plen1, int ptype){
		firstval = new AthSimpleValue(pfirst, plen1, ptype);
	}
	public void setFirstVal(int pSpVal, boolean pAllflag, int len){
		firstval = new AthSimpleValue(pSpVal, pAllflag, len);
	}
	public void setThruVal(String psecond, int plen, int ptype){
		thruval = new AthSimpleValue(psecond, plen, ptype);		
	}
	public void setThruVal(int pSpVal, boolean pAllflag, int len){
		thruval = new AthSimpleValue(pSpVal, pAllflag, len);
	}	
	public AthSimpleValue getFirstValue(){
		return firstval;
	}
	public AthSimpleValue getThruValue(){
		return thruval;
	}
}
