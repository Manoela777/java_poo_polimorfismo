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

public class TelaEuro extends JFrame {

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
					TelaEuro frame = new TelaEuro();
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
	public TelaEuro() {
		setTitle("Conversor para Euro");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 911, 562);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Converter de Real para Euro");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 16));
		lblTitulo.setBounds(313, 11, 252, 58);
		contentPane.add(lblTitulo);
		
		JLabel lblValor = new JLabel("Digite o valor (em R$) para converter:");
		lblValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblValor.setBounds(29, 83, 231, 14);
		contentPane.add(lblValor);
		
		txtValor = new JTextField();
		txtValor.setBounds(251, 80, 252, 27);
		contentPane.add(txtValor);
		txtValor.setColumns(10);
		
		JTextArea txtAreaResultado = new JTextArea();
		txtAreaResultado.setBounds(10, 173, 250, 77);
		contentPane.add(txtAreaResultado);
		
		JLabel lblResultado = new JLabel("Resultado:");
		lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblResultado.setBounds(10, 148, 78, 14);
		contentPane.add(lblResultado);
		
		JButton btnConverter = new JButton("Converter");
		btnConverter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Conversor conversor = new Conversor();
				DecimalFormat df = new DecimalFormat("#.##");
				conversor.valorEuro = 6.1;
				double valorDigitado = Double.parseDouble(txtValor.getText());
				double resultado = conversor.converterEuro(valorDigitado);
				
				txtAreaResultado.setText("€" + df.format(resultado));
			}
		});
		btnConverter.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnConverter.setBounds(513, 80, 115, 23);
		contentPane.add(btnConverter);
		
		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVoltar.setBounds(10, 385, 89, 23);
		contentPane.add(btnVoltar);

	}

}
