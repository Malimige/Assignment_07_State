public class ExpertState implements CharacterState {

    @Override
    public void train(GameCharacter character) {
        System.out.println("Training...");
        character.addExperience(20);
        checkForMaster(character);
    }

    @Override
    public void meditate(GameCharacter character) {
        System.out.println("Meditating...");
        character.addHealth(15);
    }

    @Override
    public void fight(GameCharacter character) {
        System.out.println("Fighting!");
        character.reduceHealth(20);
        character.addExperience(30);
        checkForMaster(character);
    }

    private void checkForMaster(GameCharacter character) {
        if (character.getExperience() >= 150) {
            character.setState(new MasterState());
            System.out.println("You have reached MASTER level!");
        }
    }

    @Override
    public String getLevelName() {
        return "Expert";
    }
}
