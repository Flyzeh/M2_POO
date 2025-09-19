package Undo;

public interface UndoableCommand {

    void execute();

    void undo();
}
