package week05;
import java.util.Arrays;
public class StringUtil {
    public static String reverse(String s){
        StringBuilder sb = new StringBuilder();
        for(int i=s.length()-1; i>=0;i--){
            char c= s.charAt(i);
            sb.append(c);
        }
        return sb.toString();
    }
    public static String explode(String s) {
    StringBuilder sb = new StringBuilder();
    for (int i = 1; i <= s.length(); i++) {
        for(int j=0; j<i; j++){
            sb.append(s.charAt(j));
        }
        //sb.substring(0,i);
    }
    return sb.toString();
}
    public static String sort(String s){
        char[] arr=s.toCharArray();
        // for(int i=0;i<arr.length;i++){
        //     for(int j=i+1;j<arr.length;j++){
        //         if(arr[i]>arr[j]){
        //             char temp=arr[i];
        //             arr[i]=arr[j];
        //             arr[j]=temp;
        //         }
        //     }
        // }
        Arrays.sort(arr);        
        return new String(arr);
    }
    public static Boolean anagram(String s1,String s2){
        String s3=sort(s1);
        String s4=sort(s2);
        return s3.equals(s4);
    }
    public static String swap(String s) {
    StringBuilder sb= new StringBuilder();
    String[] s_array=s.split( " ");
    for(int i=0;i<s_array.length;i++){
        char[] c=s_array[i].toCharArray();
       char temp=c[0];
       c[0]=c[c.length-1];
       c[c.length-1]=temp;
       sb.append(c);
       sb.append( " ");
    }
    return sb.toString();
    }
    public static void main(String[] args) {
        String s1="bagye";
        String s2="bayeg";
        String s3="This is Spring 2026";
        System.out.println(reverse(s1));
        System.out.println(explode(s1));
        System.out.println(sort(s1));
        System.out.println(anagram(s1,s2));
        System.out.println(swap(s3));
    }
}
