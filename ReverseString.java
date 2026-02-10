public class ReverseString {
    public static void main(String[] args) {
        String str="hello";
        String rev="null";

        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);

        }
        System.out.println("original string :-"+str);
        System.out.println("reverse string :-"+rev);
    }
    
}



// public class ReverseString {
//     public static void main(String[] args) {

//         String str = "Hello";

//         StringBuilder sb = new StringBuilder(str);
//         sb.reverse();

//         System.out.println(sb.toString());
//     }
// }
