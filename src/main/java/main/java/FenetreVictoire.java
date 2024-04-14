package main.java;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.* ;
public class FenetreVictoire extends JFrame{

	JButton recommencer;
	JButton quitter;
	JLabel cred=new JLabel();
	
   

    FenetreVictoire(int i) {
    	
    	super("Félicitations");
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	setBounds(500, 100, 300, 150); 
  	    cred.setBounds(10, 10, 280, 30); 
    	cred.setText("<html><font color='black'> Le joueur " + i + " à gagné</font></html>");
    	cred.setFont(new Font("Arial", Font.PLAIN, 24));

    	JPanel boutonsPanel = new JPanel();
    	boutonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER)); 

    	recommencer = new JButton("Recommencer");
    	quitter = new JButton("Quitter");

    	 recommencer.setBackground(Color.GREEN);
         recommencer.setForeground(Color.WHITE);
         quitter.setBackground(Color.RED);
         quitter.setForeground(Color.WHITE);
    	
    	boutonsPanel.add(recommencer);
    	boutonsPanel.add(quitter);

    	      
    	getContentPane().setLayout(null); 
    	getContentPane().add(cred);
    	getContentPane().add(boutonsPanel);

    	      
    	cred.setLocation(10, 10);
    	boutonsPanel.setBounds(10, 50, 280, 50); 
    	
    	 quitter.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 dispose(); // Ferme la fenêtre
             }
         });
    	
    	setVisible(true);
    	}

}


