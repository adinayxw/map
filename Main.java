import java.util.*;

public class Main {

    public static void main(String[] args) {

        //1. Create & Put
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);

        System.out.println("1. " + students);
        System.out.println("Size: " + students.size());

        // 2. Get & containsKey
        System.out.println("Aida: " + students.get("Aida"));
        System.out.println(students.containsKey("Mira") ? students.get("Mira") : "Mira not found");

        // 3. Update existing value
        Integer oldValue = students.put("Dana", 80);
        System.out.println("Old Dana score: " + oldValue);
        System.out.println(students);

        //4. Remove by key
        students.remove("Azat");
        System.out.println("After remove Azat: " + students);

        // 5. isEmpty & clear
        students.clear();
        System.out.println("Is empty: " + students.isEmpty());

        students.put("Aida", 85);
        students.put("Mira", 88);

        // 6. getOrDefault
        System.out.println(students.getOrDefault("Mira", -1));
        System.out.println(students.getOrDefault("Alex", -1));

        // 7. putIfAbsent
        students.putIfAbsent("Aida", 90);
        students.putIfAbsent("Mira", 88);
        System.out.println(students);

        //8. replace

        students.replace("Aida", 85, 86);
        students.replace("Mira", 91);
        students.replace("John", 70);
        System.out.println(students);

        //9. Iterate map

        for (String key : students.keySet()) {
            System.out.println("Key: " + key);
        }

        for (int value : students.values()) {
            System.out.println("Value: " + value);
        }

        for (Map.Entry<String, Integer> e : students.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        //10. Count score >= 80

        int count = 0;
        for (int v : students.values()) {
            if (v >= 80) count++;
        }
        System.out.println("Score >= 80: " + count);

        //11. Find max score

        int max = Integer.MIN_VALUE;
        String best = "";
        for (Map.Entry<String, Integer> e : students.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                best = e.getKey();
            }
        }
        System.out.println("Top student: " + best + " = " + max);


           //12. Word Frequency

        String text = "Java is fun and java is powerful";
        HashMap<String, Integer> wordMap = new HashMap<>();

        for (String w : text.toLowerCase().split(" ")) {
            wordMap.put(w, wordMap.getOrDefault(w, 0) + 1);
        }
        System.out.println(wordMap);


           //13. Character Frequency

        String s = "mississippi";
        HashMap<Character, Integer> charMap = new HashMap<>();

        for (char c : s.toCharArray()) {
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        }
        System.out.println(charMap);



        // 14. Group Words by Length

        String[] words = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> group = new HashMap<>();

        for (String w : words) {
            group.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        }
        System.out.println(group);


           //15. First Non-Repeating Character

        String str = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        char first = ' ';
        for (char c : str.toCharArray()) {
            if (freq.get(c) == 1) {
                first = c;
                break;
            }
        }
        System.out.println(first == ' ' ? "None" : first);


          // 16. Two Sum

        int[] nums = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (indexMap.containsKey(need)) {
                System.out.println(indexMap.get(need) + ", " + i);
            }
            indexMap.put(nums[i], i);
        }


           //17. Detect Duplicates

        String[] fruits = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> fruitMap = new HashMap<>();

        for (String f : fruits) {
            fruitMap.put(f, fruitMap.getOrDefault(f, 0) + 1);
        }

        System.out.println(fruitMap);


          // 18. Equals & Order-Insensitive

        HashMap<String, Integer> m1 = new HashMap<>();
        HashMap<String, Integer> m2 = new HashMap<>();

        m1.put("A", 1);
        m1.put("B", 2);

        m2.put("B", 2);
        m2.put("A", 1);

        System.out.println(m1.equals(m2));
        System.out.println(m1.hashCode() == m2.hashCode());


           //19. Remove entries conditionally

        Iterator<Map.Entry<String, Integer>> it = students.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 60) {
                it.remove();
            }
        }
        System.out.println(students);


          // 20. Merge scores

        HashMap<String, Integer> scores1 = new HashMap<>();
        HashMap<String, Integer> scores2 = new HashMap<>();

        scores1.put("Aida", 40);
        scores1.put("Azat", 35);
        scores1.put("Dana", 50);

        scores2.put("Azat", 10);
        scores2.put("Dana", 5);
        scores2.put("Mira", 45);

        for (String key : scores1.keySet()) {
            scores2.merge(key, scores1.get(key), Integer::sum);
        }
        System.out.println(scores2);


          // 21. Invert Map (handling collisions)

        HashMap<String, Integer> scoreMap = new HashMap<>();
        scoreMap.put("Aida", 90);
        scoreMap.put("Mira", 90);
        scoreMap.put("Azat", 80);

        HashMap<Integer, List<String>> inverted = new HashMap<>();

        for (Map.Entry<String, Integer> e : scoreMap.entrySet()) {
            inverted.computeIfAbsent(e.getValue(), k -> new ArrayList<>()).add(e.getKey());
        }
        System.out.println(inverted);


           //22. Top-K Frequent Words

        HashMap<String, Integer> freqMap = new HashMap<>();
        String[] data = {"java", "java", "map", "code", "java", "map"};

        for (String w : data) {
            freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);
        }
    }
}