package pri_6.pri_6_3;

public class pr_012 {
    public static void main(String[] args) {
        pr_011 car = new pr_011();
        System.out.println("car company = "+car.company);
        System.out.println();

        pr_011 car1 = new pr_011("carnival");
        System.out.println("car1.company : " + car1.company);
        System.out.println("car1.model : " + car1.model);
        System.out.println();

        pr_011 car2 = new pr_011("k5","red");
        System.out.println("car2.company : " + car2.company);
        System.out.println("car2.model : " + car2.model);
        System.out.println("car2.color : " + car2.color);
        System.out.println();

        pr_011 car3 = new pr_011("ev5","black",100);
        System.out.println("car3.company : " + car3.company);
        System.out.println("car3.model : " + car3.model);
        System.out.println("car3.color : " + car3.color);
        System.out.println("car3.maxspeed : " + car3.maxspeed);
        System.out.println();

    }
}
