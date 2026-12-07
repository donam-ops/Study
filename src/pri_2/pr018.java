package pri_2;

public class pr018 {
    public static void main(String[]args) {
        int value=123;
        System.out.printf("price:%d won\n",value);
        System.out.printf("price:%6d won\n",value);
        System.out.printf("price:%-6d won\n",value);
        System.out.printf("price:%06d won\n",value);

        double area = 3.14*10*10;
        System.out.printf("반지름 %d인 원 넓이::%10.2f\n", 10, area);

        String name = "hong";
        String job = "programmer";
        System.out.printf("%6d ㅣ %-10s ㅣ %10s\n",1, name, job);
    }
}
