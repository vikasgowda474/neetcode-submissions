class Solution {
    public boolean isAnagram(String s, String t) {
        char a[]=s.toCharArray();
        Arrays.sort(a);
        s=new String(a);

        char b[]=t.toCharArray();
        Arrays.sort(b);
        t=new String(b);

        if(s.equals(t)){
            return true;
        }
        return false;

    }
}
