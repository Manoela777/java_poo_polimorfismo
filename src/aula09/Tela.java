package aula09;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.SystemColor;
import javax.swing.JRadioButton;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tela() {
		setTitle("Conversor de moedas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 906, 559);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.textHighlight);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Selecione a moeda para converter:");
		lblTitulo.setForeground(SystemColor.inactiveCaptionBorder);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTitulo.setBounds(10, 25, 235, 27);
		contentPane.add(lblTitulo);
		
		JButton btnDolar = new JButton("Dólar");
		btnDolar.setForeground(Color.WHITE);
		btnDolar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaDolar telaDolar = new TelaDolar();
				telaDolar.setVisible(true);
			}
		});
		btnDolar.setBackground(Color.LIGHT_GRAY);
		btnDolar.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnDolar.setBounds(192, 75, 195, 69);
		contentPane.add(btnDolar);
		
		JButton btnEuro = new JButton("Euro");
		btnEuro.setForeground(Color.WHITE);
		btnEuro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaEuro telaeuro = new TelaEuro();
				telaeuro.setVisible(true);
			}
		});
		btnEuro.setBackground(Color.LIGHT_GRAY);
		btnEuro.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnEuro.setBounds(430, 75, 195, 69);
		contentPane.add(btnEuro);

	}
}
