package com.athato.util;

import java.util.Vector;

/*
 * Did not exist in the library as received - proc/CobStmtMerge.cpp generates
 * calls against exactly this shape (see the comment block right above where
 * it emits "Merger mrgN = CobUtil.getMerger();"):
 *   Merger mrg1 = CobUtil.getMerger();
 *   mrg1.setCollatingSequence(String collatingseq);
 *   mrg1.addKeys(Vector <KeyType> keys);
 *   mrg1.addInputFiles(Vector <String> filenames);
 *   mrg1.sort();
 * Modeled directly on the sibling Sorter class (same shape, MERGE instead of
 * SORT semantics: multiple pre-sorted input files merged by key instead of
 * one file sorted in place). sort() is a stub - see tasklist.md section 1.3.
 */
public class Merger {
	Vector <KeyType> keys;
	Vector <String> inputFiles;
	String collatingSequence;

	public Merger(){

	}
	public void setCollatingSequence(String pcollatingseq){
		collatingSequence = pcollatingseq;
	}
	public void addKeys(Vector <KeyType> pkeys){
		keys = pkeys;
	}
	public void addInputFiles(Vector <String> pfilenames){
		inputFiles = pfilenames;
	}
	public void sort(){
		// TBD
	}
}
