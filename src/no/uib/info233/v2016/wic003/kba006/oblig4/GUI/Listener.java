package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

/**
 * Listener class Contains an actionlistener for every menuitem or button in the
 * GUI
 * 
 * @author wic003, kba006
 */
public class Listener implements ActionListener {

	private GUI gui;
	private Data data;
	private int currentGroupPartId;
	
	/**
	 * Constructor for the listener class
	 * 
	 * @param gui
	 *            the gui of the application
	 * @param data
	 *            the data used for the application
	 */
	public Listener(GUI gui, Data data) {
		this.gui = gui;
		this.data = data;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == gui.getNameItem())
			nameItemPushed();
		else if (e.getSource() == gui.getCourseSetupBtn())
			courseSetupBtnPushed();
		else if (e.getSource() == gui.getAdministerBtn())
			administerButtonPushed();
		else if (e.getSource() == gui.getStudentItem())
			studentItemPushed();
		else if (e.getSource() == gui.getSearchButton())
			searchButtonPushed();
		else if (e.getSource() == gui.getPartGradeItem())
			partGradeItemPushed();
		else if (e.getSource() == gui.getTotalGradeItem())
			totalGradeItemPushed();
		else if (e.getSource() == gui.getBackButton())
			backButtonPushed();
		else if (e.getSource() == gui.getBackMenuButton())
			backMenuButtonPushed();
		else if (e.getSource() == gui.getResetButton())
			resetButtonPushed();
		else if (e.getSource() == gui.getCourseButton())
			courseButtonPushed();
		else if (e.getSource() == gui.getAddButton())
			addButtonPushed();
		else if (e.getSource() == gui.getAddItem())
			addItemPushed();
		else if (e.getSource() == gui.getAddStudentBtn())
			addStudentBtnPushed();
//		else if (e.getSource() == gui.getAddGroupButton())
//			addGroupPushed();

		for (int i = 0; i < gui.getAddGroupParts().size(); i++) {
			System.out.println(gui.getAddGroupParts().size());
			System.out.println(gui.getAddGroupParts().get(i));
			if (gui.getAddGroupParts().get(i) == null) {
			} else if (e.getSource() == gui.getAddGroupParts().get(i)) {
				System.out.println("Konge");
				addGroupPushed(i + 1);
			}
		}
		
