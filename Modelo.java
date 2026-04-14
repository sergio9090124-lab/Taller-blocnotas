package es.Studium.Taller8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.StringTokenizer;

public class Modelo 
{

	public void guardarFichero(String filename, Vista vista) 
	{
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) 
        {
            bw.write(vista.txt1.getText());
            System.out.println("Archivo guardado con éxito.");
        } 
        catch (IOException e) 
        {
            System.err.println("Error al guardar: " + e.getMessage());
        }
	}

	public void abrirFichero(String filename, Vista vista) 
	{
		String contenido = "";
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) 
        {
            String linea;
            while ((linea = br.readLine()) != null) 
            {
                contenido += linea + "\n";
            }
            vista.txt1.setText(contenido);
        } 
        catch (IOException e) 
        {
            System.err.println("Error al abrir: " + e.getMessage());
        } 
	}

	public int contarLetras(String text) 
	{
		return 0;
	}

	public int contarPalabras(String miCadena) 
	{
		StringTokenizer auxiliar1 =new StringTokenizer(miCadena, " ");
		StringTokenizer auxiliar2 =new StringTokenizer(miCadena, " ");
		int numPalabras = auxiliar1.countTokens() + auxiliar2.countTokens();
		
		if(numPalabras != 0)
		{
			numPalabras--;
		}
		return numPalabras;
	}

	public int contarVocales(String text) {
		
		return 0;
	}

}
