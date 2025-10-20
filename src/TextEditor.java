public class TextEditor {

    public static void main(String[] args) {
        print("Привет!");
        capsLock();
        print("Привет!");
        capsLock();
    }

    private static boolean isCapsLock = false;

    public static void capsLock() {
        isCapsLock = !isCapsLock;
    }

    public static void print(String str) {
        if(isCapsLock){
            System.out.println(str.toUpperCase());
            return;
        }
        System.out.println(str);
    }
}


