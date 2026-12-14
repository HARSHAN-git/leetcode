//https://www.geeksforgeeks.org/problems/group-shifted-string/1
//here we use a shift pattern which is string as our key and add them to that group in hm
import java.util.*;
class Solution {
    public ArrayList<ArrayList<String>> groupShiftedString(String[] arr) {
        ArrayList<ArrayList<String>> res=new ArrayList<ArrayList<String>>();
        //let the key be the length of the string
        //value be the list of string of that length
        HashMap<String,ArrayList<String>> hm=new HashMap<>();
        for(String s:arr){
            String pattern=getpattern(s);
            if(hm.containsKey(pattern)){
                ArrayList<String> lst=hm.get(pattern);
                lst.add(s); //its not a copy ,but a direct reference to the memory of lst in hm
            }
            else{
                ArrayList<String> lst=new ArrayList<>();
                lst.add(s);
                hm.put(pattern,lst);
            }
        }
        for(Map.Entry<String,ArrayList<String>> entry:hm.entrySet()){
            ArrayList<String> lst=entry.getValue();
            res.add(lst);
        }
        return res;
    }
    //eg : "acd" and "dfg" are of group "acd" lets see how for getpattern("dfg")
    public String getpattern(String s){
        //lets calculate the shift from a
        int shift=s.charAt(0)-'a'; //'d'-'a' => 3 shift
        StringBuilder sb=new StringBuilder(); //what pattern group it belongs to
        for(int i=0;i<s.length();i++){
            char c=(char)((s.charAt(i)-'a'-shift+26)%26+'a');
            //c=(char)(('d'-'a'-3+26)%26+'a')
            //c=(char)((3-3+26)%26+'a')
            //c=(char)((26)%26+'a')
            //c=(char)(0+'a') 
            //c='a' and the remaining char from "dfg" becomes "acd"
            sb.append(c);
        }
        //our pattern becomes acd
        return sb.toString();
    }
}