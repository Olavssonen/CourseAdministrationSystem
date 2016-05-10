package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

public class Table {
	
	private JScrollPane tableScrollPane;
	private JPanel tablePanel;
	
	JTable table = new JTable();
	
	JFrame mainFrame;
	Data data;
	
	
	public Table(JFrame mainFrame, Data data){
		
		this.mainFrame = mainFrame; 
		this.data = data;
		initTable();
	}
	

	
	public void initTable(){
		
		createTable(data.createTableList());
		table.setModel(new DefaultTableModel(data.createTableList(), data.findColumnNames()));
		tableScrollPane.setViewportView(table);
		mainFrame.getContentPane().add(tableScrollPane, BorderLayout.CENTER);
	}
	


	/**
	 * Creates a table
	 * 
	 * @param values the values of the table
	 * @param frame the frame of the table
	 */
	private void createTable(Object[][] values) {

		table = new JTable();
		tablePanel = new JPanel();
		tableScrollPane = new JScrollPane();

		mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		table.setModel(new javax.swing.table.DefaultTableModel(values, data.findColumnNames()));

		tableScrollPane.setViewportView(table);

		mainFrame.getContentPane().add(tableScrollPane, BorderLayout.CENTER);
	}
	
}
