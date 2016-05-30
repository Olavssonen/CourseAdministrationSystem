package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

/**
 * GUI Class. The main GUI for the application
 * 
 * @author wic003, kba006
 *
 */
public class GUI {

	private JMenuBar menuBar;
	private JMenu sortMenu;
	private JMenu groupsMenu;
	private JMenuItem nameItem;
	private JMenuItem partGradeItem;
	private JMenuItem totalGradeItem;
	private JFrame courseFrame;
	private JFrame mainFrame;
	private JMenuItem studentItem;
	private Listener listener;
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
	private ArrayList<Integer> groupPartId = new ArrayList<Integer>();

	private JLabel boxLabel;
	private Data data;
	private JLabel weightLabel;
	private JMenuItem groupsItem;

	private Table table;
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
	private ArrayList<JMenuItem> addGroupParts = new ArrayList<JMenuItem>();
	private DefaultListModel listmodel;
	private JTextField studentName;
	private JButton searchButton;
	private JMenu searchMenu;
	private JPanel searchPanel;
	private JFrame studentSearchFrame;
	private JTextField studentNameField;
	private JFrame introFrame;
	private JPanel introPanel;
	private JButton courseSetupBtn;
	private JButton administerBtn;
	private JButton backButton;
	private JButton backMenuButton;
	private JButton resetButton;
	private ArrayList<Integer> addedGroupParts = new ArrayList<Integer>();


	
	/**
	 * Constructor for the GUI class
	 */
	public GUI(Data data) {
		this.data = data;
		listener = new Listener(this, data);

		initIntroGUI();

	}

	/**
	 * initIntroGUI The first GUI in the application
	 */
	public void initIntroGUI() {
		introFrame = new JFrame("Create or administer course");
		introFrame.setSize(400, 200);
		introFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		initIntroComponents();

		introFrame.setVisible(true);
		introFrame.setLocationRelativeTo(null);

	}

	/**
	 * initIntroComponents method. Initializing the components for the intro GUI
	 */

	private void initIntroComponents() {

		introPanel = new JPanel();
		introPanel.setLayout(null);

		courseSetupBtn = new JButton("Create course");
		courseSetupBtn.setBounds(75, 50, 150, 25);
		courseSetupBtn.setVisible(true);
		introPanel.add(courseSetupBtn);

		administerBtn = new JButton("Administer course");
		administerBtn.setBounds(75, 80, 150, 25);
		administerBtn.setVisible(true);
		introPanel.add(administerBtn);

		introFrame.add(introPanel);

		courseSetupBtn.addActionListener(listener);
		administerBtn.addActionListener(listener);

	}

	/**
	 * initCourseSetUp(); Method initializing the course setup GUI
	 */
	public void initCourseSetUp() {
		courseFrame = new JFrame("Set up course");
		courseFrame.setSize(750, 450);
		courseFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		initCourseComponents();

		courseFrame.setVisible(true);
		courseFrame.setLocationRelativeTo(null);

	}

	/**
	 * initGroupTable.
	 * Initializes a group Table.
	 */
	public void initGroupTable() {

		GroupTable groupTable = new GroupTable(mainFrame, data);

		mainFrame.revalidate();
		mainFrame.repaint();
	}

	/**
	 * initGUI method Method initializing the GUI
	 */
	public void initMainGUI() {

		mainFrame = new JFrame("Course");
		mainFrame.setSize(850, 600);

		initMainGUIComponents();
		// initTable();
		mainFrame.setVisible(true);
		mainFrame.setLocationRelativeTo(null);

		nameItem.addActionListener(listener);
		partGradeItem.addActionListener(listener);
		totalGradeItem.addActionListener(listener);
//		groupsItem.addActionListener(listener);
		addItem.addActionListener(listener);
		studentItem.addActionListener(listener);
		backMenuButton.addActionListener(listener);
		table = new Table(mainFrame, data);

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
		
		backButton = new JButton("Back");
		backButton.setBounds(10, 350, 150, 25);
		backButton.setVisible(true);
		coursePanel.add(backButton);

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

		backButton.addActionListener(listener);
		courseButton.addActionListener(listener);
		addButton.addActionListener(listener);

	}

//	/**
//	 * groupAdder.
//	 * Initializes a GroupAdder.
//	 */
//	public void groupAdder() {
//
//		new GroupAdder(data, this, listener);
//
//	}

	/**
	 * createList. Creates the list showing all created
	 * course parts.
	 */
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

	

