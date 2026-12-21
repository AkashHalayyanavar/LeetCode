class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> mp = new HashMap<>();

        for (String str: strs) {

            char[] chars = str.toCharArray();
            //sort char array
            Arrays.sort(chars);
            String sortedStr = new String(chars);
            
            
            if (mp.containsKey(sortedStr)) {
                List<String> list = mp.get(sortedStr);
                list.add(str);
            } else {
                List<String> list = new ArrayList<>();
                list.add(str);

                mp.put(sortedStr, list);
            }
        }

        // for (Map.Entry<String, List<String>> e: mp.entrySet()) {
        //     result.add(e.getValue());
        // }
        
        // return result;

        return new ArrayList<>(mp.values());
    }
}