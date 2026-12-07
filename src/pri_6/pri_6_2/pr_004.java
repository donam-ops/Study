package pri_6.pri_6_2;

public class pr_004 {
    public static void main(String[] args) {
        pr_003 mycar = new pr_003();

        System.out.println("company : "+ mycar.company);
        System.out.println("model name : "+ mycar.model);
        System.out.println("color : "+ mycar.color);
        System.out.println("maxspeed : "+ mycar.maxspeed);
        System.out.println("now speed : "+ mycar.speed);

        mycar.speed = 60;
        System.out.println("re speed : "+ mycar.speed);
    }
}
