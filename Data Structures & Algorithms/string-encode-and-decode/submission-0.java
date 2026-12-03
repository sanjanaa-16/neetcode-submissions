class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result=new ArrayList<>();
        int i=0;
        int j;
        while(i<str.length()){
            j=i;
            while(str.charAt(j)!='#'){
                j++;
            }
                int n=Integer.parseInt(str.substring(i,j));
                result.add(str.substring(j+1,n+j+1));
                i=n+j+1;
        }
        return result;
    }
}
