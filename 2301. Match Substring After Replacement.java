class Solution {
    Map<Character, Set<Character>> mp;

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        mp = new HashMap<>();

        for (char[] map : mappings) {
            char oldL = map[0];
            char newL = map[1];

            if (!mp.containsKey(oldL)) {
                mp.put(oldL, new HashSet<>());
            }

            mp.get(oldL).add(newL);
        }

        for (int i = 0; i <= m - n; i++) {
            boolean found = true;

            for (int j = 0; j < n; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);

                if (c1 != c2 &&
                        (!mp.containsKey(c2) || !mp.get(c2).contains(c1))) {
                    found = false;
                    break;
                }
            }

            if (found) {
                return true;
            }
        }

        return false;
    }
}
