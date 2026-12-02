class DSU{
    int[] parent;
    int[] rank;

    DSU(int n){
        parent = new int[n];
        rank = new int[n];

        for(int i = 0 ; i<n ; i++){
            parent[i] = i;
            rank[i] = 0;
        }
    }

    void union(int x , int y){
        int x_parent = find(x);
        int y_parent = find(y);

        if(x_parent == y_parent) return;

        if(rank[x_parent] > rank[y_parent]){
            parent[y_parent] = x_parent;
        }else if(rank[y_parent] > rank[x_parent]){
            parent[x_parent] = y_parent;
        }else{
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }

    int find(int x){
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }
}
class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        HashMap<Integer, List<Integer>> hm = new HashMap<>();

        for (List<Integer> row : pairs) {
            int u = row.get(0);
            int v = row.get(1);

            dsu.union(u, v);
        }

        for (int i = 0; i < n; i++) {
            int i_parent = dsu.find(i);
            hm.putIfAbsent(i_parent,new ArrayList<>());
            hm.get(i_parent).add(i);
        }
        char[] result = s.toCharArray();

        for (int key : hm.keySet()) {
            List<Integer> list = hm.get(key);

            StringBuilder sb = new StringBuilder();
            for (int idx : list) {
                sb.append(s.charAt(idx));
            }
            char[] ch = sb.toString().toCharArray();

            Arrays.sort(ch);
            for (int i = 0; i < list.size(); i++) {
                result[list.get(i)] = ch[i];
            }

        }
        return new String(result);

    }

}