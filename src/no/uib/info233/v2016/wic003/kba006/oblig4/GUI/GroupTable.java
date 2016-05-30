package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

/**
 * GroupTable class. Class representing the group table
 * @author wic003, kba006
 *
 */
public class GroupTable implements TableModelListener {

	private JScrollPane tableScrollPane;
	private JPanel tablePanel;
	
	JTable table = new JTable();
	
	private JFrame mainFrame;
	private Data data;
	
	/**
	 * Constructor for the grouptable class
	 * @param mainFrame the frame to be used
	 * @param data the data to be used
	 */
	public GroupTable(JFrame mainFrame, Data data){
		
		this.mainFrame = mainFrame; 
		this.data = data;
		
		initTable();
		table.getModel().addTableModelListener(this);

	}
	

	/**
	 * initTable
	 * Method initializing the table.
	 */
	public void initTable(){
		System.out.println("Hei");

//		mainFrame = new JFrame("Grader");
//		mainFrame.setSize(850,600);
//		
//
////		initTable();
//		mainFrame.setVisible(true);
//		mainFrame.setLocationRelativeTo(null);
		createTable(data.createTableList());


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
		table.setModel(new DefaultTableModel(values, data.findColumnNamesGroup()));

		tableScrollPane.setViewportView(table);

		mainFrame.getContentPane().add(tableScrollPane, BorderLayout.CENTER);
		


	}
	
	



		@Override
		public void tableChanged(TableModelEvent e) {
			
			// TODO Auto-generated method stub
	        int row = e.getFirstRow();
	        int column = e.getColumn();
	        TableModel model = (TableModel)e.getSource();
	        String columnName = model.getColumnName(column);	        	        	      
	        Object input = model.getValueAt(row, column);

	        
		}
	    
	
	
	
}
