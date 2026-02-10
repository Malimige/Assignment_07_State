public class IntermediateState implements CharacterState {

    @Override
    public void train(GameCharacter character) {
        System.out.println("Training...");
        character.addExperience(15);

        if (character.getExperience() >= 100) {
            character.setState(new ExpertState());
            System.out.println("Level up! You are now Expert.");
        }
    }

    @Override
    public void meditate(GameCharacter character) {
        System.out.println("Meditating...");
        character.addHealth(10);
    }

    @Override
    public void fight(GameCharacter character) {
        System.out.println("You cannot fight at Intermediate level.");
    }

    @Override
    public String getLevelName() {
        return "Intermediate";
    }
}
