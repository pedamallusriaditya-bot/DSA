class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set=new HashSet<>();
        int largest=-1;
        int largest2=-1;
        for(char x:s.toCharArray()){
            if(x>='0'&&x<='9'){
                set.add(x-'0');
            }
        }
        if(set.size()<2){
            return -1;
        }
        for (int num : set) {
            if (num>largest) {
                largest2=largest;
                largest=num;
            } else if (num>largest2) {
                largest2=num;
            }
        }
        return largest2;
    }

}