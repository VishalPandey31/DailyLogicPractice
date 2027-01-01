package String;

class A{
    public static void main(String args[]){

        String s = "RLRRLLRLRL";

       int val=0;
       int ans=0;

       for(int i=0;i<s.length();i++){
         
        if(s.charAt(i)=='R'){
            val++;
       }else{
        val--;
       }

       if(val==0){
        ans++;
       }

    }
    System.out.println(ans);

    }
}