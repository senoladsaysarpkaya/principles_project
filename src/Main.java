import boundaries.*;

public class Main {
    public static void main(String[] args) {
        IntroductionUI introUI = new IntroductionUI();

        introUI.welcome();
        introUI.authenticate();

        ProgramUI ui = introUI.createProgramUI();
        ui.startProgram();
    }
}
