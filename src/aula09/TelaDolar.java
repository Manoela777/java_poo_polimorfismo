package aula09;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;

public class TelaDolar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtValor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaDolar frame = new TelaDolar();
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
	public TelaDolar() {
		setTitle("Converter de Real para Dólar");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 906, 570);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Converter de Real para Dólar");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 16));
		lblTitulo.setBounds(295, 22, 276, 43);
		contentPane.add(lblTitulo);
		
		JLabel lblValor = new JLabel("Digite o valor para converter:");
		lblValor.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblValor.setBounds(152, 89, 211, 43);
		contentPane.add(lblValor);
		
		txtValor = new JTextField();
		txtValor.setBounds(359, 91, 304, 43);
		contentPane.add(txtValor);
		txtValor.setColumns(10);
		
		JTextArea txtAreaResultado = new JTextArea();
		txtAreaResultado.setBounds(20, 195, 343, 82);
		contentPane.add(txtAreaResultado);
		
		JLabel lblResultado = new JLabel("Resultado:");
		lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblResultado.setBounds(10, 170, 101, 14);
		contentPane.add(lblResultado);
		
		JButton btnConverter = new JButton("Converter");
		btnConverter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Conversor conversor = new Conversor();
				DecimalFormat df = new DecimalFormat("#.##");
				conversor.valorDolar = 5.23;
				double valorDigitado = Double.parseDouble(txtValor.getText());
				double resultado = conversor.converterDolar(valorDigitado);
				
				txtAreaResultado.setText("$" + df.format(resultado));
			}
		});
		btnConverter.setBounds(673, 91, 122, 43);
		contentPane.add(btnConverter);
		
		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnVoltar.setBounds(20, 385, 89, 23);
		contentPane.add(btnVoltar);

	}
}
