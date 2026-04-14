package es.Studium.Taller8;

import java.awt.FileDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Controlador extends WindowAdapter implements ActionListener
{

	Modelo modelo;
	Vista vista;
	public Controlador(Modelo m, Vista v)
	{
		this.modelo = m;
		this.vista = v;
		
		this.vista.ventana.addWindowListener(this);
		
		this.vista.itemNuevo.addActionListener(this);
	    this.vista.itemAbrir.addActionListener(this);
	    this.vista.itemGuardar.addActionListener(this);
	    this.vista.itemSalir.addActionListener(this);
	    this.vista.itemPalabras.addActionListener(this);
	    this.vista.itemLetras.addActionListener(this);
	    this.vista.itemVocales.addActionListener(this);
	}

	@Override
	public void windowClosing(WindowEvent evento)
	{
		System.exit(0);
	}
	@Override
	public void actionPerformed(ActionEvent e) 
	{
		if(e.getSource().equals(vista.itemSalir))
		{
			System.exit(0);
		}
		if(e.getSource().equals(vista.itemNuevo))
		{
			vista.txt1.setText("");
		}
		if(e.getSource().equals(vista.itemGuardar))
		{
			FileDialog fd = new FileDialog(vista.ventana, "Indicar nombre y ubicación del archivo", FileDialog.SAVE);
			fd.setFile("*.txt");
			fd.setVisible(true);
			String filename = fd.getDirectory()+fd.getFile();
			modelo.guardarFichero(filename,vista);
		}
		else if(e.getSource().equals(vista.itemAbrir))
		{
			FileDialog fd = new FileDialog(vista.ventana, "Seleccionar archivo", FileDialog.LOAD);
			fd.setFile("*.txt");
			fd.setVisible(true);
			String filename = fd.getDirectory()+fd.getFile();
			modelo.abrirFichero(filename,vista);
		}
		if(e.getSource().equals(vista.itemLetras))
		{
			int resultado = modelo.contarLetras(vista.txt1.getText());
	        System.out.println("Letras: " + resultado);
		}
		else if(e.getSource().equals(vista.itemPalabras))
		{
			int resultado = modelo.contarPalabras(vista.txt1.getText());
			System.out.println("Palabras: " + resultado);
		}
		else if(e.getSource().equals(vista.itemVocales))
		{
			int resultado = modelo.contarVocales(vista.txt1.getText());
			System.out.println("Vocales: " + resultado);
		}
	}

}
