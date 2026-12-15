package pri_6.pri_6_3;

public class pr_011 {
    String company = "kia";
    String model;
    String color;
    int maxspeed;

    pr_011(){
    }

    pr_011(String model){
        this.model = model;
    }

    pr_011(String model, String color){
        this.model = model;
        this.color = color;
    }

    pr_011(String model, String color, int maxspeed){
        this.model = model;
        this.color = color;
        this.maxspeed = maxspeed;
    }
}
