class Solution {
    int i = 0; // tracks current position
    String f;
    int n;
    public String countOfAtoms(String formula) {
        f = formula; n = f.length();
        TreeMap<String, Integer> tm = parse();
        StringBuilder sb = new StringBuilder("");
        for(Map.Entry<String, Integer> e : tm.entrySet()) {
            sb.append(e.getKey());
            if (e.getValue() > 1)
                sb.append(e.getValue());
        }
        return sb.toString();
    }

    //current part k atoms ko tm m store krega parse
    private TreeMap<String, Integer> parse() {
        TreeMap<String, Integer> map = new TreeMap<>();
        while (i < n && f.charAt(i) != ')') {
            if (f.charAt(i) == '(') {
                i++;
                TreeMap<String, Integer> inner = parse();
                i++;
                int num = getNumber();
                for (Map.Entry<String, Integer> e : inner.entrySet()) {
                    String key = e.getKey();
                    int updatedValue = map.getOrDefault(key, 0) + e.getValue() * num;
                    map.put(key, updatedValue);
                }
            } else { // store atoms as string
                StringBuilder currEl = new StringBuilder();
                currEl.append(f.charAt(i++));
                while (i < n && Character.isLowerCase(f.charAt(i))) currEl.append(f.charAt(i++));
                int num = getNumber();
                String atom = currEl.toString();
                map.put(atom, map.getOrDefault(atom, 0) + num);
            }
        }
        return map;
    }
    private int getNumber() { // keep accumulating and moving till the next character is not a number
        int num = 0;
        while (i < n && Character.isDigit(f.charAt(i))) {
            num *= 10;
            num += (f.charAt(i) - '0');
            i++;
        }
        return num == 0 ? 1 : num;
    }
    // H -> 1 // O -> 2
}