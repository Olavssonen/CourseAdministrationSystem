package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import javax.swing.JButton;
import javax.swing.JPanel;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

public class GroupAdder {

	
	Data data;
	GUI gui;
	
	public GroupAdder(Data data, GUI gui){
		this.data = data;
		this.gui = gui;
		
		JPanel coursePanel = new JPanel();
		coursePanel.setLayout(null);

		JButton courseButton = new JButton("Create course");
		courseButton.setBounds(10, 300, 150, 25);
		courseButton.setVisible(true);
		coursePanel.add(courseButton);
	}
	
	
}
