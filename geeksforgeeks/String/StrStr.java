/*
problem: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O(n), SC: O(n)
 */

public class StrStr {
	private static int[] buildLps(String pattern) {
		int lenPattern = pattern.length();
		int[] lps = new int[lenPattern];
		int i = 1;
		int prefixLen = 0;

		while (i < lenPattern) {
			if (pattern.charAt(i) == pattern.charAt(prefixLen)) {
				prefixLen++;
				lps[i] = prefixLen;
				i++;
			} else if (prefixLen > 0) {
				prefixLen = lps[prefixLen - 1];
			} else {
				lps[i] = 0;
				i++;
			}
		}

		return lps;
	}

	public int strStr(String haystack, String needle) {
		if (needle == null || needle.isEmpty()) {
			return 0;
		}
		if (haystack == null || needle.length() > haystack.length()) {
			return -1;
		}

		int haystackLen = haystack.length();
		int needleLen = needle.length();
		int[] lps = buildLps(needle);

		int i = 0; // index in haystack
		int j = 0; // index in needle

		while (i < haystackLen) {
			if (haystack.charAt(i) == needle.charAt(j)) {
				i++;
				j++;
				if (j == needleLen) {
					return i - needleLen;
				}
			} else if (j > 0) {
				j = lps[j - 1];
			} else {
				i++;
			}
		}

		return -1;
	}
}