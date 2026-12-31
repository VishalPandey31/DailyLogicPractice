package String;

class A{
    
    public static void main(String args[]){

          int arr[] = {2, 1, 4, 3};

         int n=arr.length;
          int post1=0;
          int postn=0;
        for(int i=0;i<arr.length;i++){
            
            if(arr[i]==1){
              post1 =i;
            }
            if(arr[i]==n){
                postn=i;
            }
        }

        int ans=post1+(n-postn-1);

        if(post1>postn){
            ans--;
        }
       System.out.println(ans);
    }

}