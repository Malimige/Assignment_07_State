public class NoviceState implements CharacterState {

    @Override
    public void train(GameCharacter character) {
        System.out.println("Training...");
        character.addExperience(10);

        if (character.getExperience() >= 50) {
            character.setState(new IntermediateState());
            System.out.println("Level up! You are now Intermediate.");
        }
    }

    @Override
    public void meditate(GameCharacter character) {
        System.out.println("You cannot meditate at Novice level.");
    }

    @Override
    public void fight(GameCharacter character) {
        System.out.println("You cannot fight at Novice level.");
    }

    @Override
    public String getLevelName() {
        return "Novice";
    }
}
