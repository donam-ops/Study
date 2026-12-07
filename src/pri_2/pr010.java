package pri_2;

public class pr010 {
    public static void main(String[]args) {
        //float v=3.14컴파일 에러
        float v1=3.14f;
        double v2=3.14;
        float v3=0.123456789f;
        double v4=0.1234567890123456789;
        System.out.println("v1="+v1);
        System.out.println("v2="+v2);
        System.out.println("v3="+v3);
        System.out.println("v4="+v4);
        double v5=3e6;
        float v6=3e6F;
        double v7=2e-3;
        System.out.println("v5="+v5);
        System.out.println("v6="+v6);
        System.out.println("v7="+v7);
    }
}
