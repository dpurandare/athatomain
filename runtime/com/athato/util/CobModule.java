package com.athato.util;

import java.util.*;
import com.athato.fileio.*;

public abstract class CobModule {
	Vector <CallParam> params;
	
	public CobModule(){
		params = new Vector<CallParam>();
	}
	
	final public void addParam(CallParam pparam) {
		params.add(pparam);
	}
	
	abstract public AthFieldData run();
		// assign the params to the variables using the reflection. 
		// call the perform method. 
		// assign the value back to the return variable. 
}
