import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class MainApp {

    public static void scriere(Set<EvenimentCultural> set) {
        try {
            ObjectMapper mapper=new ObjectMapper();
            File file=new File("src/main/resources/artisti.json");
            mapper.writeValue(file,set);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static Set<EvenimentCultural> citire() {
        try {
            File file=new File("src/main/resources/artisti.json");
            ObjectMapper mapper=new ObjectMapper();
            Set<EvenimentCultural> set = mapper
                    .readValue(file, new TypeReference<Set<EvenimentCultural>>(){});
            return set;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void verificare(){
        Scanner scanner=new Scanner(System.in);
        while(scanner.hasNextLine()){
        }

    }

    static void main() throws JsonProcessingException {
       /* Scanner sc=new Scanner(System.in);
        ObjectMapper mapper=new ObjectMapper();
        String json = sc.nextLine();
        System.out.println("Introduceti valorile pentru json: ");
        List<EvenimentCultural> eveniment= mapper.readValue(json, new TypeReference<List<EvenimentCultural>>(){});
        scriere(eveniment); */

        /*List<EvenimentCultural> eveniment = List.of(
                new Concert(tipEveniment.ARTA,43,45,"Darkin_sin"),
                new Expozitie(tipEveniment.LITERATURA,68,4,20)
                );
        scriere(eveniment);*/
        Set<EvenimentCultural>set1=new HashSet<>();
        set1.add(new Concert(tipEveniment.ARTA,43,45,"Darkin_sin"));
        set1.add(new Expozitie(tipEveniment.LITERATURA,68,4,20));
        set1.forEach(System.out::println);


        boolean exista= set1.stream().filter(e->e instanceof Concert).map(e->(Concert)e).anyMatch(c->c.getArtistPrincipal().equalsIgnoreCase("Eminem"));

        if (exista) {
            System.out.println("Eminem exista");
        }
        else{
            System.out.println("Eminem nu exista");
        }
    }
}
