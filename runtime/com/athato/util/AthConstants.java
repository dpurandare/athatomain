package com.athato.util;

public class AthConstants {
// Constants related to Field Type
	public static final int FLD_PRIMITIVE 		= 2;
	public static final int FLD_PRIMITIVE_OCCUR	= 4;
	public static final int FLD_GROUP_SIMPLE	= 8;
	public static final int FLD_GROUP_OCCUR		= 16;
	public static final int FLD_REDEFINE		= 32;
	public static final int FLD_RENAME			= 64;
	
// Constants related to Special value type 
	public static final int CB_SL_SPACES     = 1;          
	public static final int CB_SL_ZERO       = 2;   
	public static final int CB_SL_QUOTES     = 3;    
	public static final int CB_SL_HIGHVALUES = 4;
	public static final int CB_SL_LOWVALUES  = 5;
	public static final int CB_SL_NULL       = 6;
	public static final int CB_SL_TRUE       = 7;
	public static final int CB_SL_FALSE      = 8;
	public static final int CB_SL_RECORDS    = 9;
	public static final int CB_SL_CHARACTERS = 10;

// COBOL 88-level boolean truth values, referenced by generated EVALUATE code
// (proc/CobStmtEvaluate.cpp emits "<expr> == AthConstants.TRUE/FALSE").
// Added to make generator output compile; not part of the original library
// snapshot - confirm the intended representation once a boolean-field sample
// is run end to end (see tasklist.md section 1.3).
	public static final int TRUE  = 1;
	public static final int FALSE = 0;
}

