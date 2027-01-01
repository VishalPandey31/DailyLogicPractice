package String;

class A{
    public static void main(String args[]){
            
         String num = "24123";

      char [] str=num.toCharArray();
          
       int sum=0;
       int  sum2=0;
      for(int i=0;i<str.length;i+=2){
          
       if(str[i]>0){
        sum+=str[i]-'0';
       }
        
      }
      for(int j=1;j<str.length;j+=2){
         if(str[j]>0){
            sum2+=str[j]-'0';
      }

    }

    if (sum==sum2) {
        System.out.println("True");
    }else{
         System.out.println("False");
    }
} 
    
}