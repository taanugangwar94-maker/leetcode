class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int num = s.charAt(i) - '0';

                if (!arr.contains(num)) {
                    arr.add(num);
                }
            }
        }
        if (arr.size() < 2) {
            return -1;
        }

        Collections.sort(arr);

        return arr.get(arr.size() - 2);
    }
}