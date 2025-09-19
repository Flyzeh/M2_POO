package View;

import Actions.Command30;
import External.Button;
import External.Label;
import Model.Model;
import Model.ModelListener;
import Undo.UndoableCommand;

public class Window {

    private final Button btn10;
    private final Button btn20;
    private final Button btn30;
    private final Label lblValue;
    private final Label lblText;
    private final Model model;


    public Window() {
        this.btn10 = new Button();
        this.btn20 = new Button();
        this.btn30 = new Button();
        this.lblValue = new Label();
        this.lblText = new Label();
        this.model = Model.getInstance();
        buildControllers();
        buildViews();
    }

    private void buildControllers() {
        btn10.addActionListener((aEvent) -> {
            //model.setValue(10);
            UndoableCommand c10 = new Model.Command10();
            c10.execute();
        });

        btn20.addActionListener((aEvent) -> {
            UndoableCommand c20 = new Command20();
            c20.execute();
        });

        btn30.addActionListener((aEvent) -> {
            UndoableCommand c30 = new Command30(model);
            c30.execute();
        });

    }

    private void buildViews() {

        final ModelListener lblValueListener = (aModel) -> {
            lblValue.setLabel(Integer.toString(aModel.getValue()));
        };

        final ModelListener lblTextListener = (aModel) -> {
            lblText.setLabel(convertToText(aModel.getValue()));
        };

        //Abonnement.
        model.addModelListener(lblValueListener);
        model.addModelListener(lblTextListener);

        //Initialisation des vues.
        lblValueListener.modelChange(model);
        lblTextListener.modelChange(model);

        final ModelListener btn10Enabling = (aModel) -> {
            btn10.setEnabled(aModel.getValue() != 10);
        };

        model.addModelListener(btn10Enabling);
        btn10Enabling.modelChange(model);

        final ModelListener btn20Enabling = (aModel) -> {
            btn20.setEnabled(aModel.getValue() != 20);
        };
        model.addModelListener(btn20Enabling);
        btn20Enabling.modelChange(model);

        final ModelListener btn30Enabling = (aModel) -> {
            btn30.setEnabled(aModel.getValue() != 30);
        };
        model.addModelListener(btn30Enabling);
        btn30Enabling.modelChange(model);
    }

    private String convertToText(int aValue) {
        return "Coucou";
    }

    private class Command20 implements UndoableCommand {

        @Override
        public void execute() {
            Window.this.model.setValue(20);
        }

        @Override
        public void undo() {

        }
    }
}
