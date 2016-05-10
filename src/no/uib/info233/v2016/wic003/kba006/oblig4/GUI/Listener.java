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
//	    else if (e.getSource() == gui.getGradeBox())
//		    comboBoxPushed();
	    else if (e.getSource() == gui.getAddButton())
	    	addButtonPushed();
	}

	/**
	 * studentItemPushed method
	 * If the studentItem is pushed, create a popup window
	 */
	public void studentItemPushed() {
		JOptionPane.showInputDialog(null, "Search for students by name", "Search", JOptionPane.PLAIN_MESSAGE);

	}
	/**
	 * nameItemPushed method
	 * If the nameItem is pushed, sort by student name
	 */
	public void nameItemPushed() {
		System.out.println("Name item pushed");
	}
	/**
	 * partGradeItemPushed method
	 * If the partGradeItem is pushed, sort by part grade
	 */
	public void partGradeItemPushed() {
		System.out.println("Part grade item pushed");
	}
	/**
	 * totalGradeItemPushed method
	 * If the totalGradeItem is pushed, sort by total grade
	 */
	public void totalGradeItemPushed() {
		System.out.println("Total grade item pushed");
	}
	/**
	 * courseButtonPushed method
	 * If the courseButtonis pushed, initiate the mainframe in the GUI
	 */
	public void courseButtonPushed() {
		gui.initMainGUI();
		
		System.out.println("Course created. Course Name: "+gui.getNameField().getText());
	}
	/**
	 * comboBoxPushed method
	 * If the combobox is
	 */
//	public void comboBoxPushed() {
//		JComboBox grades = new JComboBox(gui.getGradeInts());
//		grades.setSelectedIndex(4);
//		grades.addActionListener(this);
//	}
	/**
	 * addButtonPushed method
	 * If the add button is pushed, create the course part and add it to the course.
	 */
	private void addButtonPushed() {
		int totalgradeweight = 100;
		Part part = new Part(1, gui.getPartField().getText(), (int) gui.getGradeBox().getSelectedItem());
		totalgradeweight -= (int) gui.getGradeBox().getSelectedItem();
		System.out.println("Add button pushed");
		System.out.println(gui.getNameField().getText());
		System.out.println(gui.getPartField().getText());
		System.out.println(gui.getGradeBox().getSelectedItem());
		
		

		
		
	}

}
