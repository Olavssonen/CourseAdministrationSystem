package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Part;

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
		else if (e.getSource() == gui.getNameItem())
			nameItemPushed();
		else if (e.getSource() == gui.getPartGradeItem())
			partGradeItemPushed();
		else if (e.getSource() == gui.getTotalGradeItem())
			totalGradeItemPushed();
		else if (e.getSource() == gui.getCourseButton())
		    courseButtonPushed();
	    else if (e.getSource() == gui.getGradeBox())
		    comboBoxPushed();
	    else if (e.getSource() == gui.getAddButton())
	    	addButtonPushed();
	}

	

	public void studentItemPushed() {
		JOptionPane.showInputDialog(null, "Search for students by name", "Search", JOptionPane.PLAIN_MESSAGE);

	}
	public void nameItemPushed() {
		System.out.println("Name item pushed");
	}
	public void partGradeItemPushed() {
		System.out.println("Part grade item pushed");
	}
	public void totalGradeItemPushed() {
		System.out.println("Total grade item pushed");
	}
	public void courseButtonPushed() {
		gui.initMainGUI();
	}
	public void comboBoxPushed() {
		JComboBox grades = new JComboBox(gui.getGradeStrings());
		grades.setSelectedIndex(4);
		grades.addActionListener(this);
	}
	private void addButtonPushed() {
		Part part = new Part(1, gui.getPartField().getText(), (int) gui.getGradeBox().getSelectedItem());
		System.out.println("Add button pushed");
		System.out.println(gui.getPartField().getText());
		System.out.println(gui.getGradeStrings().length);
		System.out.println();
		
	}

}
