class Solution {
    public boolean isHappy(int n) {
        int sum = 0;
        Set<Integer> visited = new HashSet<>();
        while(!visited.contains(n)){
            visited.add(n);
            sum = 0;
            while(n > 0){
                int modulo = n % 10;
                modulo = modulo * modulo;
                sum += modulo;
                n = n/10;
            }
            if(sum == 1) return true;
            n = sum;
        }
        return false;
    }
}
