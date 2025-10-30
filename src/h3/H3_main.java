package h3;

public class H3_main {
    public static void  main(String[] args){
        int i = 150;
        int j = 170;
        int k = -10;
        /*
        Ausdruck 1: i > j
        Ausdruck 2: i > 200
        Ausdruck 3: j > 100
         */
        //Fall A: k = 1
        if ((i > j) && !(i > 100) && !(j > 100)){
            k = 1;
        }
        //Fall B: k = 2
        else if ((i > j) && (i > 200) && !(j > 100)){
            k = 2;
        }
        //Fall C: k = 3
        else if ((i > j) && (i > 200) && (j > 100)){
            k = 3;
        }
        //Fall D: k = 4
        else if (!(i > j) && !(i > 100) && !(j > 100)){
            k = 4;
        }
        //Fall E: k = -10
        else{
            k = -10;
        }
        System.out.println("Der Wert für k ist: " + k + ".");

    }
}