		for (int i = 0; i < gui.getGroupParts().size(); i++) {

			if (gui.getGroupParts().get(i) == null) {
			} else if (e.getSource() == gui.getGroupParts().get(i)) {

				groupPartPushed(i + 1);
			}
		}
	}

	// private void groupsItemPushed() {
	//
	// gui.getTable().initTableGroup(data.createTableListGroup());
	//
	// }
	//

	/**
	 * backButtonPushed. Disposes the course frame and goes back to the intro
	 * GUI
	 */
	private void backButtonPushed() {
		gui.getCourseFrame().dispose();
		gui.initIntroGUI();
	}

	/**
	 * backMenuButtonPushed. Disposes the administration GUI, i.e. the main GUI
	 * And goes back to the intro GUI.
	 */
	private void backMenuButtonPushed() {
		gui.getMainFrame().dispose();
		gui.initIntroGUI();
	}

	/**
	 * courseSetupBtnPushed. Disposes the intro GUI and opens the course setup
	 * GUI
	 */
	private void courseSetupBtnPushed() {
		gui.getIntroFrame().dispose();
		gui.initCourseSetUp();
	}

	/**
	 * resetButtonPushed. Resets the search results
	 */
	private void resetButtonPushed() {
		gui.getTable().getSorter().setRowFilter(null);

	}

	/**
	 * administerButtonPushed.
	 * If the course hasn't filled its grading quota, error message.
	 * Else, disposes the intro GUI and opens up the administration GUI, i.e. the main GUI
	 */
	private void administerButtonPushed() {
		if (data.checkWeigthParts() > 0)
			JOptionPane.showMessageDialog(null, "You haven't finished creating a course yet.", "Error",
					JOptionPane.ERROR_MESSAGE);

		else {
			gui.getIntroFrame().dispose();
			gui.initMainGUI();
		}
	}

	/**
	 * studentItemPushed.
	 * Opens up the search for student window
	 */
	private void studentItemPushed() {
		gui.createSearchStudentWindow();
	}
	
	public int getCurrentGroup(){
		return currentGroupPartId;
	}

	/**
	 * 
	 */
	private void addGroupPushed(int id) {
//		gui.groupAdder();
		GroupAdder adder = new GroupAdder(data, gui, this, currentGroupPartId); 
	}

	/**
	 * 
	 * @param id
	 */
	private void groupPartPushed(int id) {
		currentGroupPartId = id;
		System.out.println(id);
//		gui.addGroupAdder();
		gui.getTable().initTableGroup(data.createTableListGroup(id));

	}

	/**
	 * nameItemPushed method If the nameItem is pushed, sort by student name
	 */
	public void nameItemPushed() {
		System.out.println("Name item pushed");
	
	}

	/**
	 * partGradeItemPushed method If the partGradeItem is pushed, sort by part
	 * grade
	 */
	public void partGradeItemPushed() {
		System.out.println("Part grade item pushed");
	
	}

	/**
	 * totalGradeItemPushed method If the totalGradeItem is pushed, sort by
	 * total grade
	 */
	public void totalGradeItemPushed() {
		System.out.println("Total grade item pushed");
		
	}

	/**
	 * courseButtonPushed method If the courseButtonis pushed, initiate the
	 * mainframe in the GUI
	 */
	public void courseButtonPushed() {
		if (data.checkWeigthParts() > 0)
			JOptionPane.showMessageDialog(null, "You need to create more course parts", "Error",
					JOptionPane.ERROR_MESSAGE);
		else {
			gui.getCourseFrame().dispose();
			gui.initMainGUI();

			System.out.println("Course created. Course Name: " + gui.getNameField().getText());
		}
	}

	/**
	 * addItemPushed.
	 * Opens up the add student window
	 */
	public void addItemPushed() {
		gui.createAddStudentWindow();
	}

	
	/**
	 * addButtonPushed method If the add button is pushed, create the course
	 * part and add it to the course.
	 */
	private void addButtonPushed() {

		if (data.checkWeigthParts() < (int) gui.getGradeBox().getSelectedItem()) {
			JOptionPane.showMessageDialog(null, "Grade weight too big", "Error", JOptionPane.ERROR_MESSAGE);
		} else {
			int trueNr = 0;
			if (gui.getGroupBox().getSelectedItem().equals("Yes")) {
				trueNr = 1;
				System.out.println("Nei");
			}
			;
			data.newPart(data.getPartsSize() + 1, gui.getPartField().getText(),
					(int) gui.getGradeBox().getSelectedItem(), trueNr);
		}
		gui.getWeightLabel().setText("Gradeweight remaining: " + data.checkWeigthParts());
		gui.getWeightLabel().revalidate();
		gui.getWeightLabel().repaint();
		gui.getListModel()
				.addElement(gui.getPartField().getText() + " | Group required: " + gui.getGroupBox().getSelectedItem());

	}

	/**
	 * addStudentBtnPushed.
	 * Adds student to the database
	 */
	private void addStudentBtnPushed() {
		data.addStudent(gui.getFirstName().getText(), gui.getLastName().getText());
		JOptionPane.showMessageDialog(null,
				"Student added. Press the back button, then return to the administration page to see the changes.",
				"Student added", JOptionPane.ERROR_MESSAGE);
		gui.getTable().updateTable();
	}

	/**
	 * searchButtonPushed.
	 * Searches for the student name typed in.
	 */
	private void searchButtonPushed() {
		String text = gui.getSearchText().getText();
		if (text.length() == 0) {
			gui.getTable().getSorter().setRowFilter(null);

		} else {
			RowFilter rowFilter = RowFilter.regexFilter(text);
			gui.getTable().getSorter().setRowFilter(rowFilter);

		}

	}
}
