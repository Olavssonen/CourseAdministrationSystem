package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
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
private JFrame courseFrame;
private JFrame mainFrame;
private JMenuItem studentItem;
private Listener listener;
private JTable table;
private JPanel tablePanel;
private JScrollPane tableScrollPane;
private JButton courseButton;
private JPanel coursePanel;
private JTextField courseField;
private JLabel courseLabel;
//String columnNames[] = {"Column1", "Column2", "Column3", "Column4", "Column5"};
//Object[][] values = {
//	    {},
//	    {},
//	    {},
//	    {},
//	    {}
//	};
/**
 * Constructor for the GUI class
 */
public GUI(){
	initCourseSetUp();
}

/**
 * initCourseSetUp();
 * Method initializing the course setup GUI
 */
private void initCourseSetUp() {
   courseFrame = new JFrame("Set up course");
   courseFrame.setSize(550,  250);
   courseFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   courseFrame.setLocationRelativeTo(null);
   
   
   courseFrame.setVisible(true);
   listener = new Listener(this);

   initCourseComponents();
  
}
/**
 * initGUI method
 * Method initializing the GUI
 */
public void initMainGUI() {
	courseFrame.dispose();
	mainFrame = new JFrame("Grader");
	mainFrame.setSize(850,600);
	mainFrame.setLocationRelativeTo(null);
	createMenu();
//	initTable();
	mainFrame.setVisible(true);
	
	
	studentItem.addActionListener(listener);
	nameItem.addActionListener(listener);
	partGradeItem.addActionListener(listener);
	totalGradeItem.addActionListener(listener);
	
}
/**
 * initCourseComponents method
 * Method initializing components for the course GUI
 */
private void initCourseComponents() {
	coursePanel = new JPanel();
	coursePanel.setLayout(null);
	
	courseButton = new JButton("Create course");
	courseButton.setBounds(10, 80, 150, 25);
	coursePanel.add(courseButton);
	
	courseLabel = new JLabel("Course name:");
	courseLabel.setBounds(10, 30, 150, 25);
	coursePanel.add(courseLabel);
	
	courseField = new JTextField();
	courseField.setBounds(10, 50, 150, 25);
	coursePanel.add(courseField);
	
	courseFrame.add(coursePanel);
	courseButton.addActionListener(listener);
}

/**
 * Creates a table
 * 
 * @param values. The values of the table
 * @param frame. The frame of the table
 */
//private void createTable(Object[][] values, JFrame frame) {
//
//	table = new JTable();
//	tablePanel = new JPanel();
//	tableScrollPane = new JScrollPane();
//
//	mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//	table.setModel(new javax.swing.table.DefaultTableModel(values, columnNames));
//
//	tableScrollPane.setViewportView(table);
//
//	frame.getContentPane().add(tableScrollPane, BorderLayout.CENTER);
//}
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
	
}
///**
// * initTable method - Initiates a table
// */
//private void initTable() {
//	mainFrame.setTitle("JTable");
//	createTable(values, mainFrame);
//	table.setModel(new DefaultTableModel(values, columnNames));
//	tableScrollPane.setViewportView(table);
//	mainFrame.getContentPane().add(tableScrollPane, BorderLayout.CENTER);
//	
//}
/**
 * getStudentItem
 * Getter for the menuitem "studentItem"
 * @return studentItem. The menuitem "studentItem"
 */
public JMenuItem getStudentItem() {
	return studentItem;
}
/**
 * getNameItem
 * Getter for the menuitem "nameItem"
 * @return nameItem. The menuitem "nameItem"
 */
public JMenuItem getNameItem() {
	return nameItem;
}
/**
 * getPartGradeItem
 * Getter for the menuitem "partGradeItem"
 * @return partGradeItem. The menuitem "partGradeItem"
 */
public JMenuItem getPartGradeItem() {
	return partGradeItem;
}
/**
 * getTotalGradeItem
 * Getter for the menuitem "totalGradeItem"
 * @return totalGradeItem. The menuitem "totalGradeItem"
 */
public JMenuItem getTotalGradeItem() {
	return totalGradeItem;
}

public JButton getCourseButton() {
	return courseButton;
}
}
