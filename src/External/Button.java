package External;

import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class Button {
    private final List<ActionListener> listeners;
    private Boolean enabled;

    public Button(final boolean aEnabled) {
        this.enabled = aEnabled;
        listeners = new ArrayList<ActionListener>();
    }

    public Button() {
        this(true);
    }

    public void addActionListener(final ActionListener aListener) {
        listeners.add(aListener);
    }

    public void removeActionListener(final ActionListener aListener) {
        listeners.remove(aListener);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(final boolean aEnabled) {
        this.enabled = aEnabled;
    }
}
