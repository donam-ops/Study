package pri_2;

public class pr012 {
    public static void main(String[]args) {
        byte bytevalue=10;
        int intValue=bytevalue;
        System.out.println("intValue:"+intValue);
        char charValue='가';
        intValue=charValue;
        System.out.println("가의 유니코드:"+intValue);
        intValue=50;
        long longValue=intValue;
        System.out.println("longValue:"+longValue);
        longValue=100;
        float floatValue=longValue;
        System.out.println("floatValue:"+floatValue);
        floatValue=100.5f;
        double doublevalue=floatValue;
        System.out.println("doublevalue:"+doublevalue);
    }
}
