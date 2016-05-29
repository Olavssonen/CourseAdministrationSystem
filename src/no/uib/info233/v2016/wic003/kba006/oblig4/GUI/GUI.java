package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.naming.ldap.PagedResultsControl;
import javax.swing.AbstractButton;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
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

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

/**
 * GUI Class. The main GUI for the application
 * 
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
	private JPanel tablePanel;
	private JScrollPane tableScrollPane;
	private JButton courseButton;
	private JPanel coursePanel;
	private JTextField nameField;
	private JLabel nameLabel;
	private JLabel partLabel;
	private Integer[] gradeInts = { 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 100 };
	private String[] groupboolean = { "Yes", "No" };
	private JTextField partField;
	private JComboBox gradeBox;
	private JComboBox groupBox;
	private JButton addButton;

	private JLabel boxLabel;
	private Data data;
	private JLabel weightLabel;
	private JMenu groupsMenu;
	private JMenuItem groupsItem;

	private Table table1;
	private JLabel groupLabel;
	private JList createdList;
	private JLabel titleLabel;
	private JMenu addMenu;
	private JMenuItem addItem;
	private JFrame studentAddFrame;
	private JTextField firstName;
	private JTextField lastName;
	private JPanel studentPanel;
	private JLabel firstNLabel;
	private JLabel lastNLabel;
	private JButton addStudentBtn;
	private JMenuItem addGroup;
	private ArrayList<JMenuItem> groupParts = new ArrayList<JMenuItem>();
	private DefaultListModel listmodel;
	private boolean courseCreated = true;
	private String courseName;
	private JFrame searchFrame;
	private JPanel searchPanel;
	private JTextField studentName;
	private JButton searchStudentBtn;
	private JButton testbutton;
	private JTextField searchText;

	public JMenuItem getAddGroupButton() {
		return addGroup;
	}

	public void addGroupAdder() {
		addGroup = new JMenuItem("Add Group");
		getAddMenu().add(addGroup);
		addGroup.addActionListener(listener);
		mainFrame.setJMenuBar(menuBar);

	}

	public ArrayList<JMenuItem> getGroupParts() {
		return groupParts;
	}

	public Table getTable() {
		return table1;
	}

	/**
	 * Constructor for the GUI class
	 */
	public GUI(Data data) {
		this.data = data;

//		if(data.checkWeigthParts() > 0) {
			initCourseSetUp();
//			
//	} else {
//		initMainGUI();
//
//	}
	}
	

	/**
	 * initCourseSetUp(); Method initializing the course setup GUI
	 */
	private void initCourseSetUp() {
		courseFrame = new JFrame("Set up course");
		courseFrame.setSize(750, 450);
		courseFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		initCourseComponents();

		courseFrame.setVisible(true);
		courseFrame.setLocationRelativeTo(null);

	}

	public void initGroupTable() {

		// GroupTable groupTable = new GroupTable(mainFrame, data);

		mainFrame.revalidate();
		mainFrame.repaint();
	}

	/**
	 * initGUI method Method initializing the GUI
	 */
	public void initMainGUI() {
		
		mainFrame = new JFrame("Course");
		mainFrame.setSize(850, 600);

		createMenu();
		// initTable();
		mainFrame.setVisible(true);
		mainFrame.setLocationRelativeTo(null);

		studentItem.addActionListener(listener);
		nameItem.addActionListener(listener);
		partGradeItem.addActionListener(listener);
		totalGradeItem.addActionListener(listener);
		// groupsItem.addActionListener(listener);
		addItem.addActionListener(listener);
		table1 = new Table(mainFrame, data);

	}

	/**
	 * initCourseComponents method Method initializing components for the course
	 * GUI
	 */
	private void initCourseComponents() {
		coursePanel = new JPanel();
		coursePanel.setLayout(null);

		courseButton = new JButton("Create course");
		courseButton.setBounds(10, 300, 150, 25);
		courseButton.setVisible(true);
		coursePanel.add(courseButton);

		nameLabel = new JLabel("Course name:");
		nameLabel.setBounds(10, 30, 150, 25);
		coursePanel.add(nameLabel);

		nameField = new JTextField();
		nameField.setBounds(10, 50, 150, 25);
		coursePanel.add(nameField);

		partLabel = new JLabel("Course part:");
		partLabel.setBounds(10, 100, 150, 25);
		coursePanel.add(partLabel);

		partField = new JTextField();
		partField.setBounds(10, 120, 150, 25);
		coursePanel.add(partField);

		boxLabel = new JLabel("Grade weight:");
		boxLabel.setBounds(10, 150, 90, 25);
		coursePanel.add(boxLabel);

		gradeBox = new JComboBox(gradeInts);
		gradeBox.setSelectedIndex(0);
		gradeBox.setBounds(90, 150, 50, 25);
		coursePanel.add(gradeBox);

		groupBox = new JComboBox(groupboolean);
		groupBox.setSelectedIndex(0);
		groupBox.setBounds(190, 200, 50, 25);
		coursePanel.add(groupBox);

		weightLabel = new JLabel();
		weightLabel.setText("Gradeweight remaining: " + data.checkWeigthParts());
		weightLabel.setBounds(170, 120, 170, 25);
		coursePanel.add(weightLabel);

		groupLabel = new JLabel("Group required for course part: ");
		groupLabel.setBounds(10, 200, 200, 25);
		coursePanel.add(groupLabel);

		addButton = new JButton("Add course part");
		addButton.setBounds(10, 250, 130, 25);
		coursePanel.add(addButton);

		titleLabel = new JLabel("Course parts created:");
		titleLabel.setBounds(350, 90, 140, 25);
		coursePanel.add(titleLabel);

		createList();
		courseFrame.add(coursePanel);
		listener = new Listener(this, data);
		courseButton.addActionListener(listener);
		addButton.addActionListener(listener);

	}

	public void groupAdder() {

		GroupAdder groupAdder = new GroupAdder(data, this, listener);

	}

	public void createList() {
		String[] partsList = new String[data.getPartsSize()];

		for (int i = 0; i < data.getPartsSize(); i++) {

			partsList[i] = data.getParts().get(i).getName();
		}

		listmodel = new DefaultListModel();
		createdList = new JList(listmodel);
		createdList.setBounds(350, 120, 300, 250);
		coursePanel.add(createdList);
	}

	/**
	 * Creates a table
	 * 
	 * @param values.
	 *            The values of the table
	 * @param frame.
	 *            The frame of the table
	 */
	// private void createTable(Object[][] values, JFrame frame) {
	//
	// table = new JTable();
	// tablePanel = new JPanel();
	// tableScrollPane = new JScrollPane();
	//
	// mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	// table.setModel(new javax.swing.table.DefaultTableModel(values,
	// columnNames));
	//
	// tableScrollPane.setViewportView(table);
	//
	// frame.getContentPane().add(tableScrollPane, BorderLayout.CENTER);
	// }

	private JMenuBar getMenuBar() {
		return menuBar;
	}

	private JMenu getAddMenu() {
		return addMenu;
	}

	/**
	 * createMenu method Method creating the main menu of the application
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
		//
		// groupsMenu = new JMenu("Groups");
		// menuBar.add(groupsMenu);
		//
		// groupsItem = new JMenuItem("Groups");
		// groupsMenu.add(groupsItem);
		//
		// for (int i = 0; i < data.getPartsSize(); i++) {
		//
		// if(data.getParts().get(i).getGroupBoolean()){
		// JMenuItem part = new JMenuItem(data.getParts().get(i).getName());
		// String string = "groupPart" + i;
		// part.addActionListener(listener);
		// groupsMenu.add(part);
		// groupParts.add(part);
		// }
		// else{groupParts.add(null);}
		//
		// }

		addMenu = new JMenu("Add");
		menuBar.add(addMenu);
		
//		testbutton = new JButton("Test");
//		testbutton.addActionListener(listener);
//		mainFrame.add(testbutton, BorderLayout.NORTH);
//		
//		searchText = new JTextField();
//		mainFrame.add(searchText, BorderLayout.SOUTH);

		addItem = new JMenuItem("Student");
		addMenu.add(addItem);

		mainFrame.setJMenuBar(menuBar);

	}

	public void createAddStudentWindow() {
		studentAddFrame = new JFrame("Add Student");
		studentAddFrame.setSize(300, 300);
		studentAddFrame.setVisible(true);
		studentAddFrame.setLocationRelativeTo(null);

		initAddStudentComponents();
		addStudentBtn.addActionListener(listener);
	}
	
	public void createSearchStudentWindow() {
		searchFrame = new JFrame("Add Student");
		searchFrame.setSize(300, 300);
		searchFrame.setVisible(true);
		searchFrame.setLocationRelativeTo(null);

		initSearchStudentComponents();
		searchStudentBtn.addActionListener(listener);
	}

	public void initAddStudentComponents() {
		studentPanel = new JPanel();
		studentPanel.setLayout(null);
		studentAddFrame.add(studentPanel);

		firstNLabel = new JLabel("First name: ");
		firstNLabel.setBounds(10, 10, 150, 25);
		studentPanel.add(firstNLabel);

		lastNLabel = new JLabel("Last name: ");
		lastNLabel.setBounds(10, 50, 150, 25);
		studentPanel.add(lastNLabel);

		firstName = new JTextField();
		firstName.setBounds(110, 10, 150, 25);
		studentPanel.add(firstName);

		lastName = new JTextField();
		lastName.setBounds(110, 50, 150, 25);
		studentPanel.add(lastName);

		addStudentBtn = new JButton("Add Student");
		addStudentBtn.setBounds(10, 90, 150, 25);
		studentPanel.add(addStudentBtn);

	}
	
	public void initSearchStudentComponents() {
		
		searchPanel = new JPanel();
		searchPanel.setLayout(null);
		searchFrame.add(searchPanel);

		nameLabel = new JLabel("Name: ");
		nameLabel.setBounds(10, 10, 150, 25);
		searchPanel.add(nameLabel);

		studentName = new JTextField();
		studentName.setBounds(110, 10, 150, 25);
		searchPanel.add(studentName);


		searchStudentBtn = new JButton("Search for student");
		searchStudentBtn.setBounds(10, 90, 150, 25);
		searchPanel.add(searchStudentBtn);

	}

	/**
	 * getStudentItem Getter for the menuitem "studentItem"
	 * 
	 * @return studentItem. The menuitem "studentItem"
	 */
	public JMenuItem getStudentItem() {
		return studentItem;
	}
	
	/**
	 * getSearchButton Getter for the button "searchStudentBtn"
	 * 
	 * @return searchStudentBtn. The button clicked on to search for a student
	 */
	public JButton getSearchButton() {
		return searchStudentBtn;
	}

	/**
	 * getNameItem Getter for the menuitem "nameItem"
	 * 
	 * @return nameItem. The menuitem "nameItem"
	 */
	public JMenuItem getNameItem() {
		return nameItem;
	}

	/**
	 * getPartGradeItem Getter for the menuitem "partGradeItem"
	 * 
	 * @return partGradeItem. The menuitem "partGradeItem"
	 */
	public JMenuItem getPartGradeItem() {
		return partGradeItem;
	}

	/**
	 * getTotalGradeItem Getter for the menuitem "totalGradeItem"
	 * 
	 * @return totalGradeItem. The menuitem "totalGradeItem"
	 */
	public JMenuItem getTotalGradeItem() {
		return totalGradeItem;
	}

	/**
	 * getCourseButton Getter for the button courseButton
	 * 
	 * @return courseButton. The button "courseButton"
	 */
	public JButton getCourseButton() {
		return courseButton;
	}

	/**
	 * getGradeBox Getter for the JComboBox gradebox
	 * 
	 * @return gradeBox. The combobox "gradebox"
	 */
	public JComboBox getGradeBox() {
		return gradeBox;
	}

	/**
	 * getGradeInts Getter for the Integer array gradeInts
	 * 
	 * @return gradeInts. The array "gradeInts"
	 */
	public Integer[] getGradeInts() {
		return gradeInts;
	}

	/**
	 * getAddButton Getter for the button addButton
	 * 
	 * @return addButton. The button "addbutton"
	 */
	public JButton getAddButton() {
		return addButton;
	}

	/**
	 * getPartField Getter for the textfield partField
	 * 
	 * @return partField. The textfield "partField"
	 */
	public JTextField getPartField() {
		return partField;
	}

	/**
	 * getNameField Getter for the textfield nameField
	 * 
	 * @return nameField. The textfield "nameField". Field for the coursename.
	 */
	public JTextField getNameField() {
		return nameField;
	}

	public JMenuItem getGroupsItem() {
		return groupsItem;
	}

	public JComboBox getGroupBox() {
		return groupBox;
	}

	public JLabel getWeightLabel() {
		return weightLabel;
	}

	public JList getCreatedList() {
		return createdList;
	}

	public JMenuItem getAddItem() {
		return addItem;
	}

	public JButton getAddStudentBtn() {
		return addStudentBtn;
	}

	public JTextField getFirstName() {
		return firstName;
	}

	public JTextField getLastName() {
		return lastName;
	}

	public DefaultListModel getListModel() {
		return listmodel;
	}
	
	public JFrame getCourseFrame() {
		return courseFrame;
	}

	public JTextField getStudentNameField() {
		return studentName;
	}
	public JButton getTestButton() {
		return testbutton;
	}
	public JTextField getSearchText() {
		return searchText;
	}

}
