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
	private JPanel tablePanel;
	private JFrame mainFrame;
	private Data data;
	private JTable table;

	public Table(JFrame mainFrame, Data data){
		
		this.mainFrame = mainFrame; 
		this.data = data;
		table = new JTable();
		initTable();
		table.getModel().addTableModelListener(this);
		
		Object rows[][] = { { "A", "About", 44.36 }, { "B", "Boy", 44.84 }, { "C", "Cat", 463.63 },
		        { "D", "Day", 27.14 }, { "E", "Eat", 44.57 }, { "F", "Fail", 23.15 },
		        { "G", "Good", 4.40 }, { "H", "Hot", 24.96 }, { "I", "Ivey", 5.45 },
		        { "J", "Jack", 49.54 }, { "K", "Kids", 280.00 } };
		    String columns[] = { "Symbol", "Name", "Price" };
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
		        
		       final JTable table = new JTable(model);
		       final TableRowSorter<TableModel> sorter = new TableRowSorter<TableModel>(model);
		       table.setRowSorter(sorter);
		       JScrollPane pane = new JScrollPane(table);
		       mainFrame.add(pane, BorderLayout.CENTER);
		       
		       JPanel panel = new JPanel(new BorderLayout());
		       JLabel label = new JLabel("Filter");
		       panel.add(label, BorderLayout.WEST);
		       final JTextField filterText = new JTextField("A");
		       panel.add(filterText, BorderLayout.CENTER);
		       mainFrame.add(panel, BorderLayout.NORTH);;
		       JButton button = new JButton("Filter");
		       button.addActionListener(new ActionListener() {
		         public void actionPerformed(ActionEvent e) {
		           String text = filterText.getText();
		           if (text.length() == 0) {
		             sorter.setRowFilter(null);
		           } else {
		             sorter.setRowFilter(RowFilter.regexFilter(text));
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

		table = new JTable();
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

	        int row = e.getFirstRow();
	        int column = e.getColumn();
	        TableModel model = (TableModel)e.getSource();
	        String columnName = model.getColumnName(column);	        	        	      
	        Object input = model.getValueAt(row, column);
	        
	        Object student_number = model.getValueAt(row, 1);
	        int i = (int) student_number;
	        	   
	        int yo = Integer.parseInt((String) input);

	        System.out.println("TESTER");
	        data.gradeStudent(i, column-1, yo);
	        
	        updateTable();
	        

	        }

}
