package application;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ProgramBufferedWriter {

	public static void main(String[] args) {
		//O BufferedWiter ele cria ou recria um arquivo
		
		String[] lines = new String[] {"Good monirnig", "Good afternoon","Good nigth"};
		
		String path = "C:\\temp\\out.txt";
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
			
			for(String line : lines) {
				bw.write(line);
				bw.newLine();
				
			}
			
		}
		catch (IOException e) {
			e.printStackTrace();
		}

	}

}
