package medquest.app;

import medquest.controller.MedQuestController;
import medquest.view.MedQuestView;

public class MedQuestApp {
    public static void main(String[] args) {
        MedQuestController controller = new MedQuestController();
        MedQuestView view = new MedQuestView(controller);
        view.exibir();
    }
}
