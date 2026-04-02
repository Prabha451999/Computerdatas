package org.computer;

public class Desktop implements HardWare, SoftWare{
	
	public void hardwareResources()
	{
		System.out.println("i precessor");
	}
	public void softwareResources()
	{
		System.out.println("ios");
	}
	public void desktopModel()
	{
		String dname = "Apple Mac Mini m4";
		System.out.println("Desktop Name: "+dname);
	}
public static void main(String[] args) {
	Desktop d = new Desktop();
	d.desktopModel();
	d.hardwareResources();
	d.softwareResources();
}	

}
