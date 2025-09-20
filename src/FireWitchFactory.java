// Конкретный создатель: фабрика огненных ведьм
public class FireWitchFactory extends WitchFactory {
    @Override
    public Witch createWitch() {
        return new FireWitch();
    }
}
