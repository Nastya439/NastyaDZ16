public class Practicum3 {
    public static void main(String[] args) {
        FindRepeats check = new FindRepeats();
        System.out.println(check.numberOfRepeats("раз, раз, раз", "раз"));
        System.out.println(check.numberOfRepeats("раз два три, раз два три", "раз"));// вернёт 2
        System.out.println(check.numberOfRepeats("Hello, world!", "goodbye"));// вернёт 0
    }
}

class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        int count = 0;
        while (text.contains(substring)){
            count++;
            text = text.substring(text.indexOf(substring) + substring.length());
        }
        return count;
    }
}

