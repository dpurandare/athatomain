package com.athato.fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.*;

public class AthDataItem {
	Vector <AthDataRecord> records;
	int inited = 0;
	int length = 0;
	
	public AthDataItem(){
		records = new Vector <AthDataRecord>();
	}
	public void init(){
		inited = 1;
	}
	public void addRecord(AthDataRecord precord){
		records.add(precord);
		length += precord.length;
	}
	public int read(BufferedReader pbr) { 
		int ret = 0;
		if(inited == 0) init();
		
		Iterator<AthDataRecord> itr = records.iterator();
		
		String line = null;
		try {			
			if((line = pbr.readLine()) != null) {		
				if(line.length() < length) {
					//ret = 1;
				} else {
					while(itr.hasNext()){
						AthDataRecord datarecord = itr.next();
						ret += datarecord.readRecord2(pbr);
					}
				}
			} else {
				ret = 1;
			}
			
        } catch(IOException ex) {
        	ret = 1;
        }
		return ret;
	}
	public int write(BufferedWriter pbw){
		int ret = 0;
		if(inited == 0) init();
		Iterator<AthDataRecord> itr = records.iterator();
		try {
			while(itr.hasNext()){
				AthDataRecord datarecord = itr.next();
				ret += datarecord.writeRecord2(pbw);
			}
		} catch(IOException ex){
			ret = 1;
		}
		return ret;
	}
	public void dump(){
		Iterator<AthDataRecord> itr = records.iterator();
		while(itr.hasNext()){
			AthDataRecord datarecord = itr.next();
			datarecord.dump();
		}
		System.out.println();
	}
	public void readRandom(AthDataItem optitem, String fileName, String keyName, int direction, int lock){
		// TBD : implement ...
		
	}
}
