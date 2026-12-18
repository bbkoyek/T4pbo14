package modul;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class SimpleDocumentListener implements DocumentListener {
    private final Runnable aksi;

    public SimpleDocumentListener(Runnable aksi) {
        this.aksi = aksi;
    }

    @Override
    public void insertUpdate(DocumentEvent e) { aksi.run(); }

    @Override
    public void removeUpdate(DocumentEvent e) { aksi.run(); }

    @Override
    public void changedUpdate(DocumentEvent e) { aksi.run(); }
}
