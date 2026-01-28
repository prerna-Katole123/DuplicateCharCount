import java.util.HashMap;
import java.util.Map;

public class DuplicateCharEx2 {
	public static void main(String[] args) {
		String str = "swiss mississippi";
		Map<Character, Integer> map = new HashMap<>();

		for (Character c : str.toCharArray()) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}

		System.out.println("Duplicate characters");
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + "=" + entry.getValue());
			}
		}
	}
}
