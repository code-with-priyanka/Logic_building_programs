public class FloatReverse {
    public static void main(String[] args) {
        Float num=12.43f;
        String s=Float.toString(num);

        String rev=" ";

        for(int i=s.length()-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        float result=Float.parseFloat(rev);
        System.out.println(result);

        


        
    }
    
}
