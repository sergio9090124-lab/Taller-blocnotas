package es.Studium.Taller8;

import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.TextArea;

public class Vista
{
	Frame ventana = new Frame("Bloc de notas");
	TextArea txt1 = new TextArea("", 5, 20);
	MenuBar menu = new MenuBar();
	Menu menuArchivo = new Menu("Archivo");
	Menu menuGestion = new Menu("Gestión");
	
	MenuItem itemNuevo = new MenuItem("Nuevo");
	MenuItem itemAbrir = new MenuItem("Abrir");
	MenuItem itemGuardar = new MenuItem("Guardar");
	MenuItem itemSalir = new MenuItem("Salir");
	
	MenuItem itemPalabras = new MenuItem("Contar palabras");
	MenuItem itemLetras = new MenuItem("Contar letras");
	MenuItem itemVocales = new MenuItem("Contar vocales");
	
	public Vista()
	{
		ventana.setSize(440, 600);
		
		menuArchivo.add(itemNuevo);
		menuArchivo.add(itemAbrir);
		menuArchivo.add(itemGuardar);
		menuArchivo.add(itemSalir);
		
		menuGestion.add(itemPalabras);
		menuGestion.add(itemLetras);
		menuGestion.add(itemVocales);
		
		menu.add(menuArchivo);
		menu.add(menuGestion);
		
		ventana.setMenuBar(menu);
		ventana.add(txt1);
		
		ventana.setResizable(true);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
		
	}
}
