package application;

import java.io.File;
import java.util.Scanner;

public class ProgramManipulandoAquivos {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a folder path: ");
		String strPath = sc.nextLine();
		
		File path = new File(strPath);
		
		
		File[] folders = path.listFiles(File::isDirectory);//função dentro de uma função
		System.out.println("FOLDERS:");
		for(File folder : folders) {
			System.out.println(folder);
		}
		
		File[] files = path.listFiles(File::isFile);
		System.out.println("FILES");
		for(File file : files) {
			System.out.println(file);
		}
		
		//Criando sub pastas
		boolean sucess = new File(strPath + "\\subdir").mkdir();
		System.out.println("Directory created sucessfuylly: " + sucess);
		
		
		sc.close();

	}

}