	/**
	 * createMenu method Method creating the main menu of the application
	 */
	private void initMainGUIComponents() {
		menuBar = new JMenuBar();

		
		backMenuButton = new JButton("Back");
		menuBar.add(backMenuButton);
		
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
		
		
		
		 groupsMenu = new JMenu("Groups");
		 menuBar.add(groupsMenu);
		
//		 groupsItem = new JMenuItem("Groups");
//		 groupsMenu.add(groupsItem);
		
		 ArrayList<String> groupPartsNames = new ArrayList<String>();
		 



			
		 
			addMenu = new JMenu("Add");
			menuBar.add(addMenu);
			
			addItem = new JMenuItem("Student");
			addMenu.add(addItem);
		 
		 for (int i = 0; i < data.getPartsSize(); i++) {
		
			 
			 if(data.getParts().get(i).getGroupBoolean()){
			 JMenuItem part = new JMenuItem(data.getParts().get(i).getName());
			 String string = "groupPart" + i;
			 groupPartsNames.add(data.getParts().get(i).getName());
			 part.addActionListener(listener);
			 groupsMenu.add(part);
			 groupParts.add(part);
			 groupPartId.add(data.getParts().get(i).getId());
		 
			
			JMenuItem addGroup = new JMenuItem("Add Group to " +  data.getParts().get(i).getName());
			addGroup.addActionListener(listener);
			addGroupParts.add(addGroup);
			getAddMenu().add(addGroup);
			
			
			
		 }
		 else{groupParts.add(null);}
		
		 }



		mainFrame.setJMenuBar(menuBar);

	}

	/**
	 * createAddStudentWindow
	 * initiates the frame for the adding of students
	 */
	public void createAddStudentWindow() {
		studentAddFrame = new JFrame("Add Student");
		studentAddFrame.setSize(300, 300);
		studentAddFrame.setVisible(true);
		studentAddFrame.setLocationRelativeTo(null);

		initAddStudentComponents();
		addStudentBtn.addActionListener(listener);
	}

	/**
	 * initAddStudentComponents
	 * initiates the components for the add student page
	 */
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

	/**
	 * createSearchStudentWindow
	 * Creates a frame used in searching for students
	 */
	public void createSearchStudentWindow() {
		studentSearchFrame = new JFrame("Search for student");
		studentSearchFrame.setSize(300, 300);
		studentSearchFrame.setVisible(true);
		studentSearchFrame.setLocationRelativeTo(null);

		initSearchStudentComponents();
		searchButton.addActionListener(listener);
		resetButton.addActionListener(listener);
	}

	/**
	 * initSearchStudentComponents
	 * initializes the components for the search student page
	 */
	public void initSearchStudentComponents() {
		searchPanel = new JPanel();
		searchPanel.setLayout(null);
		studentSearchFrame.add(searchPanel);

		nameLabel = new JLabel("Name: ");
		nameLabel.setBounds(10, 10, 150, 25);
		searchPanel.add(nameLabel);

		studentNameField = new JTextField();
		studentNameField.setBounds(110, 10, 150, 25);
		searchPanel.add(studentNameField);

		searchButton = new JButton("Search");
		searchButton.setBounds(10, 90, 150, 25);
		searchPanel.add(searchButton);
		
		resetButton = new JButton("Reset search");
		resetButton.setBounds(10, 150, 150, 25);
		searchPanel.add(resetButton);

	}
	
	/**
	 * getMenuBar. Getter for the menu menuBar
	 * @return menuBar. The menuBar.
	 */
	private JMenuBar getMenuBar() {
		return menuBar;
	}

	/**
	 * getAddMenu. Getter for the menu addMenu
	 * @return addMenu. The menu addMenu.
	 */
	private JMenu getAddMenu() {
		return addMenu;
	}
	
	/**
	 * getGroupParts. Getter for the arraylist groupParts.
	 * @return groupParts. The arraylist groupParts. 
	 */
	public ArrayList<JMenuItem> getGroupParts() {
		return groupParts;
	}
	public ArrayList<JMenuItem> getAddGroupParts() {
		return addGroupParts;
	}
	

	/**
	 * getTable. Getter for the table.
	 * @return table. The table to be used
	 */
	public Table getTable() {
		return table;
	}

	
//	/**
//	 * addGroupAdder. Adds a menuitem "Add Group".
//	 */
//	public void addGroupAdder() {
//		if(addedGroupParts.size() == 0){
//			addGroup = new JMenuItem("Add Group to " +  data.getParts().get(listener.getCurrentGroup()-1).getName());
//			getAddMenu().add(addGroup);
//			addGroup.addActionListener(listener);
//			mainFrame.setJMenuBar(menuBar);
//			addedGroupParts.add(data.getParts().get(listener.getCurrentGroup()-1).getId());
//		}
//		
//		for (int i = 0; i < addedGroupParts.size(); i++) {
//			
//			if(data.getParts().get(listener.getCurrentGroup()).getId() == addedGroupParts.get(i)){
//				System.out.println("Hei");
//			}
//			
//			else{
//				addGroup = new JMenuItem("Add Group to " +  data.getParts().get(listener.getCurrentGroup()-1).getName());
//				getAddMenu().add(addGroup);
//				addGroup.addActionListener(listener);
//				mainFrame.setJMenuBar(menuBar);}
//		}
//	
//
//	}


