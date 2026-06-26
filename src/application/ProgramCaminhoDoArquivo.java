package application;

import java.io.File;
import java.util.Scanner;

public class ProgramCaminhoDoArquivo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a folder path: ");
		String strpath = sc.nextLine();
		
		File path = new File(strpath);
		
		System.out.println("getPath: " + path.getPath());//Pega todo o caminho
		System.out.println("getParent: " + path.getParent());//Pega somente caminho
		System.out.println("getName: " + path.getName());//Pega só o nome
		
		sc.close();

	}

}
