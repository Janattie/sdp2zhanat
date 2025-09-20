// Клиентский код
public class main {
    public static void main(String[] args) {
        // Клиент выбирает фабрику, но не знает, какая ведьма создаётся внутри

        WitchFactory fireFactory = new FireWitchFactory();
        Witch fireWitch = fireFactory.createWitch();
        fireWitch.castSpell();

        WitchFactory iceFactory = new IceWitchFactory();
        Witch iceWitch = iceFactory.createWitch();
        iceWitch.castSpell();
    }
}
