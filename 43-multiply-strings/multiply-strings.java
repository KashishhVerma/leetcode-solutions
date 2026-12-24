class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0")||num2.equals("0")) return "0";
        
        int n=num1.length();
        int m=num2.length();
        int pos[]=new int[n+m];
        for(int i=n-1;i>=0;i--){
            int d1=num1.charAt(i)-'0';
            for(int j=m-1;j>=0;j--){
                int d2=num2.charAt(j)-'0';
                int mul=d1*d2+pos[i+j+1];
                pos[i+j+1]=mul%10;
                pos[i+j]+=mul/10;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int p:pos){
            if(sb.length()==0&&p==0)continue;
            sb.append(p);
        } 
        return sb.length()==0?"0":sb.toString();

    }
}