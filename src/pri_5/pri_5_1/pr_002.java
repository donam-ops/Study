package pri_5.pri_5_1;

public class pr_002 {
    public static void main(String[] args) {

        String s1 = "sin m c";
        String s2 = "sin m c";

        if (s1 == s2){
            System.out.println("둘이는 참조가 같음");
        } else  {
            System.out.println("참조가 다름");
        }

        if (s1.equals(s2)) {
            System.out.println("둘이는 문자열이 같음");
        }

        String v1 = "sin ramen";
        String v2 = "jin ramen";

        if (v1 == v2) {
            System.out.println("참조같음");
        } else {
            System.out.println("참조달라");
        }

        if (v1.equals(v2)){
            System.out.println("문자열이 같음");
        }else {
            System.out.println("문자열이 다름");
        }
    }
}
