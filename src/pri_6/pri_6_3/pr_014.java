package pri_6.pri_6_3;

public class pr_014 {
    public static void main(String[] args) {
        pr_013 car = new pr_013();
        System.out.println("car.company : "+ car.company);
        System.out.println();

        pr_013 car1 = new pr_013("model3");
        System.out.println("car1.company : "+ car1.company);
        System.out.println("Car1.model : "+ car1.model);
        System.out.println();

        pr_013 car2 = new pr_013("model y","red");
        System.out.println("car2.company : " + car2.company);
        System.out.println("car2.model : " + car2.model);
        System.out.println("car2.color" + car2.color);
        System.out.println();

        pr_013 car3 = new pr_013("syber truck", "black",440);
        System.out.println("car3.company"+car3.company);
        System.out.println("car3.model : " + car3.model);
        System.out.println("car3.color : " + car3.color);
        System.out.println("car3.speed : " + car3.maxspeed);
    }
}
