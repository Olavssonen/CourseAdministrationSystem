package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;


/**
 * Listener class 
 * Contains an actionlistener for every menuitem or button in the GUI
 * 
 * @author wic003, kba006
 */
public class Listener implements ActionListener {

	private GUI gui;
	private Data data;

	public Listener(GUI gui, Data data) {
		this.gui = gui;
		this.data = data;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == gui.getStudentItem())
			studentItemPushed();
		else if (e.getSource() == gui.getSearchButton()) 
		    searchButtonPushed();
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
//	    else if (e.getSource() == gui.getGroupsItem())
//	    	groupsItemPushed();
	    else if (e.getSource() == gui.getAddItem())
	    	addItemPushed();
	    else if (e.getSource() == gui.getAddStudentBtn())
	    	addStudentBtnPushed();
	    else if (e.getSource() == gui.getAddGroupButton())
	    	addGroupPushed();

		
//	    else if(e.getSource() == gui.getGroupParts().get(0)){
//			System.out.println("Hei");
//	    	groupPartPushed(0);}
		
		for (int i = 0; i < gui.getGroupParts().size(); i++) {

			if(gui.getGroupParts().get(i) == null){}
			else if(e.getSource() == gui.getGroupParts().get(i)){

		    	groupPartPushed(i+1);}
	}
	}

//	private void groupsItemPushed() {
//		
//		gui.getTable().initTableGroup(data.createTableListGroup());
//		
//	}
//	
	
	private void addGroupPushed(){
		System.out.println("Hei");
		gui.groupAdder();
	}
	
	private void groupPartPushed(int id){
		
		System.out.println(id);
		gui.addGroupAdder();
		gui.getTable().initTableGroup(data.createTableListGroup(id));
		
	}

	/**
	 * studentItemPushed method
	 * If the studentItem is pushed, create a popup window
	 */
	public void studentItemPushed() {
		gui.createSearchStudentWindow();

	}
	
	public void searchButtonPushed() {
		System.out.println("Search button pushed.");
		
		String text = gui.getStudentNameField().getText();
		if(text.length() == 0) {
			gui.getTable().getSorter().setRowFilter(null);
			System.out.println("Length was null");
		} else {
			gui.getTable().getSorter().setRowFilter(RowFilter.regexFilter(text));
			System.out.println("Length was not null");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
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
		if(data.checkWeigthParts() > 0)
			JOptionPane.showMessageDialog(null, "You need to create more course parts",
					"Error", JOptionPane.ERROR_MESSAGE);
		else {
	    gui.getCourseFrame().dispose();
		gui.initMainGUI();
		
		System.out.println("Course created. Course Name: "+gui.getNameField().getText());
		}
	}
	public void addItemPushed() {
		gui.createAddStudentWindow();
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
	    	
	    if(data.checkWeigthParts() < (int) gui.getGradeBox().getSelectedItem()){
	    	   JOptionPane.showMessageDialog(null, "Grade weight too big", 
	    			   "Error", JOptionPane.ERROR_MESSAGE);
	    }
	    else{
	    	int trueNr = 0;
	    	if(gui.getGroupBox().getSelectedItem().equals("Yes")){trueNr = 1; System.out.println("Nei");};
	    	data.newPart(data.getPartsSize()+1, gui.getPartField().getText(), (int) gui.getGradeBox().getSelectedItem(), trueNr);}
	    gui.getWeightLabel().setText("Gradeweight remaining: "+data.checkWeigthParts());
		gui.getWeightLabel().revalidate();
		gui.getWeightLabel().repaint();
		gui.getListModel().addElement(gui.getPartField().getText() + " | Group required: " +  gui.getGroupBox().getSelectedItem());

		
		
	}
	private void addStudentBtnPushed() {
		data.addStudent(gui.getFirstName().getText(), gui.getLastName().getText());
		gui.getTable().updateTable();
	}
	
	
	
}
