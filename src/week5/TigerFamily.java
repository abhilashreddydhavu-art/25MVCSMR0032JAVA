package week5;

class sherni {
    void eatingGame() {
        System.out.println("Sherni won");
    }
}

class PuliBidda extends sherni {
    void eatingGame() {
        System.out.println("PuliBidda won");
    }
}
class pulichinnaBidda extends PuliBidda{
    void eatingGame() {
        System.out.println("PuliBidda won");
    }
}




public class TigerFamily {

    public static void main(String[] args) {
        sherni obj = new PuliBidda();
        obj.eatingGame();
    }

}