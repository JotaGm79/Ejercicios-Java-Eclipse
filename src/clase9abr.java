import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class clase9abr extends JFrame implements 
ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JScrollPane scrollPane;
	private JTextArea resultadoTxt;
	private JButton generarBtn;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					clase9abr frame = new clase9abr();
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
	public clase9abr() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(34, 69, 364, 184);
		contentPane.add(scrollPane);
		
		resultadoTxt = new JTextArea();
		scrollPane.setViewportView(resultadoTxt);
		
		generarBtn = new JButton("Generar");
		generarBtn.addActionListener(this);
		generarBtn.setBounds(155, 27, 84, 20);
		contentPane.add(generarBtn);

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == generarBtn) {
			calcular();
		}
	}
	
	private void calcular() {
		// INICIO
		// Iterar de 0 a 74 :
		   // declaramos y asignamos numerador a 3*i + 2 // 2 // 5 // 8
		   // declaramos y asignamos denominador a 4*i + 5 // 5 // 9 // 13
		   // declaramos y asignamos fracci{on = numerador/denominador 
		   // Imprimir la fraccion
		// Fin del bucle
		//FIN
		double suma = 0;
		resultadoTxt.setText("");
		for ( int i = 0 ; i < 75 ; i = i+1) {
			double numerador = 3*i + 2;
			int denominador = 4*i + 5;
			double fraccion = numerador/Double.valueOf(denominador);
			suma = suma + fraccion;
			resultadoTxt.append( numerador + "/" + denominador + "\n");
		}
		resultadoTxt.append( "Suma de términos : " + suma + "\n");
	
}
}
