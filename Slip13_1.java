package Slip1;
import java.io.*;
public class Slip13_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try
{
		File f1=new File(args[0]);
		if(f1.exists())
		{
			System.out.println("File exists");
			FileReader fr=new FileReader(f1);
			int wc=0,lc=0;
			int ch;
			while((ch=fr.read())!=-1) {
				if(ch==' ')
					wc++;
				if(ch=='\n')
				{
					wc++;
					lc++;
				}
			}
			System.out.println("count  of words :"+wc);
			System.out.println("count of lines :"+lc);
			fr.close();
		}
		else
		{
			System.out.println("not exista");
		}
	
	}catch(Exception e)
{
		System.out.println(e);
		
}
	}
}



