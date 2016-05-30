package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Student;

/**
 * GroupAdder class. Class for group adding.
 * @author wic003, kba006
 *
 */
public class GroupAdder implements ActionListener{

	
	Data data;
	GUI gui;
	private JFrame courseFrame;
	private JLabel groupLabel;
	private JComboBox groupBox;
	private String[] groupboolean = { "Yes", "No" };
	private ArrayList<Student> stud;
	private JButton courseButton;
	private JButton addStudentToGroupButton;
	private int partId;
	private JPanel coursePanel;
	private JList createdList;
	private DefaultListModel listmodel;

	
	/**
	 * Constructor for the group adder class
	 * @param data
	 * @param gui
	 * @param listener
	 */
	public GroupAdder(Data data, GUI gui, ActionListener listener, int id){
		this.data = data;
		this.gui = gui;
		this.partId = id;

		
		courseFrame = new JFrame("Add group");
		courseFrame.setSize(750, 450);
		courseFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		initComp();
		
		courseFrame.setVisible(true);
		courseFrame.setLocationRelativeTo(null);
	}
	

	/**
	 * studentsToString. Converts the array of students to strings.
	 * @param students the students to be converted.
	 * @return the string.
	 */
	public String[] studentsToString(ArrayList<Student> students){
		stud = students;
		String[] string = new String[students.size()];
		for (int i = 0; i < students.size(); i++) {
			string[i] = students.get(i).getfName();
		}
		return string;
	}
	
	/**
	 * findRightId. Finds the right id
	 * @param value the value of the id
	 * @return the id.
	 */
	public int findRightId(int value){
		
		for (int i = 0; i < stud.size(); i++) {
			if(stud.get(i).getStudent_number() == value){return stud.get(i).getStudent_number();}
		}
		return 0;
		
	}
	
	/**
	 * intComp.
	 * Initializes the components
	 */
	public void initComp(){
		
		
		coursePanel = new JPanel();
		coursePanel.setLayout(null);
		
		
		courseButton = new JButton("Add group");
		courseButton.setBounds(10, 300, 150, 25);
		courseButton.setVisible(true);
		coursePanel.add(courseButton);
		
		addStudentToGroupButton = new JButton("Add student");
		addStudentToGroupButton.setBounds(10, 270, 150, 25);
		addStudentToGroupButton.setVisible(true);
		coursePanel.add(addStudentToGroupButton);
		
		groupLabel = new JLabel("Students: ");
		groupLabel.setBounds(10, 200, 200, 25);
		coursePanel.add(groupLabel);
		
		groupBox = new JComboBox(studentsToString(data.findPossibleStudents(2)));
		groupBox.setSelectedIndex(0);
		groupBox.setBounds(190, 200, 100, 25);
		coursePanel.add(groupBox);
		
		listmodel = new DefaultListModel();
		createdList = new JList(listmodel);
		createdList.setBounds(350, 120, 300, 250);
		coursePanel.add(createdList);
		
		courseButton.addActionListener(this);
		addStudentToGroupButton.addActionListener(this);
		courseFrame.add(coursePanel);
	}

	void addGroupPartPushed(int id){
		System.out.println("Hei");
	}
	
	public void createList() {
		String[] partsList = new String[data.getPartsSize()];

		for (int i = 0; i < stud.size(); i++) {

			partsList[i] = stud.get(i).getfName();
		}

		listmodel = new DefaultListModel();
		createdList = new JList(listmodel);
		createdList.setBounds(350, 120, 300, 250);
		coursePanel.add(createdList);
		courseFrame.add(coursePanel);
		courseFrame.revalidate();
		courseFrame.repaint();
		initComp();
	}
	
	public void setId(int id){
		partId = id;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if (e.getSource() == courseButton){
			System.out.println("Hei");
			addGroup();}
		else if(e.getSource() == addStudentToGroupButton)
			System.out.println(data.findStudent(groupBox.getSelectedItem().toString()).getfName());
			stud.add(data.findStudent(groupBox.getSelectedItem().toString()));
		}
		

	public void addGroup(){
		System.out.println("Part id: " + partId);
		
		if(data.getParts().get(partId-1).getGroups() == null){
		System.out.println("Group id: " + 1);

		data.addGroup(partId, 1, stud);
		}
		else{
			data.addGroup(partId, data.getParts().get(partId-1).getGroups().size() + 1, stud);
			}
	}

	}
	

