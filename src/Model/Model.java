package Model;

import Undo.UndoableCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Model {
    private static Model instance;
    private Integer value;
    private final List<ModelListener> listenerList;

    private Model(final int aValue) {
        this.value = aValue;
        this.listenerList = new ArrayList<>();
    }

    private Model() {
        this(10);
    }

    public static Model getInstance() {
        if (Objects.isNull(instance)) {
            instance = new Model();
        }
        return instance;
    }

    public int getValue() {return value;}

    public void setValue(final int value) {
        final UndoableCommand command = new CommandSetValue(value);
        command.execute();
        fireModelChange();
    }

    private void realSetValue(final int aValue) {
        this.value = aValue;
        fireModelChange();
    }

    public void addModelListener(final ModelListener aModelListener) {
        this.listenerList.add(aModelListener);
    }
    public void removeModelListener(final ModelListener aModelListener) {
        this.listenerList.remove(aModelListener);
    }

    private void fireModelChange() {
        for (ModelListener listener : this.listenerList) {
            listener.modelChange(this);
        }
        // listenerList.stream().forEach((l) -> l.modelChange(this));

        // listenerList.parallelStream().forEach((listener) -> listener.modelChange(this));

        /* synchronized (listenerList) {
            listenerList.parallelStream().forEach((listener) -> listener.modelChange(this));
        } */
    }

    public static class Command10 implements UndoableCommand {

        @Override
        public void execute() {
            Model.getInstance().setValue(10);
        }

        @Override
        public void undo() {

        }
    }

    private class CommandSetValue implements UndoableCommand {
        private final int newValue;

        public CommandSetValue(final Integer aValue) {
            this.newValue = aValue;
        }

        @Override
        public void execute() {
            Model.getInstance().realSetValue(newValue);
        }

        @Override
        public void undo() {}
    }
}
