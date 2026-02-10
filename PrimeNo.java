public class PrimeNo {
    public static void main(String[] args) {
        
        int arr[]={10,13,17,19,23,27};
        
        for(int i=0;i<arr.length;i++){

             if(arr[i]==1||arr[i]==2){
            System.out.println("primeno");
        }
        else if(arr[i] %2!=0){

            System.out.println("prime no");

        }
        else{
             System.out.println("not prime ");

        }

        }
       
    }
    
}
