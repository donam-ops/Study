package pri_2;

public class pr017 {
    public static void main(String[] args) {
        int i1=Integer.parseInt("10");
        double d1=Double.parseDouble("3.14");
        boolean b1=Boolean.parseBoolean("true");

        System.out.println("1번="+i1);
        System.out.println("2번="+d1);
        System.out.println("3번="+b1);

        String s1=String.valueOf(10);
        String s2=String.valueOf(3.14);
        String s3=String.valueOf(true);

        System.out.println("str1="+s1);
        System.out.println("str2="+s2);
        System.out.println("str3="+s3);
    }
}