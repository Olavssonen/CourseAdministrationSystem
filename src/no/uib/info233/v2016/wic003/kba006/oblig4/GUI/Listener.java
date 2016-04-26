package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

/**
 * Listener class 
 * Contains an actionlistener for every menuitem or button in the GUI
 * 
 * @author wic003, kba006
 */
public class Listener implements ActionListener {

	private GUI gui;

	public Listener(GUI gui) {
		this.gui = gui;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == gui.getStudentItem())
			studentItemPushed();
	}

	public void studentItemPushed() {
		JOptionPane.showInputDialog(null, "Search for students by name", "Search", JOptionPane.PLAIN_MESSAGE);

	}

}
