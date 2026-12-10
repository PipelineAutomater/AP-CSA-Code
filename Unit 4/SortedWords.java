
public class SortedWords {
	public static void main(String[] args) {
		String[] a = {"battle", "cattle", "rattlesnake", "banana", "Mississippi"};
		System.out.println(numWordsWithPatterns(a, "ttle"));
	}
	
	public static int numWordsWithPatterns (String[] a, String pattern) {
		int count = 0;
		for (String s : a)
			if (s.contains(pattern))
				count++;
		return count;
	}
}
