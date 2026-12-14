public class Methodd {
    static int Sum(int x,int y){
        int z;
        if(x<y){
            z=x+y;
        }else{
            z=(x*y)+5;
        }
        return z;
    }
    public static void main(String[] args) {
        int a=5;
        int b=7;
        int c;
        c=Sum(a,b);
        int a1=20;
        int b1=10;
        int c1=Sum(a1,b1);
        System.out.println(c);
        System.out.println(c1);
    }
}
