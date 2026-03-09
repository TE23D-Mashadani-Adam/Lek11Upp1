import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Iterator;

public class App {
    public static void main(String[] args) throws Exception {
        List<Person> register = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        register.add(new Person("Adam", 2005));
        register.add(new Person("Mostafa", 2007));
        register.add(new Person("John", 2006));
        register.add(new Person("Mohammed", 1999));

        //Gör att programmet fortsätter köras
        while (true) {
            
        

        System.out.println("1. Lägg till 2. Hitta 3. Ta bort 4. Visa listan");
        int svar = scanner.nextInt();
        scanner.nextLine();

        switch (svar) {
            case 1:
                System.out.println("Välj namn");
                String svarNamn = scanner.nextLine();
                System.out.println("Väljd födelseår");
                int svarFödelseår = scanner.nextInt();

                scanner.nextLine();

                läggTillPersonObjekt(register, svarNamn, svarFödelseår);
                break;
            case 2:
                System.out.println("Skriv namn på personen du vill hitta");
                String svarHitta = scanner.nextLine();
                hittaPerson(svarHitta, register);
                break;
            case 3:
                System.out.println("Ange namn på person du vill ta bort");
                String svarTaBort = scanner.nextLine();
                taBortPerson(register, svarTaBort);
                break;
            case 4:
                for (Person person : register) {
                    System.out.println(person.toString());
                }
            default:
                break;
        }

    }

    }

    static void läggTillPersonObjekt(List<Person> lista, String namn, int fodelsear) {
            lista.add(new Person(namn, fodelsear));
    }

    static void hittaPerson(String namn, List<Person> lista) {
        for (Person person : lista) {
            if (namn.equals(person.getNamn())) {
                System.out.println(person.getNamn() + " är hittad i listan!");
            }
        }
    }

    static void taBortPerson(List<Person> persons, String namn) {
        Iterator<Person> it = persons.iterator();

        while (it.hasNext()) {
            Person p = it.next();

            if (p.getNamn().equals(namn)) {
                it.remove();
                System.out.println(namn + " borttagen från listan");
            }
        }
    }

}
