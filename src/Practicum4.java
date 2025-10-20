public class Practicum4 {
    public static void main(String[] args) {
        Capitalizator check = new Capitalizator();
        System.out.println(check.capitalize("я не волшебник, я только учусь!"));
    }
}

class Capitalizator {
    public String capitalize(String str) {
        return str.substring(0,1).toUpperCase() + str.substring(1);
    }
}