	/**
	 * getSearchButton Getter for the button "searchStudentBtn"
	 * 
	 * @return searchStudentBtn. The button clicked on to search for a student
	 */
	public JButton getSearchButton() {
		return searchButton;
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
	 * getAddGroupButton. Getter for the menuitem addGroup.
	 * @return addGroup. The menuitem addGroup.
	 */
	public JMenuItem getAddGroupButton() {
		return addGroup;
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

    /**
     * getGroupsItem Getter for the menuitem groupsItem
     * @return groupsItem. The menuitem "groupsItem". 
     */
	public JMenuItem getGroupsItem() {
		return groupsItem;
	}

	/**
	 * getGroupBox Getter for the combobox groupBox
	 * @return groupBox. The combobox groupbox
	 */
	public JComboBox getGroupBox() {
		return groupBox;
	}

	/**
	 * getWeightLabel. Getter for the label weightLabel
	 * @return weightLabel. The label weightLabel.
	 */
	public JLabel getWeightLabel() {
		return weightLabel;
	}

	/**
	 * getCreatedList. Getter for the list createdList
	 * @return createdList. The list of all created course parts
	 */
	public JList getCreatedList() {
		return createdList;
	}

	/**
	 * getAddItem. Getter for the menuitem addItem
	 * @return addItem. The menuitem addItem.
	 */
	public JMenuItem getAddItem() {
		return addItem;
	}

	/**
	 * getAddStudentBtn. Getter for the button addStudentBtn
	 * @return addStudentBtn. The button addStudentBtn
	 */
	public JButton getAddStudentBtn() {
		return addStudentBtn;
	}

	/**
	 * getFirstName. Getter for the textfield firstName
	 * @return firstName. The textfield firstName
	 */
	public JTextField getFirstName() {
		return firstName;
	}

	/**
	 * getLastName. Getter for the textfield lastName
	 * @return lastName. The textfield lastName
	 */
	public JTextField getLastName() {
		return lastName;
	}

	/**
	 * getListModel. Getter for the list model listmodel
	 * @return listmodel. The listmodel listmodel
	 */
	public DefaultListModel getListModel() {
		return listmodel;
	}

	/**
	 * getCourseFrame. Getter for the frame courseFrame.
	 * @return courseFrame. The frame for the course setup
	 */
	public JFrame getCourseFrame() {
		return courseFrame;
	}

	/**
	 * getStudentNameField. Getter for the textfield studentName
	 * @return studentName. The textfield studentName
	 */
	public JTextField getStudentNameField() {
		return studentName;
	}

	/**
	 * getSearchText. Getter for the textfield studentNameField
	 * @return studentNameField. The name of the student 
	 * you are searching for.
	 */
	public JTextField getSearchText() {
		return studentNameField;
	}

	/**
	 * getStudentItem. Getter for the menuitem studentItem;
	 * @return studentItem. The menuitem studentItem
	 */
	public JMenuItem getStudentItem() {
		return studentItem;
	}

	/**
	 * getCourseSetupBtn. Getter for the button courseSetupBtn
	 * @return courseSetupBtn. The button courseSetupBtn
	 */
	public JButton getCourseSetupBtn() {
		return courseSetupBtn;
	}

	/**
	 * getAdministerBtn. Getter for the administerBtn
	 * @return administerBtn. The button administerBtn.
	 */
	public JButton getAdministerBtn() {
		return administerBtn;
	}
	
	/**
	 * getBackButton. Getter for the button backButton
	 * @return backButton. The back button in the course setup page.
	 */
	public JButton getBackButton() {
		return backButton;
	}
	/**
	 * getIntroFrame. Getter for the frame introFrame
	 * @return introFrame. The frame for the introduction GUI.
	 */
	public JFrame getIntroFrame() {
		return introFrame;
	}
	/**
	 * getBackMenuButton. Getter for the button backMenuButton
	 * @return backMenuButton. The back button in the administer page, i.e. the "main" GUI.
	 */
	public JButton getBackMenuButton() {
		return backMenuButton;
	}
	/**
	 * getMainFrame. Getter for the frame mainFrame.
	 * @return mainFrame. The main frame for the application.
	 * The frame for the administration GUI, i.e. the "main" GUI.
	 */
	public JFrame getMainFrame() {
		return mainFrame;
	}
	/**
	 * getResetButton. Getter for the button resetButton.
	 * @return resetButton. The button used for resetting the
	 * search results when searching for a student.
	 */
	public JButton getResetButton() {
		return resetButton;
	}

}
