package String;

class A{

    public static void main(String  args[]){
           
        String s = "dart";
        int k = 3;
        StringBuilder str= new StringBuilder();
        for(int i=0;i<s.length();i++){
               
           str.append(s.charAt((i + k) % s.length()));

        }
        System.out.println(str);
        
    }
}