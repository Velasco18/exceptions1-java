package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ProgramFileReaderBufferReader {

	public static void main(String[] args) {
		
		
		String path = "c:\\temp\\in.txt";
		FileReader fr = null;
		BufferedReader br = null;
		
		try {
			fr = new FileReader(path);// Vai ler o arquivo
			br = new BufferedReader(fr);// O bufferReader é intanciado a partir do FileReader
			
			String line = br.readLine();//ler a linha do arquivo pelo buffeReader
			
			while(line != null) {
				System.out.println(line);
				line = br.readLine();
			}
		}
		catch (IOException e) {
			System.out.println("Error: "  + e.getMessage());
		}
		
		finally {
			try {
			if(br != null) {
				br.close();
			}
			if(fr != null) {
				fr.close();
			}
			
		}
			catch (IOException e) {
				e.printStackTrace();
	
		}

	}

	}
}
