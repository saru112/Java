package Slip1;

//public class Slip8_2 {





import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.*;
public class Ass5A2 extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField mouseClickPosition;
	public Ass5A2()
	{
		setTitle("Mouse event");
		setSize(500,500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		JPanel panel =new JPanel();
		panel.setBackground(Color.LIGHT_GRAY);
		mouseClickPosition =new JTextField(30);
		mouseClickPosition.setEditable(false);
		panel.addMouseListener(new MouseAdapter()
				{
			public void mouseClicked(MouseEvent e)
			{
				int x=e.getX();
				int y=e.getY();
				mouseClickPosition.setText("Mouse clicled at : ("+ x +"," + y + ")");
				
			}
				});
		panel.addMouseMotionListener(new MouseMotionAdapter(){
			public void mouseMoved(MouseEvent e)
			{
				setTitle("Mouse moved at :( "+e.getX()+","+e.getY()+")");
			}
		});
		setLayout(new BorderLayout());
		add(panel,BorderLayout.CENTER);
		add(mouseClickPosition,BorderLayout.SOUTH);
	}
	public static void main(String[] args) {
	SwingUtilities.invokeLater(()-> {
		Ass5A2  f=new Ass5A2();
		f.setVisible(true);}
	);
	
	}
		
	}

