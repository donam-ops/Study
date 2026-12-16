package pri_6.pri_6_3;

public class pr_013 {
    String company = "tesla";
    String model;
    String color;
    int maxspeed;

    pr_013(){
    }

    pr_013(String model){
        this(model,"silver",250);
    }

    pr_013(String model, String color){
        this(model, color, 250);
    }

    pr_013(String model, String color, int maxspeed){
        this.model = model;
        this.color = color;
        this.maxspeed = maxspeed;
    }
}
