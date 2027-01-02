class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int num = ch - '0';

                if (!list.contains(num)) {
                    list.add(num);
                }
            }
        }

        Collections.sort(list);

        return list.size() < 2 ? -1 : list.get(list.size() - 2);
    }
}