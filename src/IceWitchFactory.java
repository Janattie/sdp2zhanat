// Конкретный создатель: фабрика ледяных ведьм
public class IceWitchFactory extends WitchFactory {
    @Override
    public Witch createWitch() {
        return new IceWitch();
    }
}
