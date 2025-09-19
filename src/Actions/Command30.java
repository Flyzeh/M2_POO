package Actions;

import Model.Model;
import Undo.UndoableCommand;

public class Command30 implements UndoableCommand {

        private final Model model;

        public Command30(Model aModel) {
            this.model = aModel;
        }

        @Override
        public void execute() {
            model.setValue(30);
        }

        @Override
        public void undo() {

        }

}
