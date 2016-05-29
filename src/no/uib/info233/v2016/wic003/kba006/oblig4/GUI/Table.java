package no.uib.info233.v2016.wic003.kba006.oblig4.GUI;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.WindowConstants;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;

public class Table implements TableModelListener{
	
	private JScrollPane tableScrollPane;
	private TableModel model;
	private JFrame mainFrame;
	private Data data;
	private JTable table;
	final TableRowSorter<TableModel> sorter;
	private JPanel tablePanel;
	
	public Table(JFrame mainFrame, Data data){
		
		this.mainFrame = mainFrame; 
		this.data = data;
		
		model = new DefaultTableModel(data.createTableList(), data.findColumnNames());
		table = new JTable(model);
	    sorter = new TableRowSorter<TableModel>(model);
		table.setRowSorter(sorter);
		
		initTable();
		table.getModel().addTableModelListener(this);
		
		TableModel model = new DefaultTableModel(data.createTableList(), data.findColumnNames()) {
	    	public Class getColumnClass(int column) {
	            Class returnValue;
	            if ((column >= 0) && (column < getColumnCount())) {
	              returnValue = getValueAt(0, column).getClass();
	            } else {
	              returnValue = Object.class;
	            }
	            return returnValue;
	          }
	        };

	       TableRowSorter<TableModel> sorter = new TableRowSorter<TableModel>(model);
	       table.setRowSorter(sorter);
	       JScrollPane pane = new JScrollPane(table);
	       mainFrame.add(pane, BorderLayout.CENTER);
	       
	       JPanel panel = new JPanel(new BorderLayout());
	       JLabel label = new JLabel("Search for student");
	       panel.add(label, BorderLayout.WEST);
	       JTextField filterText = new JTextField();
	       panel.add(filterText, BorderLayout.CENTER);
	       mainFrame.add(panel, BorderLayout.NORTH);;
	       JButton button = new JButton("Search");
	       button.addActionListener(new ActionListener() {
	         public void actionPerformed(ActionEvent e) {
	           String text = filterText.getText();
	           if (text.length() == 0) {
	             sorter.setRowFilter(null);
	           } else {
	        	 RowFilter rowFilter = RowFilter.regexFilter(text);
	             sorter.setRowFilter(rowFilter);       
	           }
	         }
	       });
	       mainFrame.add(button, BorderLayout.SOUTH);
	       mainFrame.setSize(300, 250);
	       mainFrame.setVisible(true);
	}
	
	public void dispose(){
		table.setEnabled(false);
	}
	
	/**
	 * Updates the table with the new values
	 */
	public void updateTable(){
		
		table.setModel(new DefaultTableModel(data.createTableList(), data.findColumnNames()){
			
			

		    @Override
		    public boolean isCellEditable(int row, int column) {
		       //all cells false
		    	if(column == 0 || column == 1){
		    		return false;
		    	}
//		    	for (int i = 0; i < data.getPartsSize(); i++) {
//					if(column == data.getParts().get(i).getId()+1 && data.getParts().get(i).getGroupBoolean()){
//						return false;
//					}
//				}
		    	if(column == data.getPartsSize()+2){
		    		return false;
		    	}
		       return true;
		    }
		
		
	});
		table.getModel().addTableModelListener(this);
		table.revalidate();
		table.repaint();
	}

	/**
	 * Initiates the table group
	 * @param values the values of the table
	 */
	public void initTableGroup(Object[][] values){

		table.setModel(new DefaultTableModel(values, data.findColumnNamesGroup()){
			

		    @Override
		    public boolean isCellEditable(int row, int column) {
		       //all cells false
		    	if(column == 0){
		    		return false;
		    	}
		       return true;
		    }
		
		
	});
		table.getModel().addTableModelListener(this);
		table.revalidate();
		table.repaint();
		
	}
	
	public void initTable(){
		
		createTable(data.createTableList());

	}
	
	/**
	 * Creates a table
	 * 
	 * @param values the values of the table
	 * @param frame the frame of the table
	 */
	private void createTable(Object[][] values) {

		table = new JTable(model);
		tablePanel = new JPanel();
		tableScrollPane = new JScrollPane();
		

		mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		table.setModel(new DefaultTableModel(values, data.findColumnNames()){
			

			    @Override
			    public boolean isCellEditable(int row, int column) {
			       //all cells false
			    	if(column == 0 || column == 1){
			    		return false;
			    	}
//			    	for (int i = 0; i < data.getPartsSize(); i++) {
//						if(column == data.getParts().get(i).getId()+1 && data.getParts().get(i).getGroupBoolean()){
//							return false;
//						}
//					}
			    	if(column == data.getPartsSize()+2){
			    		return false;
			    	}
			       return true;
			    }
			
			
		});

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
	        
//	        if(input.toString().equals("A") || input.toString().equals("B") ||  input.toString().equals("C")
//	        		|| input.toString().equals("D") || input.toString().equals("E") || input.toString().equals("F")) {
	        
	        Object student_number = model.getValueAt(row, 1);
	        int i = (int) student_number;
	        
	     
	        
	        int yo = Integer.parseInt((String) input);
//	        
//	        if (input.toString().equals("")) {
//				yo = 0;
//			} else if (input.toString().equals("F")) {
//				yo = 1;
//			} else if (input.toString().equals("E")) {
//				yo = 2;
//			} else if (input.toString().equals("D")) {
//				yo = 3;
//			} else if (input.toString().equals("C")) {
//				yo = 4;
//			} else if (input.toString().equals("B")) {
//				yo = 5;
//			} else if (input.toString().equals("A")) {
//				 yo = 6;
//			}	
//	        
	        System.out.println("TESTER");
	        data.gradeStudent(i, column-1, yo);
	        
	        updateTable();
	        
//	        } else {
//	        	JOptionPane.showMessageDialog(null, "Not a valid grade. Use A, B, C, D, E or F",
//						"Error", JOptionPane.ERROR_MESSAGE);
	        }

		
//		public String numberToLetterGrade(String number){
//			int letter = 0;
//			
//			if (input.toString.equals("")) {
//				input = 0;
//			} else if (input.toString.equals("F")) {
//				input = 1;
//			} else if (input.toString.equals("E")) {
//				input = 2;
//			} else if (input.toString.equals("D")) {
//				input = 3;
//			} else if (input.toString.equals("C")) {
//				input = 4;
//			} else if (input.toString.equals("B")) {
//				input = 5;
//			} else if (input.toString.equals("A")) {
//				input = 6;
//			}
//			
//			return input;
//		}
//	
 public  TableRowSorter<TableModel> getSorter() {
	 return sorter;
 }
}
