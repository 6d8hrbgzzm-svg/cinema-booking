package kz.cinema.view;
import javax.swing.event.*;
public abstract class SimpleDocumentListener implements DocumentListener {public abstract void changed();public void insertUpdate(DocumentEvent e){changed();}public void removeUpdate(DocumentEvent e){changed();}public void changedUpdate(DocumentEvent e){changed();}}
