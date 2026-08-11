package com.athato.util;

import java.util.Vector;

import com.athato.fileio.AthFileObject;

public class Sorter {
	 Vector <KeyType> keys;
	 Vector <AthFileObject> outfiles;
	 
	 public Sorter(){
		 
	 }
	 public void addKeys(Vector <KeyType> pkeys){
		 keys = pkeys;				 
	 }
	 public void addOutputFiles(Vector <AthFileObject> poutfiles){
		 outfiles = poutfiles;
	 }
	 public void sort(){
		 // TBD
	 }
}
