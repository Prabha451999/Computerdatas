package org.file.practice;

import java.io.File;

public class Dummy 
{
	public static void main(String[] args) 
	{
		File file = new File("C:\\Users\\Magesh\\Desktop");
		File filere = new File("C:\\Users\\Magesh\\Desktop\\Meritlist.pdf");
		file.renameTo(filere);
		System.out.println(file);
		
	}

}
