public class Armstrongarray {

    public static void main(String[] args) {
        
        int arr[]={35,50,70,90,120,130,153};
        
        for(int i=0;i<arr.length;i++){

        int sum=0;
        int num=arr[i];
        int temp=num;

        while(num!=0){
            int digit=num%10;
            sum=sum+digit*digit*digit;
            num=num/10;

        }
        if(temp==sum){
            System.out.println("Armstromng");
        }
        else{
            System.out.println("no armmstrong");
        }
        

        }
        
       
    }
    
}
