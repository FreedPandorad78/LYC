package funcional;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Funcional {
    public Funcional() {

    }

    static void main() {
        Function<Integer, Integer> cuadrado = (x)->{return x*x;};
        Function<Integer, Boolean> isOdd = (x)->x%2!=0;
        System.out.println(cuadrado.apply(4));
        System.out.println(isOdd.apply(11));
        BiFunction<Integer, Integer, Integer> multiplicar = (x, y)->x*y;
        System.out.println(multiplicar.apply(1,2));
    }


}