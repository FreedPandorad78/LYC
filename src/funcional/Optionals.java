package funcional;

import java.util.*;

public class Optionals {
    public Optionals(){}
    static Optional<List<String>> getOptionNames(){
        return Optional.of(new LinkedList<>());
    };
    static Optional<String> optionalMVP(){
        try{
            return Optional.of("Gabriel");
        }catch(Exception e){
            e.printStackTrace();
            return Optional.empty();
        }
    }
    public static void main(String[] args) {
        List<Persona> w=Arrays.asList(
                new Persona("Juan","Perez",10),
                new Persona("Gabriel","Pitalito",18),
                new Persona("Gabriel","Giraldo",10),
                new Persona("Dylan","Mejia",17)
        );
        w.stream().
                map(persona->{
                    persona.setEdad(persona.getEdad()+1);
                    return persona;
                })
                .sorted(Comparator.comparing(Persona::getEdad).reversed()).
                forEach(System.out::println);
        long count=w.stream().filter(
                s->s.getEdad()>=18
        ).count();
        System.out.println(count);
    }
}