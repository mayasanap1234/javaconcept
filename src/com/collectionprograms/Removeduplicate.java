package com.collectionprograms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Removeduplicate {

	public static void removedupwithorder() {

		List<Integer> list = Arrays.asList(11, 2, 3, 4, 5, 66, 1, 2, 3, 4);
		Set<Integer> set = new LinkedHashSet<Integer>(list);
		System.out.println(set);
	}

	public static void remdupwithsort() {
		List<Integer> l1 = Arrays.asList(12, 1, 2, 3, 8, 9, 3, 4, 2, 1, 24);
		Set<Integer> s1 = new TreeSet<Integer>(l1);
		System.out.println(s1);
	}

	public static void remdupwithrandom() {
		List<Integer> l2 = Arrays.asList(22, 1, 6, 3, 4, 99, 2, 3, 1);
		Set<Integer> s2 = new HashSet<Integer>(l2);
		System.out.println(s2);
	}

	public static void main(String[] args) {
		removedupwithorder();
		remdupwithsort();
		remdupwithrandom();
	}

}
