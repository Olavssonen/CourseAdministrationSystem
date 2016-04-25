package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
/**
 * GUI Class. The main GUI for the application
 * @author wic003, kba006
 *
 */
public class GUI {

private static final long serialVersionUID = 1L;
private JMenuBar menuBar;
private JMenu menu;
private JMenu submenu;
private JMenu menuItem;
private JMenu sortMenu;
private JMenuItem nameItem;
private JMenu searchMenu;
private JMenuItem partGradeItem;
private JMenuItem totalGradeItem;
private JFrame mainFrame;
private JMenuItem studentItem;
private Listener listener;
/**
 * Constructor
 */
public GUI(){
	initGUI();
}
/**
 * initGUI method
 * Method initializing the GUI, and calls the createMenu method
 */
private void initGUI() {
	mainFrame = new JFrame("Grade");
	mainFrame.setTitle("Grader");
	mainFrame.setSize(600,600);
	mainFrame.setVisible(true);
	mainFrame.setLocationRelativeTo(null);
	createMenu();
}
private void createTable() {
	
}
/**
 * createMenu method
 * Method creating the main menu of the application
 */
private void createMenu() {
	menuBar = new JMenuBar();
	
	sortMenu = new JMenu("Sort");
	menuBar.add(sortMenu);
	
	searchMenu = new JMenu("Search");
	menuBar.add(searchMenu);
	
	studentItem = new JMenuItem("Student");
	searchMenu.add(studentItem);
	
	nameItem = new JMenuItem("Names");
	sortMenu.add(nameItem);
	
	partGradeItem = new JMenuItem("Partual grade");
	sortMenu.add(partGradeItem);
	
	totalGradeItem = new JMenuItem("Total grade");
	sortMenu.add(totalGradeItem);
	
	mainFrame.setJMenuBar(menuBar);
	
	studentItem.addActionListener(listener);
	
}
public JMenuItem getStudentItem() {
	return this.studentItem;
}
}
