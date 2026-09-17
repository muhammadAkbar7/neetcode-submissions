class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> count = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            int[] letters = new int[26];

            for (char c : strs[i].toCharArray()) {
                letters[c - 'a']++;
            }

            String key = Arrays.toString(letters);

            if (!count.containsKey(key)) {
                count.put(key, new ArrayList<>());
            }

            count.get(key).add(strs[i]);
        }

        List<List<String>> listdubs = new ArrayList<>(count.size());

        for (String key : count.keySet()) {
            listdubs.add(count.get(key));
        }

        return listdubs;
    }
}
