package pri_2;

public class pr016 {
    public static void main(String[]args) {
        byte b1=10;
        byte b2=20;
        int i1=b1+b2;
        System.out.println(i1);

        char c1='A';
        char c2=1;
        int i2=c1+c2;
        System.out.println("유니코드="+i2);
        System.out.println("출력문자="+(char)i2);//변수 명 앞 (char)을 할 경우 출력값 의 형질이 char 이 됨

        int i3=10;
        int i4=i3/4;
        System.out.println(i4);

        int i5=10;
        double d1=i5/4.0;
        System.out.println(d1);

        int x=1;
        int y=2;
        double r=(double)x/y;
        System.out.println(r);
    }
}
