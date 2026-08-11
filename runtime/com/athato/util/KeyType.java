package com.athato.util;

import com.athato.fileio.*;

public class KeyType {
	int direction;
	AthFieldData keyField;
	
	public KeyType(int pdirection, AthFieldData pfld){
		direction = pdirection;
		keyField = pfld;
	}
}
